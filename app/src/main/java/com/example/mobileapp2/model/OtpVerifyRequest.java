package com.example.mobileapp2.model;

import com.google.gson.annotations.SerializedName;

// Sửa lại hoàn toàn để khớp với endpoint /verify-registration-otp
public class OtpVerifyRequest {

    @SerializedName("email")
    private String email;

    @SerializedName("otpCode")
    private String otpCode;

    @SerializedName("username")
    private String username;

    @SerializedName("password")
    private String password;

    @SerializedName("fullName")
    private String fullName;

    public OtpVerifyRequest(String email, String otpCode, String username, String password, String fullName) {
        this.email = email;
        this.otpCode = otpCode;
        this.username = username;
        this.password = password;
        this.fullName = fullName;
    }
}
