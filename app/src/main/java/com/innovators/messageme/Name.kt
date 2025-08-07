package com.innovators.messageme

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Name : AppCompatActivity() {
    private lateinit var sp : SharedPreferences
    private var IS_ENTERED = "isChat"
    private var PREF_NAME = "MessageMe"
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_name)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        sp = getSharedPreferences(PREF_NAME,MODE_PRIVATE)

        val et = findViewById<EditText>(R.id.et_name_athu)
        val btn = findViewById<Button>(R.id.btn_continue_athu)

        btn.setOnClickListener (){
            val user  = et.text.toString().trim()

            val editor = sp.edit()
            editor.putString("Username",user)
            editor.putBoolean(IS_ENTERED,true)
            editor.apply()

            val intent  = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }
}