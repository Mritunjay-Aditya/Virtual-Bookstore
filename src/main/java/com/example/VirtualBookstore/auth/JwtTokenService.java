package com.example.VirtualBookstore.auth;


import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.time.Instant;
import java.util.Date;

@Service
public class JwtTokenService {

  private final String issuer;
  private final Key key;
  private final long expirationMillis;

  public JwtTokenService(
      @Value("${jwt.issuer}") String issuer,
      @Value("${jwt.secret}") String secret,
      @Value("${jwt.expiration-minutes}") long expirationMinutes
  ) {
    this.issuer = issuer;
    this.key = Keys.hmacShaKeyFor(secret.getBytes());
    this.expirationMillis = expirationMinutes * 60_000;
  }

  public String generateToken(String subject) {
    Instant now = Instant.now();
    return Jwts.builder()
        .setIssuer(issuer)
        .setSubject(subject)
        .setIssuedAt(Date.from(now))
        .setExpiration(Date.from(now.plusMillis(expirationMillis)))
        .signWith(key, SignatureAlgorithm.HS256)
        .compact();
  }

  public String validateAndGetSubject(String token) {
    Jws<Claims> jws = Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
    return jws.getBody().getSubject();
  }
}
