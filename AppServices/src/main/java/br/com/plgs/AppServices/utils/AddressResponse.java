package br.com.plgs.AppServices.utils;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class AddressResponse {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	
    @Column
    @JsonProperty("logradouro")
	private String address;
    
    @Column
    @NotNull(message = "O número da residência não pode ser nulo.")
    @JsonProperty("numeroResidencia")
    private Integer numberResidence;
    
    @Column
    @JsonProperty("bairro")
	private String district;
	
    @Column
    @JsonProperty("complemento")
	private String complement;
    
    @Column
    @JsonProperty("cep")
	private String zipCode;
	
    @Column
    @JsonProperty("localidade")
	private String city;
	
    @Column
    @JsonProperty("uf")
	private String state;

}