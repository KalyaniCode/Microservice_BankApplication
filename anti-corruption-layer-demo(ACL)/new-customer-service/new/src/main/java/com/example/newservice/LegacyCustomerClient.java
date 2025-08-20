
package com.example.new;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class LegacyCustomerClient {

    private final RestTemplate restTemplate;

    public LegacyCustomerClient() {
        this.restTemplate = new RestTemplate();
    }

    public LegacyCustomerDTO getLegacyCustomerById(String id) {
        String url = "http://localhost:8081/legacy/customers/" + id;
        return restTemplate.getForObject(url, LegacyCustomerDTO.class);
    }
}
