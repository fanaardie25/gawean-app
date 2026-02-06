package com.example.gawe8.helper

import android.graphics.BitmapFactory
import android.util.Log
import android.widget.ImageView
import android.widget.TextView
import java.net.HttpURLConnection
import java.net.URL
import kotlin.concurrent.thread

object ApiHelper {
    private val BASE_URL = "http://10.0.2.2:5000/api/"

    public fun get(
        endpoint: String,
        callback: (Boolean,String) -> Unit
    ){
        thread {
            try {
                val url = URL(BASE_URL+endpoint)
                val conn = url.openConnection() as HttpURLConnection

                conn.requestMethod = "GET"
                conn.readTimeout = 15000
                conn.connectTimeout = 15000

                val code = conn.responseCode
                val stream = if (code in 200..299){
                    conn.inputStream
                }else {
                    conn.errorStream
                }
                val response = stream.bufferedReader().readText()
                val isSuccess = code == 200
                callback(isSuccess,response)
            }catch (e: Exception){
                callback(false,e.message.toString())
            }
        }
    }

    public fun post(
        endpoint: String,
        body: String,
        callback: (Boolean,String) -> Unit
    ){
        thread {
            try {
                val url = URL(BASE_URL+endpoint)
                val conn = url.openConnection() as HttpURLConnection

                conn.requestMethod = "POST"
                conn.readTimeout = 15000
                conn.setRequestProperty("Content-Type","application/json")
                conn.doOutput = true
                conn.connectTimeout = 15000

               conn.outputStream.use {
                   it.write(body.toByteArray())
               }

                val code = conn.responseCode
                val stream = if (code in 200..299){
                    conn.inputStream
                }else {
                    conn.errorStream
                }
                val response = stream.bufferedReader().readText()
                val isSuccess = code == 200
                callback(isSuccess,response)
            }catch (e: Exception){
                callback(false,e.message.toString())
            }
        }
    }

    public fun postNoBody(
        endpoint: String,
        callback: (Boolean,String) -> Unit
    ){
        thread {
            try {
                val url = URL(BASE_URL+endpoint)
                val conn = url.openConnection() as HttpURLConnection

                conn.requestMethod = "POST"
                conn.readTimeout = 15000
                conn.setRequestProperty("Content-Type","application/json")
                conn.connectTimeout = 15000

                val code = conn.responseCode
                val stream = if (code in 200..299){
                    conn.inputStream
                }else {
                    conn.errorStream
                }
                val response = stream.bufferedReader().readText()
                val isSuccess = code == 200
                callback(isSuccess,response)
            }catch (e: Exception){
                callback(false,e.message.toString())
            }
        }
    }

    public fun loadImage(endpoint: String,imageView: ImageView){
        thread {
            try {
                val url = URL(endpoint).openStream()
                val bitmap = BitmapFactory.decodeStream(url)
                imageView.post{
                    imageView.setImageBitmap(bitmap)
                }
            }catch (e: Exception){
                Log.d("log",e.message.toString())
            }
        }
    }
}