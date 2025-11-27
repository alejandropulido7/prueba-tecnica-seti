package com.evalart.seti.repository;

import com.evalart.seti.model.BussinessException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Component
public class IConsumeAPI implements ConsumeAPI{

    private final RestTemplate restTemplate;
    private final String apiUrl;

    public IConsumeAPI(RestTemplate restTemplate, @Value("${app.apiUrl}") String apiUrl) {
        this.restTemplate = restTemplate;
        this.apiUrl = apiUrl;
    }

    @Override
    public String consumeAPI() {
        try{
            return restTemplate.getForObject(apiUrl, String.class);
        } catch (RestClientException e) {
            throw new BussinessException("Verifique la URL:"+e.getMessage());
        }
    }
}
