package com.example.gmail

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: EmailAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)

        val emails = getSampleEmails()
        adapter = EmailAdapter(emails)

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        val divider = DividerItemDecoration(this, DividerItemDecoration.VERTICAL)
        recyclerView.addItemDecoration(divider)
    }

    private fun getSampleEmails(): List<Email> {
        return listOf(
            Email(
                sender = "Edurila.com",
                subject = "$19 Only (First 10 spots) - Bestselling...",
                preview = "Are you looking to Learn Web Designin...",
                time = "12:34 PM",
                isStarred = false
            ),
            Email(
                sender = "Chris Abad",
                subject = "Help make Campaign Monitor better",
                preview = "Let us know your thoughts! No Images...",
                time = "11:22 AM",
                isStarred = false
            ),
            Email(
                sender = "Tuto.com",
                subject = "8h de formation gratuite et les nouvea...",
                preview = "Photoshop, SEO, Blender, CSS, WordPre...",
                time = "11:04 AM",
                isStarred = false
            ),
            Email(
                sender = "support",
                subject = "Société Ovh : suivi de vos services - hp...",
                preview = "SAS OVH - http://www.ovh.com 2 rue K...",
                time = "10:26 AM",
                isStarred = false
            ),
            Email(
                sender = "Matt from Ionic",
                subject = "The New Ionic Creator Is Here!",
                preview = "Announcing the all-new Creator, build...",
                time = "9:15 AM",
                isStarred = false
            ),
            Email(
                sender = "Google Play",
                subject = "New apps and updates on Google Play",
                preview = "Check out these new and updated apps...",
                time = "Yesterday",
                isStarred = true
            ),
            Email(
                sender = "LinkedIn",
                subject = "You have 5 new connections",
                preview = "Expand your professional network...",
                time = "Yesterday",
                isStarred = false
            ),
            Email(
                sender = "Facebook",
                subject = "You have new notifications",
                preview = "See what you missed while you were...",
                time = "2 days ago",
                isStarred = false
            )
        )
    }
}