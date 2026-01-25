package com.example.mobileapp2.network;

import com.example.mobileapp2.model.AuthResponse;
import com.example.mobileapp2.model.ForgotPasswordRequest;
import com.example.mobileapp2.model.LoginRequest;
import com.example.mobileapp2.model.OtpVerifyRequest;
import com.example.mobileapp2.model.RegisterRequest;
import com.example.mobileapp2.model.ResendOtpRequest;
import com.example.mobileapp2.model.ResetPasswordRequest;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface ApiService {

    // --- AUTH REGISTRATION --- 
    @POST("api/auth/send-registration-otp")
    Call<AuthResponse> register(@Body RegisterRequest request);

    @POST("api/auth/verify-registration-otp")
    Call<AuthResponse> verifyOtp(@Body OtpVerifyRequest request);

    @POST("api/auth/send-registration-otp")
    Call<AuthResponse> resendOtp(@Body ResendOtpRequest request);

    // --- AUTH LOGIN --- 
    @POST("api/auth/login")
    Call<AuthResponse> login(@Body LoginRequest request);

    // --- PASSWORD RESET --- 
    @POST("api/auth/send-password-reset-otp")
    Call<AuthResponse> sendPasswordResetOtp(@Body ForgotPasswordRequest request);

    @POST("api/auth/reset-password-otp")
    Call<AuthResponse> resetPasswordWithOtp(@Body ResetPasswordRequest request);
}
