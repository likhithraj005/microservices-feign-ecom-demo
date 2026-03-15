package com.likhith.userservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.likhith.userservice.dto.LoginRequest;
import com.likhith.userservice.dto.LoginResponse;
import com.likhith.userservice.model.User;
import com.likhith.userservice.service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	@Autowired
	private AuthService service;

	@PostMapping("/register")
	public String register(@RequestBody User user) {

		return service.register(user);

	}

//	@PostMapping("/login")
//	public String login(@RequestBody LoginRequest req) {
//
//		return service.login(req.getUsername(), req.getPassword());
//
//	}
	
	@PostMapping("/login")
	public LoginResponse login(@RequestBody LoginRequest req) {

	    return service.login(req.getUsername(), req.getPassword());

	}

}
