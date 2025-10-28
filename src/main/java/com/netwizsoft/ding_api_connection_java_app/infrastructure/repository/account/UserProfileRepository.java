package com.netwizsoft.ding_api_connection_java_app.infrastructure.repository.account;

import com.netwizsoft.ding_api_connection_java_app.domain.account.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserProfileRepository extends JpaRepository<UserProfile, String> {

    Optional<UserProfile> findByUserIdAndDeleted(String userId, boolean deleted);
}
