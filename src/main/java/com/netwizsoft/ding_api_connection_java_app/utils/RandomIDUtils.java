package com.netwizsoft.ding_api_connection_java_app.utils;

import java.util.UUID;

public class RandomIDUtils {

    public static String generateRandomID() {
        return UUID.randomUUID().toString();
    }
}
