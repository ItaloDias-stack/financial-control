package com.example.financial.control.core.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwt;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private Long expiration;

    public String generateToken(String id){
          return Jwts.builder()
                .subject(id)
                .issuedAt(new Date())
                .expiration(
                        new Date(System.currentTimeMillis() + expiration)
                )
                .signWith(
                        Keys.hmacShaKeyFor(secret.getBytes())
                )
                .compact();
    }

    public String extractUserId(String token){
        return getClaims(token).getSubject();
    }

    public boolean isTokenValid(String token, UserDetails user){
        String subject = extractUserId(token);
        return subject.equals(user.getUsername()) && ! isTokenExpired(token);
    }

    private boolean isTokenExpired(String token){
        return extractExpiration(token)
                .before(new Date());
    }

    private Date extractExpiration(String token) {
        return getClaims(token).getExpiration();
    }

    private Claims getClaims(String token) {
        return Jwts.parser()
                .verifyWith(
                        Keys.hmacShaKeyFor(secret.getBytes())
                )
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}
