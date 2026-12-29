package br.com.plgs.AppServices.utils;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CustomerRequest {

    @NotBlank(message = "O nome não pode ser nulo ou vazio.")
    private String name;

    @NotBlank(message = "O email não pode ser nulo ou vazio.")
    @Email(message = "E-mail inválido.")
    private String email;
    
    @NotBlank(message = "O documento não pode ser nulo ou vazio.")
    @Pattern(regexp = "^(\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}|\\d{2}\\.\\d{3}\\.\\d{3}/\\d{4}-\\d{2})$", 
             message = "O documento deve ser um CPF (XXX.XXX.XXX-XX) ou CNPJ (XX.XXX.XXX/XXXX-XX).")
    @Column(nullable = false, unique = true)
    private String document;

    @NotBlank(message = "O telefone não pode ser nulo ou vazio.")
    @Pattern(regexp = "^\\(\\d{2}\\) \\d{4,5}-\\d{4}$", message = "Telefone deve seguir o formato (XX) XXXX-XXXX ou (XX) XXXXX-XXXX.")
    private String cellPhone;

    @NotEmpty(message = "O endereço não pode ser vazio.")
    private List<@Valid AddressRequest> addresses;

}