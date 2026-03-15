//package com.likhith.userservice.security;
//
//import io.jsonwebtoken.*;
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Component;
//import java.util.Date;
//
//@Component
//public class JwtUtil {
//
//	@Value("${jwt.secret}")
//    private String SECRET;
////	private final String SECRET = "likhithsupersecuresecretkeylikhithsupersecure";
//
//	public String generateToken(String username) {
//
//		return Jwts.builder().setSubject(username).setIssuedAt(new Date())
//				.setExpiration(new Date(System.currentTimeMillis() + 86400000))
//				.signWith(SignatureAlgorithm.HS256, SECRET).compact();
//
//	}
//}



package com.likhith.userservice.security;

import io.jsonwebtoken.Jwts; 
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    @Value("${jwt.secret}")
    private String secret;
    //private final String secret = "likhithsupersecuresecretkeylikhithsupersecure";

    private Key key() {
        return Keys.hmacShaKeyFor(secret.getBytes());
    }

    public String generateToken(String username, String role) {

        return Jwts.builder()
                .setSubject(username)
                .claim("role", role)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 86400000))
                .signWith(key(), SignatureAlgorithm.HS256)
                .compact();
    }
}