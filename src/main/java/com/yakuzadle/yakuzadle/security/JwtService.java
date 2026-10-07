package com.yakuzadle.yakuzadle.security;

import java.util.Date;
 
import javax.crypto.SecretKey;
 
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
 
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
 
/**
 * Crea y lee tokens JWT.
 */
@Service
public class JwtService {
 
    private final SecretKey key;
    private final long expirationMs;
 
    public JwtService(@Value("${jwt.secret}") String secret,
                      @Value("${jwt.expiration}") long expirationMs) {
        // El secreto viene en Base64 y debe tener al menos 256 bits (32 bytes)
        this.key = Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret));
        this.expirationMs = expirationMs;
    }
 
    public String generateToken(String username) {
        Date now = new Date();
        return Jwts.builder()
                .subject(username)
                .issuedAt(now)
                .expiration(new Date(now.getTime() + expirationMs))
                .signWith(key)
                .compact();
    }
 
    /**
     * Verifica la firma y la expiración, y devuelve el usuario del token.
     * Si el token es inválido o venció, lanza una JwtException.
     */
    public String extractUsername(String token) {
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }
}
