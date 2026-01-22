package com.example.mobileapp2.model;

import com.google.gson.annotations.SerializedName;

public class LoginRequest {

    // Sửa lại cho đúng với backend
    @SerializedName("emailOrUsername")
    private String emailOrUsername;

    @SerializedName("password")
    private String password;

    public LoginRequest(String emailOrUsername, String password) {
        this.emailOrUsername = emailOrUsername;
        this.password = password;
    }
}
