package com.netwizsoft.ding_api_connection_java_app.domain.account;

import lombok.Getter;
import lombok.ToString;

@Getter
public enum UserRoleType {

    ROLE_USER,
    ROLE_ADMIN;

    @Override
    public String toString() {
        switch (this) {
            case ROLE_USER -> {
                return "ROLE_USER";
            }
            case ROLE_ADMIN -> {
                return "ROLE_ADMIN";
            }
            default -> {
                throw new IllegalArgumentException();
            }
        }
    }
}
