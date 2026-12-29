package br.com.plgs.AppServices.service.interfaces;

import java.util.List;
import java.util.Optional;

import br.com.plgs.AppServices.utils.CustomerRequest;
import br.com.plgs.AppServices.utils.CustomerResponse;

public interface ICustomerService {

	CustomerResponse save(CustomerRequest requestCustomer);

	Optional<CustomerResponse> findById(Long id);

	List<CustomerResponse> findAll();

	CustomerResponse update(CustomerRequest requestCustomer, Long id);

	void delete(Long id);
}
