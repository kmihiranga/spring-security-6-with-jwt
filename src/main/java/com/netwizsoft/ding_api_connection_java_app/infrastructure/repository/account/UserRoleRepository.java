package com.netwizsoft.ding_api_connection_java_app.infrastructure.repository.account;

import com.netwizsoft.ding_api_connection_java_app.domain.account.UserRole;
import com.netwizsoft.ding_api_connection_java_app.domain.account.UserRoleType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRoleRepository extends JpaRepository<UserRole, String> {

   UserRole findByRoleAndDeleted(UserRoleType roleName, boolean deleted);
}
