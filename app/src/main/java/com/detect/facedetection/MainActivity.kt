package com.detect.facedetection

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.detect.facedetection.facerecognition.R
import okhttp3.*
import java.io.IOException

class MainActivity : AppCompatActivity() {

    private val client = OkHttpClient()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val btn = findViewById<Button>(R.id.btnLoad)
        val txt = findViewById<TextView>(R.id.txtResult)

        btn.setOnClickListener {
            fetchAttendance(txt)
        }
    }

    private fun fetchAttendance(txt: TextView) {

        val url = "http://192.168.1.8:5000/attendance"

        val request = Request.Builder().url(url).build()

        client.newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
                runOnUiThread {
                    txt.text = "Error: ${e.message}"
                }
            }

            override fun onResponse(call: Call, response: Response) {
                val result = response.body?.string()
                runOnUiThread {
                    txt.text = result
                }
            }
        })
    }
}