package com.netwizsoft.ding_api_connection_java_app.application.security;

import com.netwizsoft.ding_api_connection_java_app.domain.account.UserRole;
import io.jsonwebtoken.Claims;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Date;
import java.util.Set;
import java.util.function.Function;

public interface JwtTokenApplicationService {

    String generateToken(String email);

    String extractEmail(String token);

    Date extractExpiration(String token);

    <T> T extractClaim(String token, Function<Claims, T> claimResolver);

    Boolean validateToken(String token);
}
