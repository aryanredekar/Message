package com.innovators.messageme

import android.annotation.SuppressLint
import android.content.SharedPreferences
import android.os.Bundle
import android.view.LayoutInflater
import android.view.Window
import android.view.WindowManager
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.FirebaseApp
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.innovators.messageme.Adapters.Message
import com.innovators.messageme.Models.MsgData

class ChatBox : AppCompatActivity() {

    private lateinit var list: MutableList<MsgData>

    private lateinit var database: DatabaseReference

    private lateinit var sp: SharedPreferences
    //private val IS_ENTERED = "isChat" //Not use
    private var PREF_NAME = "MessageMe"

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        FirebaseApp.initializeApp(this)
        setContentView(R.layout.activity_chat_box)
        sp = getSharedPreferences(PREF_NAME, MODE_PRIVATE)
        val title = sp.getString("Username", "") ?: ""
        val et: EditText = findViewById(R.id.et_message)
        val send: ImageView = findViewById(R.id.ic_sent_message)
        val rv: RecyclerView = findViewById(R.id.recyclerView)

        list = mutableListOf()
        val adapter = Message(list)
        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = adapter

        database = FirebaseDatabase.getInstance().getReference("MessageMe")

        send.setOnClickListener {
            val msg = et.text.toString().trim()
            if (msg.isNotEmpty()) {
                val store = MsgData(title, msg, "")
                database.child(title).setValue(store)
                    .addOnSuccessListener {
                        Toast.makeText(this, "Sent", Toast.LENGTH_SHORT).show()
                    }
                    .addOnFailureListener {
                        Toast.makeText(this, "Failed", Toast.LENGTH_SHORT).show()
                    }
                et.text.clear()
            }
        }

        /*database.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                list.clear()
                for (msgSnap in snapshot.children) {
                    val msg = msgSnap.getValue(MsgData::class.java)
                    msg?.let { list.add(it) }
                }
                adapter.notifyDataSetChanged()
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(this@ChatBox, "Error: ${error.message}", Toast.LENGTH_SHORT).show()
            }
        })*/
    }
}