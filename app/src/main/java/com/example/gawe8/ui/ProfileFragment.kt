package com.example.gawe8.ui

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import com.example.gawe8.R
import com.example.gawe8.helper.ApiHelper
import org.json.JSONObject

class ProfileFragment : Fragment() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_profile, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val Name: TextView = view.findViewById(R.id.txt_name)
        val Email: TextView = view.findViewById(R.id.txt_email)
        val Phone: TextView = view.findViewById(R.id.txt_phone)
        val image: ImageView = view.findViewById(R.id.image_profile)
        var profilePicture: String = "user.png"
        val url = "http://10.0.2.2:5000/images/$profilePicture"

        ApiHelper.get("me"){success,response ->
            requireActivity().runOnUiThread {
                val responseJson = JSONObject(response)
                val  data = responseJson.getJSONObject("data")

                if (success){
                    Name.text = data.getString("fullname")
                    Email.text = data.getString("email")
                    Phone.text = data.getString("phoneNumber")
                    profilePicture = data.getString("profilePicture")
                }
            }
        }

        ApiHelper.loadImage(url,image)
    }

    companion object {

        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            ProfileFragment().apply {

            }
    }
}