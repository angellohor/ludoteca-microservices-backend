package com.ccsw.tutorialrental.customer;

import com.ccsw.tutorialrental.customer.model.CustomerDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(value = "SPRING-CLOUD-EUREKA-CLIENT-CUSTOMER", url = "http://localhost:8080")
public interface CustomerClient {

    @GetMapping(value = "/category")
    List<CustomerDto> findAll();
}
