package br.com.plgs.AppServices.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import br.com.plgs.AppServices.model.Address;

@Service
public class CepService {

    @Value("${url.cep}")
    private String viaCepUrl;

    public Address searchCep(String cep) {
        String url = viaCepUrl + cep + "/json";
        RestTemplate restTemplate = new RestTemplate();
        try {
            Address address = restTemplate.getForObject(url, Address.class);
            if (address == null || address.getAddress() == null || address.getCity() == null) {
                throw new IllegalArgumentException("CEP inválido ou não encontrado. " + cep);
            }
            return address;
        } catch (HttpClientErrorException e) {
            if (e.getStatusCode() == HttpStatus.BAD_REQUEST) {
                throw new IllegalArgumentException("CEP inválido ou não encontrado. " + cep);
            }
            throw e;
        }
    }
}