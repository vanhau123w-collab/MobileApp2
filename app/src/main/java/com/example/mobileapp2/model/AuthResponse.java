package com.example.mobileapp2.model;

import com.google.gson.annotations.SerializedName;

public class AuthResponse {

    @SerializedName("success")
    private boolean success;

    @SerializedName("message")
    private String message;

    @SerializedName("token") // Thêm annotation này
    private String token; // Thêm trường token

    // You can add other fields from the response if needed, for example:
    // @SerializedName("data")
    // private UserData data;

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public String getToken() { // Thêm getter cho token
        return token;
    }

    // public UserData getData() {
    //     return data;
    // }
}
