package br.com.plgs.AppServices.model;

import java.time.LocalDate;
import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonFormat;

import br.com.plgs.AppServices.enums.PaymentStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
@Table(name="tb_servico")
public class Services {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message = "A descrição não pode ser vazia.")
	@Column(nullable = false)
	private String description;
	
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
    
	@NotNull(message = "A data de vencimento não pode ser nula.")
	@Column(nullable = false)
	private LocalDate dueDate;
	
	@NotNull(message = "O status de pagamento não pode ser nulo.")
    @Column(nullable = false)
	private PaymentStatus paymentStatus;
	
	@ManyToOne
    @JoinColumn(name = "address_id", referencedColumnName = "id")
    private Address address;
    
    @ManyToOne
    @JoinColumn(name = "customer_id", referencedColumnName = "id")
    @JsonBackReference
    private Customer customer;
	
	
}
