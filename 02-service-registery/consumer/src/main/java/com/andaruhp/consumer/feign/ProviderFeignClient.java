package com.andaruhp.consumer.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

//@FeignClient(name = "provider-service", url = "http://localhost:8081")
// if we already have a service discovery mechanism like Eureka, we can use the service name directly
@FeignClient(name = "provider-service")
public interface ProviderFeignClient {
    @GetMapping("/instance-info")
    String getInstanceInfo();
}
