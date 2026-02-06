package com.example.gawe8.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.gawe8.LoginActivity
import com.example.gawe8.MainActivity
import com.example.gawe8.R
import com.example.gawe8.databinding.ActivityRegisterBinding
import com.example.gawe8.helper.ApiHelper
import org.json.JSONObject

class RegisterActivity : AppCompatActivity() {
    lateinit var binding: ActivityRegisterBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.txtClickLogin.setOnClickListener {
            startActivity(Intent(this,LoginActivity::class.java))
        }

        binding.btnRegister.setOnClickListener {
            val bodyJson = JSONObject()
            bodyJson.put("fullname",binding.inputName.text)
            bodyJson.put("email",binding.inputEmail.text)
            bodyJson.put("phoneNumber",binding.inputPhone.text)
            bodyJson.put("password",binding.inputPassword.text)
            bodyJson.put("confirmPassword",binding.inputPasswordConf.text)

            ApiHelper.post("register",bodyJson.toString()){success,response ->
                val responseJson = JSONObject(response)
                val message = responseJson.getString("message")

                if (success){
                    Toast.makeText(this,message, Toast.LENGTH_SHORT).show()
                    startActivity(Intent(this, LoginActivity::class.java))
                }else{
                    Toast.makeText(this,message, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}