package br.com.plgs.AppServices.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.willDoNothing;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Collections;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.fasterxml.jackson.databind.ObjectMapper;

import br.com.plgs.AppServices.configuration.JwtTokenUtil;
import br.com.plgs.AppServices.enums.PaymentStatus;
import br.com.plgs.AppServices.service.ServicesService;
import br.com.plgs.AppServices.utils.ServicesRequest;
import br.com.plgs.AppServices.utils.ServicesResponse;

@WebMvcTest(ServicesController.class)
public class ServicesControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ServicesService servicesService;

    @MockBean
    private JwtTokenUtil jwtTokenUtil;

    @InjectMocks
    private ServicesController servicesController;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(servicesController).build();
    }

    private String createJwtToken() {
        return "Bearer mocked.jwt.token";
    }

    @Test
    void testSaveService() throws Exception {
    	
        ServicesRequest serviceRequest = new ServicesRequest();
        serviceRequest.setDescription("Serviço de teste");
        serviceRequest.setServiceDate(LocalDate.of(2024, 11, 26));
        serviceRequest.setServiceTime(LocalTime.of(14, 30));
        serviceRequest.setValue(100.0);
        serviceRequest.setPaymentStatus(PaymentStatus.Pendente);
        serviceRequest.setCustomerId(1L);
        serviceRequest.setAddressId(1L);

        ServicesResponse serviceResponse = new ServicesResponse();
        serviceResponse.setId(1L);
        serviceResponse.setDescription(serviceRequest.getDescription());
        serviceResponse.setServiceDate(serviceRequest.getServiceDate());
        serviceResponse.setServiceTime(serviceRequest.getServiceTime());
        serviceResponse.setValue(serviceRequest.getValue());
        serviceResponse.setPaymentStatus(serviceRequest.getPaymentStatus());
        serviceResponse.setCustomerName("Cliente Teste");
        serviceResponse.setAddressDetails("Rua Teste, 123, Bairro Teste, Complemento teste, 12345-678, São Paulo-SP");

        given(servicesService.save(any(ServicesRequest.class))).willReturn(serviceResponse);

        mockMvc.perform(MockMvcRequestBuilders.post("/services")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header(HttpHeaders.AUTHORIZATION, createJwtToken())
                        .content(objectMapper.writeValueAsString(serviceRequest)))
                .andExpect(MockMvcResultMatchers.status().isCreated())
                .andExpect(MockMvcResultMatchers.header().string("Location", "/services/1"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.description").value("Serviço de teste"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.serviceDate").value("2024-11-26"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.serviceTime").value("14:30"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.value").value(100.0))
                .andExpect(MockMvcResultMatchers.jsonPath("$.paymentStatus").value("Pendente"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.customerName").value("Cliente Teste"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.addressDetails").value("Rua Teste, 123, Bairro Teste, Complemento teste, 12345-678, São Paulo-SP"));
    }

    @Test
    void testFindById() throws Exception {
        ServicesResponse serviceResponse = new ServicesResponse();
        serviceResponse.setId(1L);
        serviceResponse.setDescription("Serviço de teste");

        given(servicesService.findById(anyLong())).willReturn(Optional.of(serviceResponse));

        mockMvc.perform(MockMvcRequestBuilders.get("/services/1")
                        .accept(MediaType.APPLICATION_JSON)
                        .header(HttpHeaders.AUTHORIZATION, createJwtToken()))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.description").value("Serviço de teste"));
    }

    @Test
    void testFindAllServices() throws Exception {
        ServicesResponse serviceResponse = new ServicesResponse();
        serviceResponse.setId(1L);
        serviceResponse.setDescription("Serviço de teste");

        given(servicesService.findAll()).willReturn(Collections.singletonList(serviceResponse));

        mockMvc.perform(MockMvcRequestBuilders.get("/services")
                        .accept(MediaType.APPLICATION_JSON)
                        .header(HttpHeaders.AUTHORIZATION, createJwtToken()))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$[0].description").value("Serviço de teste"));
    }
    
    @Test
    void testFindAllByCustomer() throws Exception {
        ServicesResponse serviceResponse = new ServicesResponse();
        serviceResponse.setId(1L);
        serviceResponse.setDescription("Serviço de teste");

        given(servicesService.findByCustomerId(anyLong())).willReturn(Collections.singletonList(serviceResponse));

        mockMvc.perform(MockMvcRequestBuilders.get("/services/customer/1")
                        .accept(MediaType.APPLICATION_JSON)
                        .header(HttpHeaders.AUTHORIZATION, createJwtToken()))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$[0].description").value("Serviço de teste"));
    }

    @Test
    void testUpdateService() throws Exception {
    	
        ServicesRequest serviceRequest = new ServicesRequest();
        serviceRequest.setDescription("Serviço atualizado");
        serviceRequest.setServiceDate(LocalDate.of(2024, 11, 27));
        serviceRequest.setServiceTime(LocalTime.of(15, 30));
        serviceRequest.setValue(155.0);
        serviceRequest.setPaymentStatus(PaymentStatus.Pago);
        serviceRequest.setCustomerId(1L);
        serviceRequest.setAddressId(2L);

        ServicesResponse serviceResponse = new ServicesResponse();
        serviceResponse.setId(1L);
        serviceResponse.setDescription(serviceRequest.getDescription());
        serviceResponse.setServiceDate(serviceRequest.getServiceDate());
        serviceResponse.setServiceTime(serviceRequest.getServiceTime());
        serviceResponse.setValue(serviceRequest.getValue());
        serviceResponse.setPaymentStatus(serviceRequest.getPaymentStatus());
        serviceResponse.setCustomerName("Cliente Teste");
        serviceResponse.setAddressDetails("Rua atualizada, 321, Bairro Novo, Complemente Novo, 87654-321, São Paulo-SP");

        given(servicesService.update(any(ServicesRequest.class), anyLong())).willReturn(serviceResponse);

        mockMvc.perform(MockMvcRequestBuilders.put("/services/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(serviceRequest))
                        .header(HttpHeaders.AUTHORIZATION, createJwtToken()))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.description").value("Serviço atualizado"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.serviceDate").value("2024-11-27"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.serviceTime").value("15:30"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.value").value(155.0))
                .andExpect(MockMvcResultMatchers.jsonPath("$.paymentStatus").value("Pago"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.customerName").value("Cliente Teste"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.addressDetails").value("Rua atualizada, 321, Bairro Novo, Complemente Novo, 87654-321, São Paulo-SP"));
    }

    @Test
    void testDeleteService() throws Exception {
        willDoNothing().given(servicesService).delete(anyLong());

        mockMvc.perform(MockMvcRequestBuilders.delete("/services/1")
                        .accept(MediaType.APPLICATION_JSON)
                        .header(HttpHeaders.AUTHORIZATION, createJwtToken()))
                .andExpect(MockMvcResultMatchers.status().isAccepted())
                .andExpect(MockMvcResultMatchers.jsonPath("$.message").value("Serviço removido com sucesso."));
    }
}