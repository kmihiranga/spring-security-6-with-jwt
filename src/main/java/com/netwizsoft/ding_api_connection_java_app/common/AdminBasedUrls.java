package com.netwizsoft.ding_api_connection_java_app.common;

import lombok.Getter;

import java.util.Arrays;

@Getter
public enum AdminBasedUrls {

    // Profile
    ADMIN_PROFILE("/api/V1/admin/**");

    private final String path;

    AdminBasedUrls(String path) {
        this.path = path;
    }

    public static String[] getPaths() {
        return Arrays.stream(AdminBasedUrls.values())
                .map(AdminBasedUrls::getPath).toArray(String[]::new);
    }
}
