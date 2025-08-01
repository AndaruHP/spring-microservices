package com.andaruhp.consumer.restTemplate;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class RestTemplateClient {
//    private static final String PRODUCER_URL = "http://localhost:8081";
    // if on config using @LoadBalanced, we can use the service name
    private static final String PRODUCER_URL = "http://provider-service";
    private final RestTemplate restTemplate;

    public String getInstanceInfo() {
        return restTemplate.getForObject(PRODUCER_URL + "/instance-info", String.class);
    }
}
