package com.netwizsoft.ding_api_connection_java_app.common;

import lombok.Getter;

@Getter
public enum Languages {

    EN_US("en-US");

    private final String language;

    private Languages(String language) {
        this.language = language;
    }
}
