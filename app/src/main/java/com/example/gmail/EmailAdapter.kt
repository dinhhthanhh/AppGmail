package com.example.gmail

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import kotlin.random.Random

class EmailAdapter(
    private val emails: List<Email>
) : RecyclerView.Adapter<EmailAdapter.EmailViewHolder>() {

    private val colors = listOf(
        "#E57373", "#F06292", "#BA68C8", "#9575CD",
        "#7986CB", "#64B5F6", "#4FC3F7", "#4DD0E1",
        "#4DB6AC", "#81C784", "#AED581", "#FF8A65"
    )

    inner class EmailViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvAvatar: TextView = itemView.findViewById(R.id.tvAvatar)
        val tvSender: TextView = itemView.findViewById(R.id.tvSender)
        val tvTime: TextView = itemView.findViewById(R.id.tvTime)
        val tvSubject: TextView = itemView.findViewById(R.id.tvSubject)
        val tvPreview: TextView = itemView.findViewById(R.id.tvPreview)
        val ivStar: ImageView = itemView.findViewById(R.id.ivStar)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EmailViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_email, parent, false)
        return EmailViewHolder(view)
    }

    override fun onBindViewHolder(holder: EmailViewHolder, position: Int) {
        val email = emails[position]

        // Set avatar với màu ngẫu nhiên
        holder.tvAvatar.text = email.getInitial()
        val randomColor = colors[position % colors.size]
        holder.tvAvatar.background.setTint(Color.parseColor(randomColor))

        holder.tvSender.text = email.sender
        holder.tvTime.text = email.time
        holder.tvSubject.text = email.subject
        holder.tvPreview.text = email.preview

        // Set star icon
        if (email.isStarred) {
            holder.ivStar.setImageResource(android.R.drawable.star_big_on)
        } else {
            holder.ivStar.setImageResource(android.R.drawable.star_big_off)
        }

        holder.ivStar.setOnClickListener {
            if (email.isStarred) {
                holder.ivStar.setImageResource(android.R.drawable.star_big_off)
            } else {
                holder.ivStar.setImageResource(android.R.drawable.star_big_on)
            }
        }
    }

    override fun getItemCount(): Int = emails.size
}