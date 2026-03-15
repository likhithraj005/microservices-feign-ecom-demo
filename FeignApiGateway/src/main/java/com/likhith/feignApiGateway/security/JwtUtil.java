package com.likhith.feignApiGateway.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;

@Component
public class JwtUtil {

//	private static final String SECRET = "likhith-super-secure-jwt-key-likhith-super-secure-jwt-key";
	
	@Value("${jwt.secret}")
    private String secret;

    private Key key() {
    	//return Keys.hmacShaKeyFor(SECRET.getBytes());
        return Keys.hmacShaKeyFor(secret.getBytes());
    }

    public String extractUsername(String token) {
        return getClaims(token).getSubject();
    }
    
    public String extractRole(String token) {
        return (String) getClaims(token).get("role");
    }

    public boolean validateToken(String token) {

        try {
            getClaims(token);
            return true;

        } catch (JwtException e) {
            return false;
        }
    }

    private Claims getClaims(String token) {

        return Jwts.parserBuilder()
                .setSigningKey(key())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}
