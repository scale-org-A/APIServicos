package br.com.plgs.AppServices.utils;

import java.time.LocalDate;
import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonFormat;

import br.com.plgs.AppServices.enums.PaymentStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ServicesRequest {
    
    @NotBlank(message = "A descrição não pode ser vazia.")
    private String description;
    
    @NotNull(message = "A data do serviço não pode ser nula.")
    private LocalDate serviceDate;
    
    @JsonFormat(pattern = "HH:mm")
    @NotNull(message = "A hora do serviço não pode ser nula.")
    @Schema(example = "00:00")
    private LocalTime serviceTime;
    
    @NotNull(message = "O valor do serviço não pode ser nulo.")
    private Double value;
    
    @NotNull(message = "O status de pagamento não pode ser nulo.")
    private PaymentStatus paymentStatus;
    
    @NotNull(message = "O ID do endereço não pode ser nulo.")
    private Long addressId;

    @NotNull(message = "O ID do cliente não pode ser nulo.")
    private Long customerId;
}
