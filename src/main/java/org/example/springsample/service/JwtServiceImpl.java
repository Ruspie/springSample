package org.example.springsample.service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
public class JwtServiceImpl {

    public static final int ACCESS_TOKEN_LIFETIME = 5;
    @Value("${app.security.jwt.access-secret}")
    private String accessKeySecret;

    private SecretKey accessKey;

    private SecretKey getAccessKey() {
        if (accessKey == null) {
            accessKey = Keys.hmacShaKeyFor(Decoders.BASE64.decode(accessKeySecret));
        }

        return accessKey;
    }

    public String generateToken(String username, List<String> roles) {
        LocalDateTime now = LocalDateTime.now();

        return Jwts.builder()
                .subject(username)
                .claim("roles", roles)
                .issuedAt(Date.from(now.toInstant(ZoneOffset.from(ZoneOffset.UTC))))
                .expiration(Date.from(now.plusMinutes(ACCESS_TOKEN_LIFETIME).toInstant(ZoneOffset.UTC)))
                .id(UUID.randomUUID().toString())
                .signWith(getAccessKey())
                .compact();
    }

    public boolean validateToken(String token) {
        Jwts.parser().verifyWith(getAccessKey()).build()
                .parseSignedClaims(token);

        return true;
    }

    public String getUsernameFromToken(String token) {
        return Jwts.parser().verifyWith(getAccessKey()).build()
                .parseSignedClaims(token).getPayload().getSubject();
    }

    @SuppressWarnings("unchecked")
    public List<String> getRolesFromToken(String token) {
        return Jwts.parser().verifyWith(getAccessKey()).build().parseSignedClaims(token).getPayload().get("roles",  List.class);
    }

}
