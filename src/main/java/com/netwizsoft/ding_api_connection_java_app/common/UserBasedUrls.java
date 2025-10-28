package com.netwizsoft.ding_api_connection_java_app.common;

import lombok.Getter;

import java.util.Arrays;

@Getter
public enum UserBasedUrls {

    // Profile
    USER_PROFILE("/api/V1/user/**");

    private final String path;

    UserBasedUrls(String path) {
        this.path = path;
    }

    public static String[] getPaths() {
        return Arrays.stream(UserBasedUrls.values())
                .map(UserBasedUrls::getPath).toArray(String[]::new);
    }
}
