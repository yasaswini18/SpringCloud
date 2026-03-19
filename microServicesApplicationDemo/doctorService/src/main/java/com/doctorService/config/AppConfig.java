package com.doctorService.config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class AppConfig {
	
	@Bean
	@LoadBalanced//this is used so that the url can be given without the port number and by just using the service name
	public RestTemplate restTemplate()
	{
		return new RestTemplate();
	}
}
