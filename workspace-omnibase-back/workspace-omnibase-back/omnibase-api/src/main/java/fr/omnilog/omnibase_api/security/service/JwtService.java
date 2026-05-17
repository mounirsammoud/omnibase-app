package fr.omnilog.omnibase_api.security.service;

import fr.omnilog.omnibase_api.user.entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Service
public class JwtService {
    @Value("${jwt.secret}")
    private String SECRET_KEY;
    @Value("${jwt.token_validity.min}")
    private String JWT_TOKEN_VALIDITY_MIN;
    @Value("${jwt.refresh.token}")
    private String JWT_REFRESH_TOKEN;

    public String extractUsername(String token){
        return extractClaim(token,Claims::getSubject);
    }

    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver){
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    public String generateToken(Map<String, Object> map, String userName){
        return buildToken(map, userName, Long.parseLong(JWT_TOKEN_VALIDITY_MIN));
    }

    public String generateToken(
            String userName){
        return buildToken(new HashMap<>(), userName, Long.parseLong(JWT_TOKEN_VALIDITY_MIN));
    }



    public String generateRefreshToken(
            String userName
    ) {
        return buildToken(new HashMap<>(), userName, Long.parseLong(JWT_REFRESH_TOKEN));
    }

    public String buildToken(
            Map<String, Object> extraClaims,
            String userName, long expiration){
        Instant instant = Instant.now();
        return Jwts
                .builder()
                .setClaims(extraClaims)
                .setSubject(userName)
                .setIssuedAt(Date.from(instant))
                .setExpiration(Date.from(instant.plus(expiration,ChronoUnit.MINUTES)))
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    public boolean isTokenValid(String token,
                                String userName){
        final String username = extractUsername(token);
        return (username.equals(userName) && !isTokenExpired(token));
    }

    public boolean isTokenExpired(String token) {
        boolean isTokenExpired;
        try {
            isTokenExpired = extractExpiration(token).before(new Date());
        }catch (Exception e) {
            return true;
        }
        return isTokenExpired;
    }

    private Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    private Claims extractAllClaims(String token){
        return Jwts
                .parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    private Key getSigningKey() {
        byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY);
        return Keys.hmacShaKeyFor(keyBytes);
    }

}
