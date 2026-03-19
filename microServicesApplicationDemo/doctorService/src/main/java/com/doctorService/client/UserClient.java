package com.doctorService.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "user-service")
public interface UserClient {
	@GetMapping("/users")
	String getUsers();
}

//feign client does- 
//service discovery using eureka
//load balancing using spring cloud load balancer
//http call using rest api calls through http