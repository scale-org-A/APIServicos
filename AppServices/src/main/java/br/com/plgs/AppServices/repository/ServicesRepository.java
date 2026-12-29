package br.com.plgs.AppServices.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import br.com.plgs.AppServices.model.Services;

@Repository
public interface ServicesRepository extends JpaRepository<Services, Long> {
	
	@Query(value = "SELECT * FROM tb_servico "
			+ "WHERE customer_id = ?1", nativeQuery = true)
	List<Services> findByCustomerId(Long idCustomer);
	
	@Query(value = "SELECT * FROM tb_servico "
			+ "WHERE payment_status = 'Pendente'", nativeQuery = true)
	List<Services> findPendingServices();
	
	@Query(value = "SELECT * FROM tb_servico "
			+ "WHERE address_id = ?1", nativeQuery = true)
	List<Services> findByAddressId(Long addressId);

}
