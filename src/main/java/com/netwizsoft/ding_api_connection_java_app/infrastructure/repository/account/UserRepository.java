package com.netwizsoft.ding_api_connection_java_app.infrastructure.repository.account;

import com.netwizsoft.ding_api_connection_java_app.domain.account.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, String> {

    Optional<User> findByEmailAndDeleted(String email, boolean deleted);

    Optional<User> findByIdAndDeleted(String id,  boolean deleted);
}
