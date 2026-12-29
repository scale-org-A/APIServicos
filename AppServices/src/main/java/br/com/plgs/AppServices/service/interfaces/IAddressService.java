package br.com.plgs.AppServices.service.interfaces;

import java.util.List;

import br.com.plgs.AppServices.utils.AddressResponse;

public interface IAddressService {
	
	List<AddressResponse> findByCustomerId(Long customerId);

}