package com.likhith.userservice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

//	@Bean
//	SecurityFilterChain security(HttpSecurity http) throws Exception {
//
//		http.csrf().disable().authorizeHttpRequests(
//				auth -> auth.requestMatchers("/api/auth/**").permitAll().anyRequest().authenticated());
//
//		return http.build();
//
//	}
	
//	@Bean
//	SecurityFilterChain security(HttpSecurity http) throws Exception {
//
//		http.csrf(csrf -> csrf.disable())
//		.authorizeHttpRequests(auth -> auth.anyRequest().permitAll());
//
//		return http.build();
//	}
	
	@Bean
    SecurityFilterChain security(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .anyRequest().permitAll()
            )
            .httpBasic(basic -> basic.disable())
            .formLogin(login -> login.disable());

        return http.build();
	}
}
