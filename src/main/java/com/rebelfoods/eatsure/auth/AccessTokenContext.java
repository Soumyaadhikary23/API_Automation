package com.rebelfoods.eatsure.auth;

public final class AccessTokenContext {

    private static volatile String accessToken;

    private AccessTokenContext() {
    }

    public static String getAccessToken() {
        return accessToken;
    }

    public static void setAccessToken(String accessToken) {
        AccessTokenContext.accessToken = accessToken;
    }

    public static void clear() {
        accessToken = null;
    }
}
