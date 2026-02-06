package com.example.gawe8.ui

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import android.widget.ListView
import android.widget.Toast
import com.example.gawe8.JobDetailActivity
import com.example.gawe8.R
import com.example.gawe8.adapter.ExploreAdapter
import com.example.gawe8.data.Job
import com.example.gawe8.helper.ApiHelper
import com.google.android.material.tabs.TabLayout
import com.google.android.material.textfield.TextInputEditText
import org.json.JSONObject

class ExploreFragment : Fragment() {

    var joblist = mutableListOf<Job>()
    lateinit var adapter: ExploreAdapter
    lateinit var search: TextInputEditText
    lateinit var tab: TabLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_explore, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val listView = view.findViewById<ListView>(R.id.lv_explore)
        search  = view.findViewById(R.id.input_search)
        tab = view.findViewById(R.id.tab_explore)

        adapter = ExploreAdapter(
            jobList = joblist,
            context = requireContext(),
            onApply = { job ->
                ApiHelper.postNoBody("jobs/${job.id}/apply") { succes, response ->
                    requireActivity().runOnUiThread {
                        if (succes) {
                            Toast.makeText(
                                requireActivity(),
                                "success apply job",
                                Toast.LENGTH_SHORT
                            ).show()
                        } else {
                            Toast.makeText(
                                requireActivity(),
                                "success apply job",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                }
            },
            onClick = {job ->
                val intent = Intent(requireActivity(),JobDetailActivity::class.java)
                intent.putExtra("jobId",job.id)
                startActivity(intent)
            }
        )

        search.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH || actionId == EditorInfo.IME_ACTION_DONE){
                val param: String = search.text.toString()
                getBySearch(param)
                true
            }else {
                getAll()
                false
            }
        }

        tab.addOnTabSelectedListener(object: TabLayout.OnTabSelectedListener{
            override fun onTabSelected(tab: TabLayout.Tab?) {
               when(tab?.position){
                   0 -> getAll()
                   1 -> getByLocation("onsite")
                   2 -> getByLocation("remote")
                   else -> getAll()
               }
            }

            override fun onTabUnselected(tab: TabLayout.Tab?) {

            }

            override fun onTabReselected(tab: TabLayout.Tab?) {

            }

        })

        getAll()
        listView.adapter = adapter

    }

    private fun getAll(){
        joblist.clear()
        ApiHelper.get("jobs"){success,response ->
            requireActivity().runOnUiThread {
                val responseJson = JSONObject(response)
                val dataArray = responseJson.getJSONArray("data")

                if (success){
                    val jobs = (0 until dataArray.length()).map { i ->
                        val item = dataArray.getJSONObject(i)
                        val company = item.getJSONObject("company")
                        
                        Job(
                            id = item.getInt("id"),
                            name = item.getString("name"),
                            companyName = company.getString("name"),
                            locationType = item.getString("locationType"),
                            locationRegion = item.getString("locationRegion"),
                            yearOfExperience = item.getString("yearOfExperience"),
                            quota = item.getInt("quota"),
                        )

                    }
                    joblist.addAll(jobs)

                    adapter.notifyDataSetChanged()
                }
            }
        }
    }

    private fun getBySearch(param: String){
        joblist.clear()
        ApiHelper.get("jobs?search=$param"){success,response ->
            requireActivity().runOnUiThread {
                val responseJson = JSONObject(response)
                val dataArray = responseJson.getJSONArray("data")

                if (success){
                    val jobs = (0 until dataArray.length()).map { i ->
                        val item = dataArray.getJSONObject(i)
                        val company = item.getJSONObject("company")

                        Job(
                            id = item.getInt("id"),
                            name = item.getString("name"),
                            companyName = company.getString("name"),
                            locationType = item.getString("locationType"),
                            locationRegion = item.getString("locationRegion"),
                            yearOfExperience = item.getString("yearOfExperience"),
                            quota = item.getInt("quota"),
                        )

                    }
                    joblist.addAll(jobs)
                    adapter.notifyDataSetChanged()
                }
            }
        }
    }

    private fun getByLocation(param: String){
        joblist.clear()
        ApiHelper.get("jobs?location=$param"){success,response ->
            requireActivity().runOnUiThread {
                val responseJson = JSONObject(response)
                val dataArray = responseJson.getJSONArray("data")

                if (success){
                    val jobs = (0 until dataArray.length()).map { i ->
                        val item = dataArray.getJSONObject(i)
                        val company = item.getJSONObject("company")

                        Job(
                            id = item.getInt("id"),
                            name = item.getString("name"),
                            companyName = company.getString("name"),
                            locationType = item.getString("locationType"),
                            locationRegion = item.getString("locationRegion"),
                            yearOfExperience = item.getString("yearOfExperience"),
                            quota = item.getInt("quota"),
                        )

                    }
                    joblist.addAll(jobs)
                    adapter.notifyDataSetChanged()
                }
            }
        }
    }

    companion object {

        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            ExploreFragment().apply {

            }
    }
}