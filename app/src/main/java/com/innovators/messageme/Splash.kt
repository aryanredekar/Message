package com.innovators.messageme

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Splash : AppCompatActivity() {
    private lateinit var sp : SharedPreferences
    private var IS_ENTERED = "isChat"
    private var PREF_NAME = "MessageMe"
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_splash)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        sp = getSharedPreferences(PREF_NAME,MODE_PRIVATE)

        val txt : TextView = findViewById(R.id.tv_wellcome)

        txt.alpha = 0f
        txt.translationY = 900f
        txt.animate()
            .alpha(1f)
            .translationY(0f)
            .setDuration(1500)
            .setStartDelay(150)
            .start()

        Handler(Looper.getMainLooper()).postDelayed({
            if(sp.getBoolean(IS_ENTERED,false)){
                val intent = Intent(this, ChatBox::class.java)
                startActivity(intent)
            }
            else{
                val intent = Intent(this, Name::class.java)
                startActivity(intent)
            }
        },3000)
    }

}