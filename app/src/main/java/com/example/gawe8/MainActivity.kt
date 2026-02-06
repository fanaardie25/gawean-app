package com.example.gawe8

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.gawe8.databinding.ActivityMainBinding
import com.example.gawe8.helper.LoginHelper
import com.example.gawe8.ui.AboutCompanyFragment
import com.example.gawe8.ui.AboutJobFragment
import com.example.gawe8.ui.ApplicationListFragment
import com.example.gawe8.ui.ExploreFragment
import com.example.gawe8.ui.MyJobFragment
import com.example.gawe8.ui.ProfileFragment
import com.google.android.material.tabs.TabLayout

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val pref = getSharedPreferences("Auth", MODE_PRIVATE)
        val user = pref.getString("id",null)



        LoginHelper.cekLogin(){ success, _ ->
            if(!success){
                startActivity(Intent(this,LoginActivity::class.java))
            }
        }

        supportFragmentManager.beginTransaction().replace(R.id.container_main,ExploreFragment()).commit()

        binding.tabMain.addOnTabSelectedListener(object: TabLayout.OnTabSelectedListener{
            override fun onTabSelected(tab: TabLayout.Tab?) {
                val fragment = when(tab?.position){
                    0 -> ExploreFragment()
                    1 -> MyJobFragment()
                    2 -> ProfileFragment()
                    else -> ExploreFragment()
                }

                supportFragmentManager.beginTransaction().replace(R.id.container_main,fragment).commit()
            }

            override fun onTabUnselected(tab: TabLayout.Tab?) {

            }

            override fun onTabReselected(tab: TabLayout.Tab?) {

            }

        })
    }
}