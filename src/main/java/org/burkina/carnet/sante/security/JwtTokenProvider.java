package org.burkina.carnet.sante.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Date;

@Component
public class JwtTokenProvider {

    private final Key key;
    private final long validityInMilliseconds;

    public JwtTokenProvider(@Value("${security.jwt.secret:ChangeThisSecretForProd}") String secret,
                            @Value("${security.jwt.expiration:86400000}") long validityInMilliseconds) {
        // Use the provided secret to create a signing key. If the secret is too short for HMAC-SHA (>=256 bits),
        // derive a 256-bit key using SHA-256(secret) to avoid WeakKeyException in dev.
        byte[] keyBytes = secret.getBytes(StandardCharsets.UTF_8);
        if (keyBytes.length < 32) {
            try {
                MessageDigest md = MessageDigest.getInstance("SHA-256");
                keyBytes = md.digest(keyBytes);
                System.err.println("WARNING: Provided JWT secret is too short; deriving 256-bit key via SHA-256(secret). Provide a >=32-byte secret in production.");
            } catch (NoSuchAlgorithmException e) {
                throw new IllegalStateException("SHA-256 algorithm not available", e);
            }
        }
        this.key = Keys.hmacShaKeyFor(keyBytes);
        this.validityInMilliseconds = validityInMilliseconds;
    }

    public String createToken(String username) {
        Date now = new Date();
        Date expiry = new Date(now.getTime() + validityInMilliseconds);

        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(now)
                .setExpiration(expiry)
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    // Overloaded: include privileges (and optionally roles) into token claims
    public String createToken(String username, java.util.Collection<? extends org.springframework.security.core.GrantedAuthority> authorities) {
        Date now = new Date();
        Date expiry = new Date(now.getTime() + validityInMilliseconds);

        io.jsonwebtoken.Claims claims = Jwts.claims().setSubject(username);

        // collect privileges (authorities that are not ROLE_*)
        java.util.List<String> privileges = new java.util.ArrayList<>();
        java.util.List<String> roles = new java.util.ArrayList<>();
        if (authorities != null) {
            for (org.springframework.security.core.GrantedAuthority a : authorities) {
                String auth = a.getAuthority();
                if (auth != null) {
                    if (auth.startsWith("ROLE_")) roles.add(auth.substring(5));
                    else privileges.add(auth);
                }
            }
        }

        if (!privileges.isEmpty()) claims.put("privileges", privileges);
        if (!roles.isEmpty()) claims.put("roles", roles);

        return Jwts.builder()
                .setClaims(claims)
                .setIssuedAt(now)
                .setExpiration(expiry)
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    public boolean validateToken(String token) {
        try {
            Jws<Claims> claims = Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
            return !claims.getBody().getExpiration().before(new Date());
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }

    public String getUsernameFromToken(String token) {
        return Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token).getBody().getSubject();
    }
}
