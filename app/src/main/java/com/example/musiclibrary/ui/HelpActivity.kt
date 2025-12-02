package com.example.musiclibrary.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.musiclibrary.databinding.ActivityHelpBinding

class HelpActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHelpBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHelpBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.txtHelp.text = "• Tap + to add a song\n• Tap ✎ to edit, 🗑 to delete\n• Title and Artist are required"
    }
}
