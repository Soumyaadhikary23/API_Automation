package com.rebelfoods.eatsure.auth;

public class TokenManager {

    private static String darthVaderTokenAndroid;
    private static String darthVaderTokenIos;

    public static void setAndroidToken(String token) {
        darthVaderTokenAndroid = token;
    }

    public static void setIosToken(String token) {
        darthVaderTokenIos = token;
    }

    public static String getToken(String clientOs) {

        if(clientOs == null) {

            throw new RuntimeException("Client OS is null");
        }

        if(clientOs.equals("eatsure_android")) {
            return darthVaderTokenAndroid;
        }

        else if(clientOs.equals("eatsure_ios")) {
            return darthVaderTokenIos;
        }
       
        throw new RuntimeException("Invalid client OS: " + clientOs);
    }
}
