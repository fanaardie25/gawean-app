package com.example.gawe8.ui

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ListView
import com.example.gawe8.R
import com.example.gawe8.adapter.ApplicationAdapter
import com.example.gawe8.adapter.ExploreAdapter
import com.example.gawe8.data.Job
import com.example.gawe8.helper.ApiHelper
import org.json.JSONObject


class ApplicationListFragment : Fragment() {


    var joblist = mutableListOf<Job>()
    lateinit var adapter: ApplicationAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_application_list, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val listView = view.findViewById<ListView>(R.id.lv_application)

        adapter = ApplicationAdapter(joblist,requireContext())

        ApiHelper.get("job-applications"){ success, response ->
            requireActivity().runOnUiThread {
                val responseJson = JSONObject(response)
                val dataArray = responseJson.getJSONArray("data")

                if (success){
                    val jobs = (0 until dataArray.length()).map { i ->
                        val item = dataArray.getJSONObject(i)
                        val job = item.getJSONObject("job")
                        val company = job.getJSONObject("company")

                        Job(
                            id = job.getInt("id"),
                            name = job.getString("name"),
                            companyName = company.getString("name"),
                            locationType = job.getString("locationType"),
                            locationRegion = job.getString("locationRegion"),
                            yearOfExperience = job.getString("yearOfExperience"),
                            quota = job.getInt("quota"),
                            status = item.getString("status")
                        )

                    }
                    joblist.addAll(jobs)
                    adapter.notifyDataSetChanged()
                }
            }
        }

        listView.adapter = adapter
    }

    companion object {
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            ApplicationListFragment().apply {
            }
    }
}