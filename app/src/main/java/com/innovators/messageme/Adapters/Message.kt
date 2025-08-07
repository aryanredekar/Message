package com.innovators.messageme.Adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.innovators.messageme.Models.MsgData
import com.innovators.messageme.R

class Message(val itemMsg: List<MsgData>): RecyclerView.Adapter<Message.ViewHolder>() {
    inner class ViewHolder(view : View): RecyclerView.ViewHolder(view){
        val txt_sender = view.findViewById<TextView>(R.id.tv_send)
        val title = view.findViewById<TextView>(R.id.tv_tittle_sender)
        val txt_receiver = view.findViewById<TextView>(R.id.tv_receive)
    }
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): Message.ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.sender,parent,false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: Message.ViewHolder, position: Int) {
        val place = itemMsg[position]
        holder.title.text = place.title
        holder.txt_sender.text = place.sender
        holder.txt_receiver.text = ""
    }

    override fun getItemCount(): Int = itemMsg.size

}