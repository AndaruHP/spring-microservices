package com.andaruhp.consumer.restTemplate;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class RestTemplateClient {
    private static final String PRODUCER_URL = "http://localhost:8081";
    private final RestTemplate restTemplate;

    public String getInstanceInfo() {
        return restTemplate.getForObject(PRODUCER_URL + "/instance-info", String.class);
    }
}
