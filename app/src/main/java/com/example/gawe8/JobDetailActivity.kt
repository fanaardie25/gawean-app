package com.example.gawe8

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.gawe8.databinding.ActivityJobDetailBinding
import com.example.gawe8.helper.ApiHelper
import com.example.gawe8.ui.AboutCompanyFragment
import com.example.gawe8.ui.AboutJobFragment
import com.google.android.material.tabs.TabLayout
import org.json.JSONObject

class JobDetailActivity : AppCompatActivity() {
    lateinit var binding: ActivityJobDetailBinding
    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityJobDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val jobId: Int = intent.getIntExtra("jobId",0)
        var companyDesc: String = ""
        var jobDesc1: String = ""
        var jobDesc2: String = ""
        var jobDesc3: String = ""



        ApiHelper.get("jobs/$jobId"){success,response ->
            runOnUiThread{
                val responseJson =  JSONObject(response)
                if (success){
                    val data = responseJson.getJSONObject("data")
                    val company = data.getJSONObject("company")

                    binding.vhName.text = data.getString("name")
                    binding.vhCompany.text = company.getString("name")
                    binding.vhLocation.text = "${data.getString("locationType")} (${data.getString("locationRegion")})"
                    binding.vhExperience.text = "Min ${data.getString("yearOfExperience")} year of experience"

                    companyDesc = company.getString("overview")
                    jobDesc1 = data.getString("responsibilities")
                    jobDesc2 = data.getString("qualifications")
                    jobDesc3 = data.getString("softSkills")
                }
            }
        }

        supportFragmentManager.beginTransaction().replace(R.id.container_detail,AboutCompanyFragment.newInstance(companyDesc)).commit()

        binding.tabLayout.addOnTabSelectedListener(object: TabLayout.OnTabSelectedListener{
            override fun onTabSelected(tab: TabLayout.Tab?) {
               val fragment = when(tab?.position){
                   0 -> AboutCompanyFragment.newInstance(companyDesc)
                   1 -> AboutJobFragment.newInstance(jobDesc1,jobDesc2,jobDesc3)
                   else -> AboutCompanyFragment.newInstance(companyDesc)
               }

                supportFragmentManager.beginTransaction().replace(R.id.container_detail,fragment).commit()
            }

            override fun onTabUnselected(tab: TabLayout.Tab?) {

            }

            override fun onTabReselected(tab: TabLayout.Tab?) {

            }

        })

        binding.btnApply.setOnClickListener {
            ApiHelper.postNoBody("jobs/${jobId}/apply") { succes, response ->
                runOnUiThread {
                    if (succes) {
                        Toast.makeText(
                            this,
                            "success apply job",
                            Toast.LENGTH_SHORT
                        ).show()
                    } else {
                        Toast.makeText(
                            this,
                            "success apply job",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
            }
        }
    }
}