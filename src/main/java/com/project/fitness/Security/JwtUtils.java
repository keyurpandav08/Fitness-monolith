package com.project.fitness.Security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Base64;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Component
public class JwtUtils {

    // ✅ BASE64 SECRET (jwt.io compatible)
    private static final String SECRET_BASE64 =
            "bXlTdXBlclNlY3JldEtleW15U3VwZXJTZWNyZXRLZXlteVN1cGVyU2VjcmV0S2V5";

    private static final long EXPIRATION = 60 * 60 * 1000; // 1 hour

    private final Key signingKey =
            Keys.hmacShaKeyFor(Base64.getDecoder().decode(SECRET_BASE64));

    // ✅ Generate token
    public String generateToken(long userId, String role) {

        List<Map<String, String>> roles = List.of(
                Map.of("authority", role)
        );

        return Jwts.builder()
                .setSubject(String.valueOf(userId))
                .claim("roles",List.of(role))
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
                .signWith(signingKey, SignatureAlgorithm.HS256)
                .compact();
    }

    // ✅ Validate token
    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder()
                    .setSigningKey(signingKey)
                    .build()
                    .parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public String getUserIdFromToken(String token) {
        return Jwts.parser()
                .setSigningKey(signingKey)
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    public String extractEmail(String token) {

        return token;
    }
}
