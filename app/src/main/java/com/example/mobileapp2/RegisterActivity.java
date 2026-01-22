package com.example.mobileapp2;

import android.os.Bundle;
import android.text.TextUtils;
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

        // Ánh xạ các TextInputLayout
        textFieldUsername = findViewById(R.id.textFieldUsername);
        textFieldFullName = findViewById(R.id.textFieldFullName);
        textFieldEmail = findViewById(R.id.textFieldEmail);
        textFieldPassword = findViewById(R.id.textFieldPassword);

        // Ánh xạ các TextInputEditText
        editTextUsername = findViewById(R.id.editTextUsername);
        editTextFullName = findViewById(R.id.editTextFullName);
        editTextEmail = findViewById(R.id.editTextEmail);
        editTextPassword = findViewById(R.id.editTextPassword);

        buttonRegister = findViewById(R.id.buttonRegister);

        apiService = ApiClient.getClient().create(ApiService.class);

        buttonRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                registerUser();
            }
        });
    }

    private void registerUser() {
        // Reset lỗi trước khi kiểm tra
        textFieldUsername.setError(null);
        textFieldFullName.setError(null);
        textFieldEmail.setError(null);
        textFieldPassword.setError(null);

        String username = editTextUsername.getText().toString().trim();
        String fullName = editTextFullName.getText().toString().trim();
        String email = editTextEmail.getText().toString().trim();
        String password = editTextPassword.getText().toString().trim();

        // Kiểm tra dữ liệu nhập vào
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
            return; // Dừng lại nếu có lỗi
        }

        // --- Gọi API đăng ký ---
        RegisterRequest registerRequest = new RegisterRequest(username, email, password, fullName);
        Call<AuthResponse> call = apiService.register(registerRequest);

        call.enqueue(new Callback<AuthResponse>() {
            @Override
            public void onResponse(Call<AuthResponse> call, Response<AuthResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    AuthResponse authResponse = response.body();
                    if (authResponse.isSuccess()) {
                        Toast.makeText(RegisterActivity.this, "Đăng ký thành công!", Toast.LENGTH_SHORT).show();
                        finish(); // Quay trở lại màn hình đăng nhập
                    } else {
                        // Hiển thị lỗi từ server
                        Toast.makeText(RegisterActivity.this, "Đăng ký thất bại: " + authResponse.getMessage(), Toast.LENGTH_LONG).show();
                    }
                } else {
                    // Hiển thị lỗi HTTP (ví dụ: 400 Bad Request)
                    Toast.makeText(RegisterActivity.this, "Đăng ký thất bại: " + response.message(), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<AuthResponse> call, Throwable t) {
                // Hiển thị lỗi kết nối
                Toast.makeText(RegisterActivity.this, "Lỗi kết nối: " + t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}
