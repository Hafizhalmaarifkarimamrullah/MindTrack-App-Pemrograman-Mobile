package com.example.mindtrackapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val teksDaftar = findViewById<android.widget.TextView>(R.id.tvPindahRegister)


        teksDaftar.setOnClickListener {
            val pindahHalaman = android.content.Intent(this, RegisterActivity::class.java)
            startActivity(pindahHalaman)
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}