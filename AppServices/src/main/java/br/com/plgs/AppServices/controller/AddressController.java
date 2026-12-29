package br.com.plgs.AppServices.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.plgs.AppServices.service.AddressService;
import br.com.plgs.AppServices.utils.AddressResponse;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/addresses")
public class AddressController {

	@Autowired
	private AddressService addressService;

	@Operation(summary = "Busca todos os endereços de um Cliente")
	@GetMapping("/customer/{idCustomer}")
	@PreAuthorize("hasAnyRole('ADMIN', 'USER')")
	public ResponseEntity<List<AddressResponse>> findAddressesByCustomerId(@Valid @PathVariable Long idCustomer) {
		List<AddressResponse> addressResponse = addressService.findByCustomerId(idCustomer);
		return ResponseEntity.ok(addressResponse);
	}
}