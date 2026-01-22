package com.example.mobileapp2.network;

import com.example.mobileapp2.model.AuthResponse;
import com.example.mobileapp2.model.LoginRequest;
import com.example.mobileapp2.model.OtpVerifyRequest;
import com.example.mobileapp2.model.RegisterRequest;
import com.example.mobileapp2.model.ResendOtpRequest;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface ApiService {

    // Sửa lại: Trỏ đến endpoint gửi OTP đăng ký
    @POST("api/auth/send-registration-otp")
    Call<AuthResponse> register(@Body RegisterRequest request);

    @POST("api/auth/login")
    Call<AuthResponse> login(@Body LoginRequest request);

    // Sửa lại: Trỏ đến endpoint xác thực OTP đăng ký
    @POST("api/auth/verify-registration-otp")
    Call<AuthResponse> verifyOtp(@Body OtpVerifyRequest request);

    // Sửa lại: Trỏ đến đúng endpoint để gửi lại OTP (sửa lỗi 404)
    @POST("api/auth/send-registration-otp")
    Call<AuthResponse> resendOtp(@Body ResendOtpRequest request);
}
