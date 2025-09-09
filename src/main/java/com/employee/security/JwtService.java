package com.employee.security;



import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;


@Service
public class JwtService {


@Value("${app.jwt.secret}")
private String secret;


@Value("${app.jwt.expiration}")
private long expirationMs;


public String extractUsername(String token) {
return extractAllClaims(token).getSubject();
}


public boolean isTokenValid(String token, UserDetails user) {
final String username = extractUsername(token);
return (username.equals(user.getUsername()) && !isTokenExpired(token));
}


public String generateToken(UserDetails user) {
    Map<String, Object> claims = new HashMap<>();
    claims.put("roles", user.getAuthorities().stream()
                     .map(auth -> auth.getAuthority())
                     .toList());

    Date now = new Date();
    Date exp = new Date(now.getTime() + expirationMs);

    return Jwts.builder()
        .setClaims(claims)
        .setSubject(user.getUsername())
        .setIssuedAt(now)
        .setExpiration(exp)
        .signWith(Keys.hmacShaKeyFor(Decoders.BASE64.decode(ensureBase64(secret))), SignatureAlgorithm.HS256)
        .compact();
}


private Claims extractAllClaims(String token) {
return Jwts.parserBuilder()
.setSigningKey(Keys.hmacShaKeyFor(Decoders.BASE64.decode(ensureBase64(secret))))
.build()
.parseClaimsJws(token)
.getBody();
}


private boolean isTokenExpired(String token) {
return extractAllClaims(token).getExpiration().before(new Date());
}


private String ensureBase64(String s) {
// If user provides a raw string, base64-encode requirement for jjwt keys
try { Decoders.BASE64.decode(s); return s; } catch(Exception e) {
return java.util.Base64.getEncoder().encodeToString(s.getBytes());
}
}
}