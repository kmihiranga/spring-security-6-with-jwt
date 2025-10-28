package com.netwizsoft.ding_api_connection_java_app.application.security;

import com.netwizsoft.ding_api_connection_java_app.application.security.dto.UserAuthDetail;
import com.netwizsoft.ding_api_connection_java_app.domain.account.User;
import com.netwizsoft.ding_api_connection_java_app.domain.account.UserRole;
import com.netwizsoft.ding_api_connection_java_app.domain.account.strategy.UserCreationalAndRetrievalStrategy;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserAuthenticationService implements UserDetailsService {

    private final UserCreationalAndRetrievalStrategy userCreationalAndRetrievalStrategy;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        try {

            log.info("Loading user by email.");

            // fetch user from db
            User user = userCreationalAndRetrievalStrategy.retrieveUserByEmail(username);

            // construct user auth details object
            UserAuthDetail userAuthDetail = new UserAuthDetail(user);

            return new org.springframework.security.core.userdetails.User(userAuthDetail.getUsername(),
                    userAuthDetail.getPassword(), getAuthorities(user.getRoles()));
        } catch (UsernameNotFoundException exception) {

            log.info("Unauthorized action. {}", exception.getMessage());

            throw new UsernameNotFoundException("Unauthorized action.");
        }
    }

    private List<SimpleGrantedAuthority> getAuthorities(Set<UserRole> roles) {
        return roles.stream().map(role -> new SimpleGrantedAuthority(role.getRole().name())).toList();
    }
}
