package com.netwizsoft.ding_api_connection_java_app.common;

import lombok.Getter;

import java.util.Arrays;

@Getter
public enum WhiteListUrls {

    // welcome
    WELCOME("/api/V1/welcome"),
    SIGNIN("/api/V1/auth/signin"),
    SIGNUP("/api/V1/auth/signup");

    private final String path;

    WhiteListUrls(String path) {
        this.path = path;
    }

    public static String[] getPaths() {
        return Arrays.stream(WhiteListUrls.values())
                .map(WhiteListUrls::getPath).toArray(String[]::new);
    }
}
