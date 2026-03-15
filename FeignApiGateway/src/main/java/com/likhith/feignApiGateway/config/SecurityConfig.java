package com.likhith.feignApiGateway.config;

import org.springframework.context.annotation.*;
import org.springframework.security.config.web.server.*;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
public class SecurityConfig {

	@Bean
	public SecurityWebFilterChain springSecurityFilterChain(ServerHttpSecurity http) {

		http.csrf(csrf -> csrf.disable())
				.authorizeExchange(auth -> auth
						.pathMatchers("/api/auth/**").permitAll()
						.pathMatchers("/actuator/**").permitAll()
//						.anyExchange().authenticated());
						.anyExchange().permitAll());  // JwtAuthenticationFilter handles the 401

		return http.build();
	}
}