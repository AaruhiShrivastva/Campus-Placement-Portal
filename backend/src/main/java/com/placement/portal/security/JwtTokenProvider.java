package com.placement.portal.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * JWT (JSON Web Token) Utility Component.
 *
 * Responsibilities:
 * - Generate JWT tokens for authenticated users
 * - Validate JWT tokens
 * - Extract username/claims from tokens
 * - Handle token expiration
 *
 * JWT Structure: header.payload.signature
 *
 * Example Token:
 * eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiIxMjM0NTY3ODkwIn0.dozjgNryP4J3jVmNHl0w5N_XgL0n3I9PlFUP0THsR8U
 *
 * Encoding Guide:
 * - Header: {alg: HS256, typ: JWT} → eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9
 * - Payload: {sub: 1234567890} → eyJzdWIiOiIxMjM0NTY3ODkwIn0
 * - Signature: HMAC-SHA256(header.payload, secret) → dozjgNryP4J3jVmNHl0w5N_XgL0n3I9PlFUP0THsR8U
 */
@Component
@Slf4j
public class JwtTokenProvider {

    @Value("${app.jwt.secret:MyVerySecureSecretKeyForJWTTokenGenerationAndValidationPurposesOnly12345}")
    private String jwtSecret;

    @Value("${app.jwt.expiration:86400000}")
    private int jwtExpirationMs;

    /**
     * Generate JWT token for authenticated user.
     *
     * @param userDetails Spring Security UserDetails
     * @return JWT token string
     */
    public String generateToken(UserDetails userDetails) {
        log.debug("Generating JWT token for user: {}", userDetails.getUsername());

        SecretKey key = Keys.hmacShaKeyFor(jwtSecret.getBytes());

        Map<String, Object> claims = new HashMap<>();
        claims.put("roles", userDetails.getAuthorities());

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(userDetails.getUsername())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + jwtExpirationMs))
                .signWith(key, SignatureAlgorithm.HS512)
                .compact();
    }

    /**
     * Extract username from JWT token.
     *
     * @param token the JWT token
     * @return username (email) from token subject
     */
    public String getUsernameFromToken(String token) {
        log.debug("Extracting username from JWT token");
        try {
            SecretKey key = Keys.hmacShaKeyFor(jwtSecret.getBytes());
            return Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(token)
                    .getBody()
                    .getSubject();
        } catch (Exception e) {
            log.error("Error extracting username from token: {}", e.getMessage());
            return null;
        }
    }

    /**
     * Validate JWT token.
     *
     * @param token the JWT token
     * @return true if token is valid and not expired
     */
    public boolean validateToken(String token) {
        log.debug("Validating JWT token");
        try {
            SecretKey key = Keys.hmacShaKeyFor(jwtSecret.getBytes());
            Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            log.warn("JWT token validation failed: {}", e.getMessage());
            return false;
        }
    }
}
