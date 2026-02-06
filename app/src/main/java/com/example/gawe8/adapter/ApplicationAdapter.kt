package com.example.gawe8.adapter

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.Button
import android.widget.TextView
import androidx.cardview.widget.CardView
import com.example.gawe8.R
import com.example.gawe8.data.Job

class ApplicationAdapter(
    private val jobList: List<Job>,
    private val context: Context,
): BaseAdapter() {
    override fun getCount(): Int = jobList.size

    override fun getItem(position: Int): Any  = jobList[position]

    override fun getItemId(position: Int): Long = position.toLong()

    @SuppressLint("SetTextI18n")
    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view = convertView ?: LayoutInflater.from(context).inflate(R.layout.item_card_application,parent,false)

        val vhName: TextView = view.findViewById(R.id.vh_name)
        val vhCompany: TextView = view.findViewById(R.id.vh_company)
        val vhLocation: TextView = view.findViewById(R.id.vh_location)
        val vhExperience: TextView = view.findViewById(R.id.vh_experience)
        val btnStatus: Button = view.findViewById(R.id.btn_status)

        val job = jobList[position]
        vhName.text = job.name
        vhCompany.text = job.companyName
        vhCompany.text = job.companyName
        vhLocation.text = "${job.locationType} (${job.locationRegion})"
        vhExperience.text = "Min ${job.yearOfExperience} years of experience"

        if (job.status != "Applied"){
            btnStatus.text = "Accepted"
        }

        return  view
    }
}