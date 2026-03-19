package com.userService.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
	
	@Value("${server.port}")
	private String port;
	
	@GetMapping("/users")
	public String getUsers() throws InterruptedException
	{
		Thread.sleep(3000);
		return "Users fetched from userService running on port: "+port;
		 //throw new RuntimeException("error in user service");
	}
}
