package com.netwizsoft.ding_api_connection_java_app.application.security;

import com.netwizsoft.ding_api_connection_java_app.domain.account.UserRole;
import com.netwizsoft.ding_api_connection_java_app.utils.RandomIDUtils;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Service
@Slf4j
public class JwtTokenApplicationServiceImpl implements JwtTokenApplicationService {

    @Value("${jwt.secret.key}")
    private String jwtSecretKey;

    @Value("${jwt.expiration}")
    private int jwtExpirationMs;

    @Override
    public String generateToken(String email) {

        Map<String, Object> claims = new HashMap<>();

        return createToken(claims, email);
    }

    private String createToken(Map<String, Object> claims, String email) {

        log.info("Starting create jwt token.");

        try {

            return Jwts.builder().header().keyId(RandomIDUtils.generateRandomID()).and()
                    .subject(email)
                    .issuedAt(new Date())
                    .expiration(new Date(new Date().getTime() + jwtExpirationMs)) // current time + expiration milliseconds
                    .claims(claims)
                    .id(RandomIDUtils.generateRandomID())
                    .signWith(getSignKey())
                    .compact();

        } catch (JwtException exception) {
            log.info("Error creating token. {}", exception.getMessage());
            // return a null value if builder throws exception
            return null;
        }
    }

    private SecretKey getSignKey() {
       byte[] keyBytes = Decoders.BASE64.decode(jwtSecretKey);

       return Keys.hmacShaKeyFor(keyBytes);
    }

    @Override
    public String extractEmail(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    @Override
    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    @Override
    public <T> T extractClaim(String token, Function<Claims, T> claimResolver) {

        log.info("Starting extract claims.");

        try {

            final Claims claims = extractAllClaims(token);
            return claimResolver.apply(claims);
        } catch (JwtException exception) {
            log.info("Error extract token claims. {}", exception.getMessage());
            // if exception occurred, return a null
            return null;
        }
    }

    private Claims extractAllClaims(String token) {

        log.info("Starting extract all claims.");

        try {

            return Jwts.parser()
                    .verifyWith(getSignKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
        } catch (JwtException exception) {
            log.info("Error extract all claims. {}", exception.getMessage());
            // claims are not found or invalid signed key
            return null;
        }
    }

    private Boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    @Override
    public Boolean validateToken(String token) {

        log.info("Start validating the jwt token.");

        try {

            Claims claims = extractAllClaims(token);

           return claims != null && !isTokenExpired(token);
        } catch (JwtException exception) {

            log.info("JWT token failed validation. token={}, message={}", token, exception.getMessage());
        }

        return false;
    }
}
