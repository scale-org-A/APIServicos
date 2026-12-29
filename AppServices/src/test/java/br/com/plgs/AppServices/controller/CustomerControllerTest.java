package br.com.plgs.AppServices.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.willDoNothing;

import java.util.Collections;
import java.util.List;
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
import br.com.plgs.AppServices.model.Address;
import br.com.plgs.AppServices.service.CustomerService;
import br.com.plgs.AppServices.utils.AddressRequest;
import br.com.plgs.AppServices.utils.CustomerRequest;
import br.com.plgs.AppServices.utils.CustomerResponse;

@WebMvcTest(CustomerController.class)
public class CustomerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CustomerService customerService;

    @MockBean
    private JwtTokenUtil jwtTokenUtil;

    @InjectMocks
    private CustomerController customerController;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(customerController).build();
    }

    private String createJwtToken() {
        return "Bearer mocked.jwt.token";
    }

    @Test
    void testSaveCustomer() throws Exception {
    	
    	AddressRequest addressRequest1 = new AddressRequest();
    	addressRequest1.setZipCode("03286020");
    	addressRequest1.setNumberResidence(140);
    	
    	AddressRequest addressRequest2 = new AddressRequest();
    	addressRequest2.setZipCode("01206000");
    	addressRequest2.setNumberResidence(150);

        CustomerRequest requestCustomer = new CustomerRequest();
        requestCustomer.setName("Teste");
        requestCustomer.setEmail("teste@example.com");
        requestCustomer.setDocument("100.100.100-01");
        requestCustomer.setCellPhone("(11) 95435-5435");
        requestCustomer.setAddresses(List.of(addressRequest1, addressRequest2));
        
        Address address1 = new Address();
        address1.setZipCode("03286020");
        address1.setAddress("Rua Teste");
        address1.setNumberResidence(140);
        address1.setComplement("Apto 101");
        address1.setDistrict("Bairro Teste");
        address1.setCity("Cidade Teste");
        address1.setState("SP");
        
        Address address2 = new Address();
        address2.setZipCode("01206000");
        address2.setAddress("Rua Teste 2");
        address2.setNumberResidence(150);
        address2.setComplement("Casa");
        address2.setDistrict("Bairro Teste 2");
        address2.setCity("Cidade Teste 2");
        address2.setState("SP");

        CustomerResponse responseCustomer = new CustomerResponse();
        responseCustomer.setId(1L);
        responseCustomer.setName(requestCustomer.getName());
        responseCustomer.setEmail(requestCustomer.getEmail());
        responseCustomer.setDocument(requestCustomer.getDocument());
        responseCustomer.setCellPhone(requestCustomer.getCellPhone());
        responseCustomer.setAddresses(List.of(address1, address2));

        given(customerService.save(any(CustomerRequest.class))).willReturn(responseCustomer);

        mockMvc.perform(MockMvcRequestBuilders.post("/clientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header(HttpHeaders.AUTHORIZATION, createJwtToken())
                        .content(objectMapper.writeValueAsString(requestCustomer)))
                .andExpect(MockMvcResultMatchers.status().isCreated())
                .andExpect(MockMvcResultMatchers.header().string("Location", "/clientes/1"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.name").value("Teste"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.email").value("teste@example.com"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.document").value("100.100.100-01"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.cellPhone").value("(11) 95435-5435"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.addresses[0].cep").value("03286020"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.addresses[0].numeroResidencia").value(140))
                .andExpect(MockMvcResultMatchers.jsonPath("$.addresses[1].cep").value("01206000"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.addresses[1].numeroResidencia").value(150));
    }

    @Test
    void testFindById() throws Exception {
        CustomerResponse responseCustomer = new CustomerResponse();
        responseCustomer.setId(1L);
        responseCustomer.setName("Teste");

        given(customerService.findById(anyLong())).willReturn(Optional.of(responseCustomer));

        mockMvc.perform(MockMvcRequestBuilders.get("/clientes/1")
                        .accept(MediaType.APPLICATION_JSON)
                        .header(HttpHeaders.AUTHORIZATION, createJwtToken()))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.name").value("Teste"));
    }

    @Test
    void testFindAllCustomers() throws Exception {
        CustomerResponse responseCustomer = new CustomerResponse();
        responseCustomer.setId(1L);
        responseCustomer.setName("Teste");

        given(customerService.findAll()).willReturn(Collections.singletonList(responseCustomer));

        mockMvc.perform(MockMvcRequestBuilders.get("/clientes")
                        .accept(MediaType.APPLICATION_JSON)
                        .header(HttpHeaders.AUTHORIZATION, createJwtToken()))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$[0].name").value("Teste"));
    }

    @Test
    void testUpdateCustomer() throws Exception {
    	
    	AddressRequest addressRequest1 = new AddressRequest();
    	addressRequest1.setZipCode("01207000");
    	addressRequest1.setNumberResidence(100);
    	
    	AddressRequest addressRequest2 = new AddressRequest();
    	addressRequest2.setZipCode("01209000");
    	addressRequest2.setNumberResidence(50);
    	
        CustomerRequest requestCustomer = new CustomerRequest();
        requestCustomer.setName("Teste Novo");
        requestCustomer.setEmail("testenovo@example.com");
        requestCustomer.setDocument("100.100.100-10");
        requestCustomer.setCellPhone("(11) 95050-5050");
        requestCustomer.setAddresses(List.of(addressRequest1, addressRequest2));

        Address address1 = new Address();
        address1.setZipCode("01207000");
        address1.setAddress("Rua Teste Novo");
        address1.setNumberResidence(100);
        address1.setComplement("Apto 101 Novo");
        address1.setDistrict("Bairro Teste Novo");
        address1.setCity("Cidade Teste Novo");
        address1.setState("SP");
        
        Address address2 = new Address();
        address2.setZipCode("01209000");
        address2.setAddress("Rua Teste 2 Novo");
        address2.setNumberResidence(50);
        address2.setComplement("Casa 2 Nova");
        address2.setDistrict("Bairro Teste 2 Novo");
        address2.setCity("Cidade Teste 2 Novo");
        address2.setState("SP");

        CustomerResponse responseCustomer = new CustomerResponse();
        responseCustomer.setId(1L);
        responseCustomer.setName(requestCustomer.getName());
        responseCustomer.setEmail(requestCustomer.getEmail());
        responseCustomer.setDocument(requestCustomer.getDocument());
        responseCustomer.setCellPhone(requestCustomer.getCellPhone());
        responseCustomer.setAddresses(List.of(address1, address2));

        given(customerService.update(any(CustomerRequest.class), anyLong())).willReturn(responseCustomer);

        mockMvc.perform(MockMvcRequestBuilders.put("/clientes/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestCustomer))
                        .header(HttpHeaders.AUTHORIZATION, createJwtToken()))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.name").value("Teste Novo"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.email").value("testenovo@example.com"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.document").value("100.100.100-10"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.cellPhone").value("(11) 95050-5050"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.addresses[0].cep").value("01207000"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.addresses[0].numeroResidencia").value(100))
                .andExpect(MockMvcResultMatchers.jsonPath("$.addresses[1].cep").value("01209000"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.addresses[1].numeroResidencia").value(50));
    }

    @Test
    void testDeleteCustomer() throws Exception {
        willDoNothing().given(customerService).delete(anyLong());

        mockMvc.perform(MockMvcRequestBuilders.delete("/clientes/1")
                        .accept(MediaType.APPLICATION_JSON)
                        .header(HttpHeaders.AUTHORIZATION, createJwtToken()))
                .andExpect(MockMvcResultMatchers.status().isAccepted())
                .andExpect(MockMvcResultMatchers.jsonPath("$.message").value("Cliente removido com sucesso."));
    }
}
