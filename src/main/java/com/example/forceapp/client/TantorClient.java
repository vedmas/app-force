package com.example.forceapp.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class TantorClient {
    @Value("${tantor.api.base-url}")
    private String baseUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    public String getTantorStatus() {
        // Example call to Tantor API
        return restTemplate.getForObject(baseUrl + "/status", String.class);
    }
}