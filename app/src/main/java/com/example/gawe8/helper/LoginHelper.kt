package com.example.gawe8.helper

object LoginHelper {
    public fun cekLogin(callback: (Boolean,String) -> Unit){
        ApiHelper.get("me"){success,response ->
            callback(success,response)
        }
    }
}