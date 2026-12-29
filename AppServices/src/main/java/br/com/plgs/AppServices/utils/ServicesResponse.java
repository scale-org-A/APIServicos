package br.com.plgs.AppServices.utils;

import java.time.LocalDate;
import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonFormat;

import br.com.plgs.AppServices.enums.PaymentStatus;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Table(name = "tb_servico")
public class ServicesResponse {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

	@NotBlank(message = "A descrição não pode ser vazia.")
	@Column(nullable = false)
    private String description;
	
	@JsonFormat(pattern = "yyyy-MM-dd")
	@NotNull(message = "A data do serviço não pode ser nula.")
    @Column(nullable = false)
    private LocalDate serviceDate;
	
	@JsonFormat(pattern = "HH:mm")
	@NotNull(message = "A hora do serviço não pode ser nula.")
	@Column(nullable = false)
	private LocalTime serviceTime;
	
	@NotNull(message = "O valor do serviço não pode ser nulo.")
    @Column(nullable = false)
    private Double value;
	
	@JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dueDate;
	
	private PaymentStatus paymentStatus;
	
	private Long addressId;
	
	private String addressDetails;
	
    private String customerName;  

}
