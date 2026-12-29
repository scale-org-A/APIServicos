package br.com.plgs.AppServices.service.interfaces;

import java.util.List;
import java.util.Optional;

import br.com.plgs.AppServices.utils.ServicesRequest;
import br.com.plgs.AppServices.utils.ServicesResponse;

public interface IServicesService {
	
    ServicesResponse save(ServicesRequest servicesRequest);

    Optional<ServicesResponse> findById(Long id);

    List<ServicesResponse> findByCustomerId(Long customerId);
    
    List<ServicesResponse> findAll();

    ServicesResponse update(ServicesRequest servicesRequest, Long id);

    void delete(Long id);

}
