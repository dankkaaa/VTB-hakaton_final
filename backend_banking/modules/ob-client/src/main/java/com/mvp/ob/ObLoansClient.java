package com.mvp.ob;

import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class ObLoansClient {

    private final RestTemplate restTemplate;
    private final String apiBaseUrl;

    public ObLoansClient(RestTemplate restTemplate, @Value("${api.base-url}") String apiBaseUrl) {
        this.restTemplate = restTemplate;
        this.apiBaseUrl = apiBaseUrl;
    }

    public JsonNode getAvailableLoanProducts() {
        String url = apiBaseUrl + "/loans/products";
        ResponseEntity<JsonNode> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                new HttpEntity<>(new HttpHeaders()),
                JsonNode.class
        );
        return response.getBody();
    }
}
