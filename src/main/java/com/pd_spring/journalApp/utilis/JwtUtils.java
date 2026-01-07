package com.pd_spring.journalApp.utilis;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwt;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component
public class JwtUtils {

    private String SECRET_KEY = "FESfFSIhsr^ef!toy*Yr#lmEr+K#PyDy$*gdOvcD" ;

    public String generateToken(String username) {
        Map<String, Object> claims= new HashMap<>();
        return createToken(claims, username) ;
    }

    private String createToken(Map<String, Object> claims, String subject) {
        return Jwts.builder()
                .claims(claims)
                .subject(subject)
                .header().empty().add("typ", "JWT")
                .and()
                .issuedAt( new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + 1000*60*15)) // 15 minutes
                .signWith(getSigningKey())
                .compact() ;
    }

    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes() ) ;
    }

    public String extractUsername(String jwt) {
        return extractAllClaims(jwt).getSubject() ;
    }

    private Claims extractAllClaims(String token){
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload() ;

    }

    public boolean validateToken(String token, String username) {
        return !isTokenExpired(token) ;
    }

    private boolean isTokenExpired(String token) {
        return extractAllClaims(token).getExpiration().before(new Date()) ;
    }
}
