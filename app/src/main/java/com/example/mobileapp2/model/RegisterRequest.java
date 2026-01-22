package com.example.mobileapp2.model;

import com.google.gson.annotations.SerializedName;

public class RegisterRequest {

    @SerializedName("username")
    private String username;

    @SerializedName("email")
    private String email;

    @SerializedName("password")
    private String password;

    @SerializedName("fullName")
    private String fullName;

    // Constructor for the actual registration API call
    public RegisterRequest(String username, String email, String password, String fullName) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.fullName = fullName;
    }

    // Overloaded constructor for just sending the OTP
    public RegisterRequest(String email, String fullName) {
        this.email = email;
        this.fullName = fullName;
        // Other fields are null and will be ignored by Gson
    }
}
