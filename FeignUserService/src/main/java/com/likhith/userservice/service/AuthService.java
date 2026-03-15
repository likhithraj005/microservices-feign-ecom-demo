package com.likhith.userservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.likhith.userservice.dto.LoginResponse;
import com.likhith.userservice.model.User;
import com.likhith.userservice.repository.AuthRepository;
import com.likhith.userservice.repository.UserRepository;
import com.likhith.userservice.security.JwtUtil;

@Service
public class AuthService {

	@Autowired
	private AuthRepository repo;

	@Autowired
	private BCryptPasswordEncoder encoder;

	@Autowired
	private JwtUtil jwtUtil;

	public String register(User user) {

		user.setPassword(encoder.encode(user.getPassword()));

		repo.save(user);

		return "User registered";

	}

//	public String login(String username, String password) {
	public LoginResponse login(String username, String password) {

		User user = repo.findByUsername(username).orElseThrow();

		if (!encoder.matches(password, user.getPassword())) {
			throw new RuntimeException("Invalid password");
		}

		//return jwtUtil.generateToken(username);
		
		String token = jwtUtil.generateToken(username, user.getRole().name());
		
		return new LoginResponse(
	            token,
	            user.getUsername(),
	            user.getRole().name()
	    );
	}
}
