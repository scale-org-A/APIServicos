package br.com.plgs.AppServices.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import br.com.plgs.AppServices.exception.CustomerException;
import br.com.plgs.AppServices.exception.CustomerNotFoundException;
import br.com.plgs.AppServices.exception.ServiceNotFoundException;
import br.com.plgs.AppServices.mapper.ServicesMapper;
import br.com.plgs.AppServices.model.Address;
import br.com.plgs.AppServices.model.Customer;
import br.com.plgs.AppServices.model.Services;
import br.com.plgs.AppServices.repository.AddressRepository;
import br.com.plgs.AppServices.repository.CustomerRepository;
import br.com.plgs.AppServices.repository.ServicesRepository;
import br.com.plgs.AppServices.service.interfaces.IServicesService;
import br.com.plgs.AppServices.utils.ServicesRequest;
import br.com.plgs.AppServices.utils.ServicesResponse;

@Service
public class ServicesService implements IServicesService {
	
	@Autowired
	private ServicesRepository serviceRepository;
	
	@Autowired
	private CustomerRepository customerRepository;
	
	@Autowired
	private AddressRepository addressRepository;
	
	private final ServicesMapper servicesMapper = ServicesMapper.INSTANCE;

	@Override
	public ServicesResponse save(ServicesRequest servicesRequest) {
		Services service = servicesMapper.toEntity(servicesRequest);

		Customer customer = customerRepository.findById(servicesRequest.getCustomerId())
	            .orElseThrow(() -> new CustomerException("Cliente não encontrado com ID: " + servicesRequest.getCustomerId()));
	    service.setCustomer(customer);

	    Address address = addressRepository.findById(servicesRequest.getAddressId())
	            .orElseThrow(() -> new CustomerException("Endereço não encontrado com ID: " + servicesRequest.getAddressId()));
	    if (!address.getCustomer().getId().equals(customer.getId())) {
	        throw new CustomerException("O endereço informado não pertence ao cliente com ID: " + customer.getId());
	    }
	    service.setAddress(address);

		Services savedService = serviceRepository.save(service);
        return servicesMapper.toResponse(savedService);
		}

    @Override
    public Optional<ServicesResponse> findById(Long id) {
    	Services service = serviceRepository.findById(id)
                .orElseThrow(() -> new ServiceNotFoundException("Não há serviço com o ID fornecido."));
        return Optional.of(servicesMapper.toResponse(service));
        }

    @Override
    public List<ServicesResponse> findByCustomerId(Long customerId) {
		customerRepository.findById(customerId)
				.orElseThrow(() -> new CustomerNotFoundException("Não há cliente com o ID fornecido."));
        
		List<Services> services = serviceRepository.findByCustomerId(customerId);

        return services.stream()
                .map(servicesMapper::toResponse)
                .collect(Collectors.toList());
    }
    
	@Override
	public List<ServicesResponse> findAll() {
        List<Services> services = serviceRepository.findAll(Sort.by(Sort.Direction.DESC, "id"));
        return services.stream()
                .map(servicesMapper::toResponse)
                .collect(Collectors.toList());
	}

	@Override
	public ServicesResponse update(ServicesRequest servicesRequest, Long id) {
		
		Services existingService = serviceRepository.findById(id)
	            .orElseThrow(() -> new ServiceNotFoundException("Serviço não encontrado com ID: " + id));
		
	    Customer customer = customerRepository.findById(servicesRequest.getCustomerId())
	            .orElseThrow(() -> new CustomerException("Cliente não encontrado com ID: " + servicesRequest.getCustomerId()));
		
	    Address address = addressRepository.findById(servicesRequest.getAddressId())
	            .orElseThrow(() -> new CustomerException("Endereço não encontrado com ID: " + servicesRequest.getAddressId()));
		
	    if (!address.getCustomer().getId().equals(customer.getId())) {
	        throw new CustomerException("O endereço informado não pertence ao cliente com ID: " + customer.getId());
	    }
		
	    Services updatedService = servicesMapper.toEntity(servicesRequest);
	    updatedService.setId(existingService.getId()); 
	    updatedService.setCustomer(customer);
	    updatedService.setAddress(address);

	    Services savedService = serviceRepository.save(updatedService);

	    return servicesMapper.toResponse(savedService);
	}
    
    @Override
    public void delete(Long id) {
    	Services service = serviceRepository.findById(id)
                .orElseThrow(() -> new ServiceNotFoundException("Serviço não encontrado com ID: " + id));

        serviceRepository.delete(service);
    }

}