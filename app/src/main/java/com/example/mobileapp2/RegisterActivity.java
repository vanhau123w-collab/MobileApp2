package com.example.mobileapp2;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mobileapp2.model.AuthResponse;
import com.example.mobileapp2.model.RegisterRequest;
import com.example.mobileapp2.network.ApiClient;
import com.example.mobileapp2.network.ApiService;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.io.IOException;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RegisterActivity extends AppCompatActivity {

    private TextInputLayout textFieldUsername, textFieldFullName, textFieldEmail, textFieldPassword;
    private TextInputEditText editTextUsername, editTextFullName, editTextEmail, editTextPassword;
    private Button buttonRegister;
    private ApiService apiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        textFieldUsername = findViewById(R.id.textFieldUsername);
        textFieldFullName = findViewById(R.id.textFieldFullName);
        textFieldEmail = findViewById(R.id.textFieldEmail);
        textFieldPassword = findViewById(R.id.textFieldPassword);

        editTextUsername = findViewById(R.id.editTextUsername);
        editTextFullName = findViewById(R.id.editTextFullName);
        editTextEmail = findViewById(R.id.editTextEmail);
        editTextPassword = findViewById(R.id.editTextPassword);

        buttonRegister = findViewById(R.id.buttonRegister);

        apiService = ApiClient.getClient().create(ApiService.class);

        buttonRegister.setOnClickListener(v -> sendOtpAndProceed());
    }

    private void sendOtpAndProceed() {
        textFieldUsername.setError(null);
        textFieldFullName.setError(null);
        textFieldEmail.setError(null);
        textFieldPassword.setError(null);

        final String username = editTextUsername.getText().toString().trim();
        final String fullName = editTextFullName.getText().toString().trim();
        final String email = editTextEmail.getText().toString().trim();
        final String password = editTextPassword.getText().toString().trim();

        boolean isValid = true;
        if (TextUtils.isEmpty(username)) {
            textFieldUsername.setError("Tên đăng nhập không được để trống");
            isValid = false;
        }
        if (TextUtils.isEmpty(fullName)) {
            textFieldFullName.setError("Họ và tên không được để trống");
            isValid = false;
        }
        if (TextUtils.isEmpty(email)) {
            textFieldEmail.setError("Email không được để trống");
            isValid = false;
        }
        if (TextUtils.isEmpty(password)) {
            textFieldPassword.setError("Mật khẩu không được để trống");
            isValid = false;
        }

        if (!isValid) {
            return;
        }

        // Sử dụng constructor mới để chỉ gửi email và fullName
        RegisterRequest otpRequest = new RegisterRequest(email, fullName);
        Call<AuthResponse> call = apiService.register(otpRequest);

        call.enqueue(new Callback<AuthResponse>() {
            @Override
            public void onResponse(Call<AuthResponse> call, Response<AuthResponse> response) {
                if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                    Toast.makeText(RegisterActivity.this, "OTP đã được gửi. Vui lòng kiểm tra email.", Toast.LENGTH_SHORT).show();
                    
                    Intent intent = new Intent(RegisterActivity.this, OtpVerifyActivity.class);
                    intent.putExtra("USER_EMAIL", email);
                    intent.putExtra("USER_USERNAME", username);
                    intent.putExtra("USER_PASSWORD", password);
                    intent.putExtra("USER_FULLNAME", fullName);
                    startActivity(intent);
                    finish();

                } else {
                    int errorCode = response.code();
                    String errorMessage = response.message();
                    if (response.errorBody() != null) {
                        try {
                            errorMessage = response.errorBody().string();
                        } catch (IOException e) {
                            Log.e("RegisterActivity", "Error parsing error body", e);
                        }
                    }
                    Log.e("RegisterActivity", "API Error: Code " + errorCode + " - " + errorMessage);
                    Toast.makeText(RegisterActivity.this, "Gửi OTP thất bại. Mã lỗi: " + errorCode, Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<AuthResponse> call, Throwable t) {
                Log.e("RegisterActivity", "Network Failure: " + t.getMessage(), t);
                Toast.makeText(RegisterActivity.this, "Lỗi kết nối: " + t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}
