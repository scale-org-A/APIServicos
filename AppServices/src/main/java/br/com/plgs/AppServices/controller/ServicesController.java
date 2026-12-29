package br.com.plgs.AppServices.controller;

import java.net.URI;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.plgs.AppServices.exception.SuccessResponse;
import br.com.plgs.AppServices.service.ServicesService;
import br.com.plgs.AppServices.utils.ServicesRequest;
import br.com.plgs.AppServices.utils.ServicesResponse;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/services")
public class ServicesController {
	
	@Autowired
	private ServicesService servicesService;
	
	@Operation(summary = "Grava o registro de Serviço")
	@PostMapping
	@PreAuthorize("hasAnyRole('ADMIN', 'USER')")
	public ResponseEntity<ServicesResponse> save(@Valid @RequestBody ServicesRequest requestServices) {
	    ServicesResponse responseServices = servicesService.save(requestServices);
	    URI location = URI.create("/services/" + responseServices.getId());
	    return ResponseEntity.created(location).body(responseServices);
	}
	
	@Operation(summary = "Busca registro pelo ID do Serviço")
	@GetMapping("/{id}")
	@PreAuthorize("hasAnyRole('ADMIN', 'USER')")
	public ResponseEntity<Optional<ServicesResponse>> findById(@Valid @PathVariable Long id) {
		Optional<ServicesResponse> servicesResponse = servicesService.findById(id);
		return ResponseEntity.ok(servicesResponse);
	}
	
	@Operation(summary = "Busca todos os registros de Serviços de um Cliente")
	@GetMapping("/customer/{idCustomer}") 
	@PreAuthorize("hasAnyRole('ADMIN', 'USER')")
	public ResponseEntity<List<ServicesResponse>> findAllByService(@Valid @PathVariable Long idCustomer) {
		List<ServicesResponse> servicesResponse = servicesService.findByCustomerId(idCustomer);
		return ResponseEntity.ok(servicesResponse);
	}
	
	@Operation(summary = "Busca todos os registros de Serviços")
	@GetMapping
	@PreAuthorize("hasAnyRole('ADMIN', 'USER')")
	public ResponseEntity<List<ServicesResponse>> findAll() {
		List<ServicesResponse> servicesResponse = servicesService.findAll();
		return ResponseEntity.ok(servicesResponse);
	}
	
	@Operation(summary = "Atualiza o registro de Serviço por ID")
	@PutMapping("/{id}") 
	@PreAuthorize("hasAnyRole('ADMIN', 'USER')")
	public ResponseEntity<ServicesResponse> update(@Valid @RequestBody ServicesRequest servicesRequest, @PathVariable Long id) {
		ServicesResponse servicesResponse = servicesService.update(servicesRequest, id);
		return ResponseEntity.ok(servicesResponse);
	}
	
	@Operation(summary = "Exclui o registro de Serviço por ID")
	@DeleteMapping("/{id}") 
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<?> delete(@Valid @PathVariable Long id) {
		servicesService.delete(id);
		SuccessResponse response = new SuccessResponse("Serviço removido com sucesso.");
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);
	}

}
