package com.example.mobileapp2

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import com.example.mobileapp2.model.AuthResponse
import com.example.mobileapp2.model.OtpVerifyRequest
import com.example.mobileapp2.model.ResendOtpRequest
import com.example.mobileapp2.network.ApiClient
import com.example.mobileapp2.network.ApiService
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class OtpVerifyActivity : AppCompatActivity() {

    private lateinit var editTextOtp: EditText
    private lateinit var buttonVerify: Button
    private lateinit var textViewResend: TextView
    private lateinit var apiService: ApiService

    // Biến để lưu trữ thông tin từ RegisterActivity
    private var userEmail: String? = null
    private var userUsername: String? = null
    private var userPassword: String? = null
    private var userFullName: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_otp_verify)

        editTextOtp = findViewById(R.id.editTextOtp)
        buttonVerify = findViewById(R.id.buttonVerify)
        textViewResend = findViewById(R.id.textViewResend)

        apiService = ApiClient.getClient().create(ApiService::class.java)

        // Lấy tất cả dữ liệu từ Intent
        userEmail = intent.getStringExtra("USER_EMAIL")
        userUsername = intent.getStringExtra("USER_USERNAME")
        userPassword = intent.getStringExtra("USER_PASSWORD")
        userFullName = intent.getStringExtra("USER_FULLNAME")

        // Kiểm tra xem dữ liệu có bị thiếu không
        if (userEmail == null || userUsername == null || userPassword == null || userFullName == null) {
            Toast.makeText(this, "Lỗi: Thiếu thông tin đăng ký.", Toast.LENGTH_LONG).show()
            finish()
            return
        }

        buttonVerify.setOnClickListener {
            verifyRegistration()
        }

        textViewResend.setOnClickListener {
            resendOtp()
        }
    }

    private fun verifyRegistration() {
        val otp = editTextOtp.text.toString().trim()

        if (otp.length != 6) {
            Toast.makeText(this, "Vui lòng nhập mã OTP gồm 6 chữ số", Toast.LENGTH_SHORT).show()
            return
        }

        // Tạo request hoàn chỉnh
        val verifyRequest = OtpVerifyRequest(userEmail!!, otp, userUsername!!, userPassword!!, userFullName!!)
        val call = apiService.verifyOtp(verifyRequest)

        call.enqueue(object : Callback<AuthResponse> {
            override fun onResponse(call: Call<AuthResponse>, response: Response<AuthResponse>) {
                if (response.isSuccessful && response.body()?.isSuccess == true) {
                    saveJwtToken(response.body()?.token)
                    Toast.makeText(this@OtpVerifyActivity, "Đăng ký và xác thực thành công!", Toast.LENGTH_SHORT).show()
                    val intent = Intent(this@OtpVerifyActivity, MainActivity::class.java)
                    startActivity(intent)
                    finishAffinity()
                } else {
                    val errorCode = response.code()
                    val errorMessage = try { response.errorBody()?.string() } catch (e: Exception) { response.message() }
                    Log.e("OtpVerifyActivity", "API Error: Code $errorCode - $errorMessage")
                    Toast.makeText(this@OtpVerifyActivity, "Xác thực thất bại. Mã lỗi: $errorCode", Toast.LENGTH_LONG).show()
                }
            }

            override fun onFailure(call: Call<AuthResponse>, t: Throwable) {
                Log.e("OtpVerifyActivity", "Network Failure: ${t.message}", t)
                Toast.makeText(this@OtpVerifyActivity, "Lỗi kết nối: ${t.message}", Toast.LENGTH_LONG).show()
            }
        })
    }

    private fun resendOtp() {
        // Backend của bạn yêu cầu fullName khi gửi OTP, nhưng ở màn hình này chỉ có email.
        // Chúng ta sẽ tạm thời chỉ gửi email. Nếu backend yêu cầu thêm, cần phải điều chỉnh lại.
        val resendRequest = ResendOtpRequest(userEmail!!)
        val call = apiService.resendOtp(resendRequest)

        call.enqueue(object : Callback<AuthResponse> {
            override fun onResponse(call: Call<AuthResponse>, response: Response<AuthResponse>) {
                if (response.isSuccessful && response.body()?.isSuccess == true) {
                    Toast.makeText(this@OtpVerifyActivity, "Đã gửi lại OTP. Vui lòng kiểm tra email.", Toast.LENGTH_SHORT).show()
                } else {
                    val errorCode = response.code()
                    val errorMessage = try { response.errorBody()?.string() } catch (e: Exception) { response.message() }
                    Log.e("OtpVerifyActivity", "API Error (Resend): Code $errorCode - $errorMessage")
                    Toast.makeText(this@OtpVerifyActivity, "Gửi lại OTP thất bại. Mã lỗi: $errorCode", Toast.LENGTH_LONG).show()
                }
            }

            override fun onFailure(call: Call<AuthResponse>, t: Throwable) {
                Log.e("OtpVerifyActivity", "Network Failure (Resend): ${t.message}", t)
                Toast.makeText(this@OtpVerifyActivity, "Lỗi kết nối: ${t.message}", Toast.LENGTH_LONG).show()
            }
        })
    }

    private fun saveJwtToken(token: String?) {
        if (token == null) return
        val sharedPreferences: SharedPreferences = getSharedPreferences("auth_prefs", Context.MODE_PRIVATE)
        val editor = sharedPreferences.edit()
        editor.putString("jwt_token", token)
        editor.apply()
    }
}
