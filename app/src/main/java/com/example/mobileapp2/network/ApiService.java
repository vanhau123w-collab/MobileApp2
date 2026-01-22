package com.example.mobileapp2.network;

import com.example.mobileapp2.model.AuthResponse;
import com.example.mobileapp2.model.LoginRequest;
import com.example.mobileapp2.model.RegisterRequest;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface ApiService {

    @POST("api/auth/register")
    Call<AuthResponse> register(@Body RegisterRequest request);

    @POST("api/auth/login")
    Call<AuthResponse> login(@Body LoginRequest request);
}
