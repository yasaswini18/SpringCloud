package com.doctorService.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.doctorService.client.UserClient;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@RestController
public class DoctorController {
//	private final RestTemplate restTemplate;
//	
//	public DoctorController(RestTemplate restTemplate)
//	{
//		this.restTemplate=restTemplate;
//	}
	
	private final UserClient userClient;
	public DoctorController(UserClient userClient)
	{
		this.userClient=userClient;
	}
	
	@GetMapping("/doctors")
	@CircuitBreaker(name="userService",fallbackMethod="userFallback")
	public String getDoctors()
	{
		//String users = restTemplate.getForObject("http://userService/users",String.class);
		String users = userClient.getUsers();
		return "Doctors fetched. Also calling -> "+users;
	}
	public String userFallback(Throwable ex)
	{
		return "UserService is currently unavailable . showing cached doctor data.";
	}
}
