/**
 * ------------------------------------------------------------
 * Project: Music Library App
 * File: MainActivity.kt
 * Description:
 *     Main screen that displays a list of songs from the Room
 *     database using RecyclerView. Users can add, edit, or
 *     delete songs through this screen.
 * ------------------------------------------------------------
 */

package com.example.musiclibrary.ui

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.core.view.isVisible
import com.example.musiclibrary.R
import com.example.musiclibrary.data.Music
import com.example.musiclibrary.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity(), MusicAdapter.Listener {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: MusicViewModel by viewModels()
    private val adapter = MusicAdapter(this)

    /**
     * Sets up the main screen, RecyclerView, and observers.
     * Shows a loading spinner while the music list is loading.
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        // Show spinner at the beginning and hide the list
        binding.progressMain.isVisible = true
        binding.recycler.isVisible = false

        // Set up RecyclerView
        binding.recycler.layoutManager = LinearLayoutManager(this)
        binding.recycler.adapter = adapter

        // Observe data from ViewModel and update UI
        viewModel.allMusic.observe(this) { list ->
            adapter.submitList(list)
            binding.progressMain.isVisible = false
            binding.recycler.isVisible = true
        }

        // Handle Add button click to open the Add/Edit screen
        binding.fabAdd.setOnClickListener {
            startActivity(Intent(this, AddEditActivity::class.java))
        }
    }

    /**
     * Inflates the options menu (e.g., Help button).
     */
    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    /**
     * Handles menu item clicks (opens Help screen).
     */
    override fun onOptionsItemSelected(item: MenuItem): Boolean = when (item.itemId) {
        R.id.action_help -> {
            startActivity(Intent(this, HelpActivity::class.java))
            true
        }
        else -> super.onOptionsItemSelected(item)
    }

    /**
     * Opens the Add/Edit screen with the selected song’s data.
     */
    override fun onEdit(item: Music) {
        val i = Intent(this, AddEditActivity::class.java).apply {
            putExtra(AddEditActivity.EXTRA_ID, item.id)
            putExtra(AddEditActivity.EXTRA_TITLE, item.title)
            putExtra(AddEditActivity.EXTRA_ARTIST, item.artist)
            putExtra(AddEditActivity.EXTRA_ALBUM, item.album)
            putExtra(AddEditActivity.EXTRA_YEAR, item.year)
            putExtra(AddEditActivity.EXTRA_RATING, item.rating)
        }
        startActivity(i)
    }

    /**
     * Deletes the selected song from the database.
     */
    override fun onDelete(item: Music) {
        viewModel.delete(item)
    }
}
