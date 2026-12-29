package br.com.plgs.AppServices.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.plgs.AppServices.exception.CustomerNotFoundException;
import br.com.plgs.AppServices.mapper.AddressMapper;
import br.com.plgs.AppServices.model.Address;
import br.com.plgs.AppServices.repository.AddressRepository;
import br.com.plgs.AppServices.repository.CustomerRepository;
import br.com.plgs.AppServices.service.interfaces.IAddressService;
import br.com.plgs.AppServices.utils.AddressResponse;

@Service
public class AddressService implements IAddressService {

	@Autowired
	private AddressRepository addressRepository;

	@Autowired
	private CustomerRepository customerRepository;
	
	private final AddressMapper addressMapper = AddressMapper.INSTANCE;

	@Override
	public List<AddressResponse> findByCustomerId(Long customerId) {
		customerRepository.findById(customerId)
				.orElseThrow(() -> new CustomerNotFoundException("Não há cliente com o ID fornecido."));

		List<Address> addresses = addressRepository.findByCustomerId(customerId);

		return addresses.stream()
                .map(addressMapper::toResponse)
                .collect(Collectors.toList());
	}

}