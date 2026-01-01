package com.doco.store.ui.auth

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.doco.store.R
//import com.doco.store.api.AuthApi
//import com.doco.store.api.LoginRequest
//import com.doco.store.api.RetrofitClient
import com.doco.store.ui.dashboard.DashboardActivity;
import com.doco.store.utils.SessionManager
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val session = SessionManager(this)
      /*  val api = RetrofitClient.getClient().create(AuthApi::class.java)

        val username = findViewById<EditText>(R.id.etUsername)
        val password = findViewById<EditText>(R.id.etPassword)
        val loginBtn = findViewById<Button>(R.id.btnLogin)

        loginBtn.setOnClickListener {
            api.login(LoginRequest(username.text.toString(), password.text.toString()))
                .enqueue(object : Callback<com.doco.store.api.LoginResponse> {
                    override fun onResponse(call: Call<com.doco.store.api.LoginResponse>, response: Response<com.doco.store.api.LoginResponse>) {
                        if (response.isSuccessful) {
                            session.saveToken(response.body()!!.access)
                            startActivity(Intent(this@LoginActivity, DashboardActivity::class.java))
                            finish()
                        } else {
                            Toast.makeText(this@LoginActivity, "Login failed / Not approved", Toast.LENGTH_LONG).show()
                        }
                    }

                    override fun onFailure(call: Call<com.doco.store.api.LoginResponse>, t: Throwable) {
                        Toast.makeText(this@LoginActivity, t.message, Toast.LENGTH_LONG).show()
                    }
                })
        }*/
    }
}