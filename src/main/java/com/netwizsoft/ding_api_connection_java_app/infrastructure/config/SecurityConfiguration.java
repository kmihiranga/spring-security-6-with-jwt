package com.netwizsoft.ding_api_connection_java_app.infrastructure.config;

import com.netwizsoft.ding_api_connection_java_app.application.security.AuthEntryPointJwt;
import com.netwizsoft.ding_api_connection_java_app.common.AdminBasedUrls;
import com.netwizsoft.ding_api_connection_java_app.common.UserBasedUrls;
import com.netwizsoft.ding_api_connection_java_app.controller.security.JwtTokenFilter;
import com.netwizsoft.ding_api_connection_java_app.domain.account.UserRoleType;
import com.netwizsoft.ding_api_connection_java_app.common.WhiteListUrls;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfiguration {

    private final JwtTokenFilter jwtTokenFilter;

    private final AuthEntryPointJwt authEntryPointJwt;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {

        httpSecurity
                .cors(AbstractHttpConfigurer::disable)
                .csrf(AbstractHttpConfigurer::disable)
                .exceptionHandling(
                        e -> e.authenticationEntryPoint(authEntryPointJwt))
                .authorizeHttpRequests(auth -> auth
                        // public endpoints
                        .requestMatchers(WhiteListUrls.getPaths()).permitAll()
                        // role based endpoints
                        .requestMatchers(UserBasedUrls.getPaths()).hasAnyAuthority(UserRoleType.ROLE_USER.name(),
                                UserRoleType.ROLE_ADMIN.name())
                        .requestMatchers(AdminBasedUrls.getPaths()).hasAuthority(UserRoleType.ROLE_ADMIN.name())
                        // All other endpoints require authentication
                        .anyRequest().authenticated()
                )
                // stateless session
                .sessionManagement(
                        sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

        httpSecurity.addFilterBefore(jwtTokenFilter, UsernamePasswordAuthenticationFilter.class);
        return httpSecurity.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration)
            throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
