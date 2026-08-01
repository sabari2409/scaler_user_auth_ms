//package com.scaler.auth.assignments_practice.services.assignment_3;
//
//import io.jsonwebtoken.Claims;
//import io.jsonwebtoken.Jwts;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.stereotype.Service;
//
//import javax.crypto.SecretKey;
//
//import io.jsonwebtoken.security.Keys;
//
//import javax.crypto.SecretKey;
//import java.nio.charset.StandardCharsets;
//import java.util.Date;
//import java.util.List;
//
//
//@Service
//public class JwtService {
//
//    private final SecretKey secretKey;
//
//    public JwtService() {
//        String secret = "spring-security-auth-learning-secret-key";
//        this.secretKey = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
//    }
//
//    public String generateToken(Authentication authentication) {
//
//        List<String> authorities = authentication.getAuthorities().stream().map(GrantedAuthority::getAuthority).toList();
//
//        // 1 hour
//        long expirationTime = 1000 * 60 * 60;
//        return Jwts
//                .builder()
//                .subject(authentication.getName())
//                .claim("authorities", authorities)
//                .issuedAt(new Date())
//                .expiration(new Date(System.currentTimeMillis() + expirationTime))
//                .signWith(secretKey)
//                .compact();
//    }
//
//    private Claims extractUserName(String token) {
//        return Jwts
//                .parser()
//                .verifyWith(this.secretKey)
//                .build()
//                .parseSignedClaims(token)
//                .getPayload();
//    }
//
//}
