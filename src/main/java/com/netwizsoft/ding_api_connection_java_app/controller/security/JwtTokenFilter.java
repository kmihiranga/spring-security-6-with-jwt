package com.netwizsoft.ding_api_connection_java_app.controller.security;

import com.netwizsoft.ding_api_connection_java_app.application.security.JwtTokenApplicationService;
import com.netwizsoft.ding_api_connection_java_app.application.security.UserAuthenticationService;
import com.netwizsoft.ding_api_connection_java_app.common.CommonConstants;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
@Slf4j
public class JwtTokenFilter extends OncePerRequestFilter {

    private final UserAuthenticationService userAuthenticationService;

    private final JwtTokenApplicationService jwtTokenApplicationService;

    @Override
    protected void doFilterInternal(HttpServletRequest httpRequest, HttpServletResponse httpResponse, FilterChain filterChain)
            throws ServletException, IOException {

       final String token = extractTokenFromHeader(httpRequest);

       try {

           if (token != null && jwtTokenApplicationService.validateToken(token)) {

                final String email = jwtTokenApplicationService.extractEmail(token);
                final UserDetails userDetails = userAuthenticationService.loadUserByUsername(email);

                UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(
                        userDetails,
                        null,
                        userDetails.getAuthorities()
                );
                authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(httpRequest));
                SecurityContextHolder.getContext().setAuthentication(authenticationToken);

                log.info("Authenticated user: {}", email);
           }

       } catch (ExpiredJwtException e) {
          log.info("JWT token has expired. {}", e.getMessage());
       } catch (JwtException | IllegalArgumentException e) {
           log.info("Invalid JWT token. {}", e.getMessage());
       } catch (UsernameNotFoundException e) {
           log.info("User not found for token: {}", e.getMessage());
       }

        // always should continue the filter
        filterChain.doFilter(httpRequest, httpResponse);
    }

    /**
     * extract token from header
     *
     * @param httpRequest HttpServletRequest
     * @return String
     */
    private String extractTokenFromHeader(HttpServletRequest httpRequest) {

        log.info("Extracting JWT token.");

        final String authHeader = httpRequest.getHeader(HttpHeaders.AUTHORIZATION);

        if (authHeader != null && authHeader.startsWith(CommonConstants.BEARER_)) {

            String token = authHeader.substring(CommonConstants.BEARER_.length());

            // log only partial token for security
            log.info("Token is {}",
                    token.substring(0, 6) + "..." + token.substring(token.length() - 6));

            return token;
        }

        log.info("Token not found on header.");
        return null;
    }
}
