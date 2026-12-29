package br.com.plgs.AppServices.utils;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddressRequest {
	
	@NotBlank(message = "O CEP não pode ser nulo ou vazio.")
    private String zipCode;

	@NotNull(message = "O número da residência não pode ser nulo.")
    private Integer numberResidence;

}
