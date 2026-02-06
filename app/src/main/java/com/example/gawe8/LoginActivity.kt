package com.example.gawe8

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.gawe8.databinding.ActivityLoginBinding
import com.example.gawe8.helper.ApiHelper
import com.example.gawe8.helper.LoginHelper
import com.example.gawe8.ui.RegisterActivity
import org.json.JSONObject

class LoginActivity : AppCompatActivity() {
    lateinit var binding: ActivityLoginBinding
    @SuppressLint("CommitPrefEdits")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        LoginHelper.cekLogin(){success,_ ->
            if(success){
                startActivity(Intent(this,MainActivity::class.java))
            }
        }

        binding.btnLogin.setOnClickListener {
            val bodyJson = JSONObject()
            bodyJson.put("email",binding.inputEmail.text)
            bodyJson.put("password",binding.inputPassword.text)

            ApiHelper.post("auth",bodyJson.toString()){success,response ->
                runOnUiThread{
                    val responseJson = JSONObject(response)
                    val data = responseJson.getJSONObject("data")
                    val message = responseJson.getString("message")

                    if (success){
                        Toast.makeText(this,message,Toast.LENGTH_SHORT).show()
                        val pref = getSharedPreferences("Auth", MODE_PRIVATE)
                        pref.edit().putString("id",data.getInt("id").toString()).apply()
                        startActivity(Intent(this,MainActivity::class.java))
                    }else{
                        Toast.makeText(this,message,Toast.LENGTH_SHORT).show()
                    }
                }
            }

            binding.txtClickRegister.setOnClickListener {
                startActivity(Intent(this,RegisterActivity::class.java))
            }
        }
    }
}