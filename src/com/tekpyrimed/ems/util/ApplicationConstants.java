package com.tekpyrimed.ems.util;

import java.util.Map;

public class ApplicationConstants {

    private ApplicationConstants() {
    }

    public static final int MAX_LOGIN_ATTEMPTS = 3;

    public static final Map<String, String> USERS = Map.of(
            "admin", "admin123",
            "hr", "hr123",
            "siva", "siva123"
    );

    public static final String ACTIVE = "ACTIVE";
    public static final String INACTIVE = "INACTIVE";
    public static final String SUSPENDED = "SUSPENDED";
}