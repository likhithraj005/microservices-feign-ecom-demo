package com.likhith.feignApiGateway.filter;

import com.likhith.feignApiGateway.security.JwtUtil;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.*;
import org.springframework.core.Ordered;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
public class JwtAuthenticationFilter implements GlobalFilter, Ordered {

    @Autowired
    private JwtUtil jwtUtil;
    
    // Define which roles can access which path prefixes
    private boolean isAuthorized(String path, String role) {
        if (path.startsWith("/api/users") && role.equals("ADMIN")) return true;
        if (path.startsWith("/orders") && (role.equals("USER") || role.equals("ADMIN"))) return true;
        return false;
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

        String path = exchange.getRequest().getURI().getPath();
        System.out.println("Incoming request path: " + path);

        // Allow authentication endpoints
        if (path.startsWith("/api/auth")) {
            return chain.filter(exchange);
        }

        String authHeader = exchange.getRequest()
                .getHeaders()
                .getFirst(HttpHeaders.AUTHORIZATION);
        System.out.println("Authorization Header: " + authHeader);

        // Check Authorization header
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {

            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }

        // Extract token
        String token = authHeader.substring(7);
        System.out.println("Token received: " + token);

        // Validate token
        if (!jwtUtil.validateToken(token)) {

            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }

        // Extract username
        String username = jwtUtil.extractUsername(token);
        System.out.println("Authenticated user: " + username);
        
        // Extract role
        String role = jwtUtil.extractRole(token);
        System.out.println("User role: " + role);
        
        // Role check
        if (!isAuthorized(path, role)) {
            exchange.getResponse().setStatusCode(HttpStatus.FORBIDDEN);  // 403
            return exchange.getResponse().setComplete();
        }

        // Add username, role header
        ServerHttpRequest mutatedRequest =
                exchange.getRequest()
                        .mutate()
                        .header("X-User-Name", username)
                        .header("X-User-Role", role)
                        .build();

        // Continue request with modified header
        return chain.filter(
                exchange.mutate().request(mutatedRequest).build()
        );
    }

    @Override
    public int getOrder() {
        return -1;
    }
}