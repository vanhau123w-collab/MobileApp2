package com.example.mobileapp2;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mobileapp2.model.AuthResponse;
import com.example.mobileapp2.model.LoginRequest;
import com.example.mobileapp2.network.ApiClient;
import com.example.mobileapp2.network.ApiService;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.io.IOException;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginActivity extends AppCompatActivity {

    private TextInputLayout textFieldEmail, textFieldPassword;
    private TextInputEditText editTextEmail, editTextPassword;
    private Button buttonLogin;
    private TextView textViewRegister;
    private ApiService apiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Ánh xạ các TextInputLayout
        textFieldEmail = findViewById(R.id.textFieldEmail);
        textFieldPassword = findViewById(R.id.textFieldPassword);

        // Ánh xạ các TextInputEditText
        editTextEmail = findViewById(R.id.editTextEmail);
        editTextPassword = findViewById(R.id.editTextPassword);
        
        buttonLogin = findViewById(R.id.buttonLogin);
        textViewRegister = findViewById(R.id.textViewRegister);

        apiService = ApiClient.getClient().create(ApiService.class);

        buttonLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loginUser();
            }
        });

        textViewRegister.setOnClickListener(v -> {
            startActivity(new Intent(LoginActivity.this, RegisterActivity.class));
        });
    }

    private void loginUser() {
        // Reset lỗi trước khi kiểm tra
        textFieldEmail.setError(null);
        textFieldPassword.setError(null);

        String email = editTextEmail.getText().toString().trim();
        String password = editTextPassword.getText().toString().trim();

        // Kiểm tra dữ liệu nhập vào
        boolean isValid = true;
        if (TextUtils.isEmpty(email)) {
            textFieldEmail.setError("Email không được để trống");
            isValid = false;
        }
        if (TextUtils.isEmpty(password)) {
            textFieldPassword.setError("Mật khẩu không được để trống");
            isValid = false;
        }

        if (!isValid) {
            return; // Dừng lại nếu có lỗi
        }

        // --- Gọi API đăng nhập ---
        LoginRequest loginRequest = new LoginRequest(email, password);
        Call<AuthResponse> call = apiService.login(loginRequest);

        call.enqueue(new Callback<AuthResponse>() {
            @Override
            public void onResponse(Call<AuthResponse> call, Response<AuthResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    AuthResponse authResponse = response.body();
                    if (authResponse.isSuccess()) {
                        Toast.makeText(LoginActivity.this, "Đăng nhập thành công!", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(LoginActivity.this, MainActivity.class));
                        finish(); // Ngăn người dùng quay lại màn hình đăng nhập
                    } else {
                        Toast.makeText(LoginActivity.this, "Đăng nhập thất bại: " + authResponse.getMessage(), Toast.LENGTH_LONG).show();
                    }
                } else {
                    // Ghi lại log lỗi chi tiết hơn
                    int errorCode = response.code();
                    String errorMessage = response.message();
                    if (response.errorBody() != null) {
                        try {
                            errorMessage = response.errorBody().string();
                        } catch (IOException e) {
                            Log.e("LoginActivity", "Error parsing error body", e);
                        }
                    }
                    Log.e("LoginActivity", "API Error: Code " + errorCode + " - " + errorMessage);
                    Toast.makeText(LoginActivity.this, "Đăng nhập thất bại. Mã lỗi: " + errorCode, Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<AuthResponse> call, Throwable t) {
                Log.e("LoginActivity", "Network Failure: " + t.getMessage(), t);
                Toast.makeText(LoginActivity.this, "Lỗi kết nối: " + t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}