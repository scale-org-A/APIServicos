package br.com.plgs.AppServices.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import br.com.plgs.AppServices.exception.CustomerException;
import br.com.plgs.AppServices.exception.CustomerNotFoundException;
import br.com.plgs.AppServices.mapper.CustomerMapper;
import br.com.plgs.AppServices.model.Address;
import br.com.plgs.AppServices.model.Customer;
import br.com.plgs.AppServices.model.Services;
import br.com.plgs.AppServices.repository.CustomerRepository;
import br.com.plgs.AppServices.repository.ServicesRepository;
import br.com.plgs.AppServices.service.interfaces.ICustomerService;
import br.com.plgs.AppServices.utils.AddressRequest;
import br.com.plgs.AppServices.utils.CustomerRequest;
import br.com.plgs.AppServices.utils.CustomerResponse;

@Service
public class CustomerService implements ICustomerService {

	@Autowired
	private CustomerRepository customerRepository;
	
    @Autowired
    private CepService cepService;
    
    @Autowired
    private ServicesRepository servicesRepository;
    
    private final CustomerMapper customerMapper = CustomerMapper.INSTANCE;

	public CustomerResponse save(CustomerRequest requestCustomer) {

	    if (customerRepository.findByEmail(requestCustomer.getEmail()).isPresent()) {
	        throw new CustomerException("O e-mail fornecido já está em uso.");
	    }
	    
	    if (customerRepository.findByDocument(requestCustomer.getDocument()).isPresent()) {
	        throw new CustomerException("O documento fornecido já está em uso.");
	    }

	    Customer customer = customerMapper.toEntity(requestCustomer);

	    List<Address> addresses = new ArrayList<>();

	    for (AddressRequest addressRequest : requestCustomer.getAddresses()) {
	        Address address = cepService.searchCep(addressRequest.getZipCode());

	        if (address == null || address.getAddress() == null || address.getCity() == null) {
	            throw new CustomerException("CEP inválido ou não encontrado para o CEP: " + addressRequest.getZipCode());
	        }

	        address.setNumberResidence(addressRequest.getNumberResidence());
	        address.setCustomer(customer);  
	        addresses.add(address);       
	    }

        customer.setAddresses(addresses);
        Customer savedCustomer = customerRepository.save(customer);

        return customerMapper.toResponse(savedCustomer);
	}

	public Optional<CustomerResponse> findById(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException("Não há cliente com o ID fornecido."));
        return Optional.of(customerMapper.toResponse(customer));
	}


	public List<CustomerResponse> findAll() {
        List<Customer> customers = customerRepository.findAll(Sort.by(Sort.Direction.DESC, "id"));
        return customers.stream()
                .map(customerMapper::toResponse)
                .collect(Collectors.toList());
	}


	public CustomerResponse update(CustomerRequest requestCustomer, Long id) {
		
		Customer existingCustomer = customerRepository.findById(id)
	            .orElseThrow(() -> new CustomerNotFoundException("Não há cliente com o ID fornecido."));

		if (!existingCustomer.getEmail().equals(requestCustomer.getEmail()) &&
	            customerRepository.findByEmail(requestCustomer.getEmail()).isPresent()) {
	        throw new CustomerException("O e-mail fornecido já está em uso.");
	    }
	    
		if (!existingCustomer.getDocument().equals(requestCustomer.getDocument()) &&
	            customerRepository.findByDocument(requestCustomer.getDocument()).isPresent()) {
	        throw new CustomerException("O documento fornecido já está em uso.");
	    }

		Customer updatedCustomer = customerMapper.toEntity(requestCustomer);
	    updatedCustomer.setId(existingCustomer.getId());

	    List<Address> existingAddresses = existingCustomer.getAddresses(); 
	    List<Address> updatedAddresses = new ArrayList<>();

	    for (AddressRequest addressRequest : requestCustomer.getAddresses()) {
	        Address existingAddress = existingAddresses.stream()
	                .filter(addr -> addr.getZipCode().equals(addressRequest.getZipCode()))
	                .findFirst()
	                .orElse(null);

	        if (existingAddress != null) {
	        	existingAddress.setNumberResidence(addressRequest.getNumberResidence());
	            updatedAddresses.add(existingAddress);
	        } else {
	            Address newAddress = cepService.searchCep(addressRequest.getZipCode());

	            if (newAddress == null || newAddress.getAddress() == null) {
	                throw new CustomerException("CEP inválido ou não encontrado.");
	            }

	            newAddress.setNumberResidence(addressRequest.getNumberResidence());
	            newAddress.setCustomer(existingCustomer);
	            updatedAddresses.add(newAddress);
	        }
	    }

	    for (Address existingAddress : existingAddresses) {
	        boolean isAddressToRemove = requestCustomer.getAddresses().stream()
	                .noneMatch(addrReq -> addrReq.getZipCode().equals(existingAddress.getZipCode()));

	        if (isAddressToRemove) {
	            List<Services> servicesUsingAddress = servicesRepository.findByAddressId(existingAddress.getId());
	            if (!servicesUsingAddress.isEmpty()) {
	                throw new CustomerException("Este endereço não pode ser atualizado/removido, pois está vinculado a um serviço.");
	            }
	        }
	    }

	    existingCustomer.getAddresses().clear();
	    existingCustomer.getAddresses().addAll(updatedAddresses);

	    existingCustomer.setName(updatedCustomer.getName());
	    existingCustomer.setEmail(updatedCustomer.getEmail());
	    existingCustomer.setDocument(updatedCustomer.getDocument());
	    existingCustomer.setCellPhone(updatedCustomer.getCellPhone());

	    Customer savedCustomer = customerRepository.save(existingCustomer);

	    return customerMapper.toResponse(savedCustomer);
	}

	public void delete(Long id) {
		Customer customer = customerRepository.findById(id)
	            .orElseThrow(() -> new CustomerNotFoundException("Não há cliente com o ID fornecido."));
	    
		customerRepository.delete(customer);
		
	}

}