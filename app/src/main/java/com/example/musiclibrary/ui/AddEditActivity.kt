
package com.example.musiclibrary.ui

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.musiclibrary.data.Music
import com.example.musiclibrary.databinding.ActivityAddEditBinding

class AddEditActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddEditBinding
    private val viewModel: MusicViewModel by viewModels()

    /**
     * Sets up the add/edit screen, checks if we are editing an
     * existing song, and handles the Save button click.
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityAddEditBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Start with the save spinner hidden
        binding.progressSave.visibility = View.GONE

        // Check if we are editing an existing song or creating a new one
        val editingId = intent.getIntExtra(EXTRA_ID, 0)
        val isEditing = editingId != 0

        // If editing, pre-fill the form fields with the song data
        if (isEditing) {
            binding.edtTitle.setText(intent.getStringExtra(EXTRA_TITLE) ?: "")
            binding.edtArtist.setText(intent.getStringExtra(EXTRA_ARTIST) ?: "")
            binding.edtAlbum.setText(intent.getStringExtra(EXTRA_ALBUM) ?: "")
            binding.edtYear.setText(
                (intent.getIntExtra(EXTRA_YEAR, 0)).takeIf { it != 0 }?.toString() ?: ""
            )
            binding.ratingBar.rating =
                (intent.getFloatExtra(EXTRA_RATING, -1f)).takeIf { it >= 0f } ?: 0f
            binding.btnSave.text = "Update"
        }

        // Handle Save button click
        binding.btnSave.setOnClickListener {
            // Show loading spinner and disable button to prevent double taps
            binding.progressSave.visibility = View.VISIBLE
            binding.btnSave.isEnabled = false

            // Read values from input fields
            val title = binding.edtTitle.text.toString().trim()
            val artist = binding.edtArtist.text.toString().trim()
            val album = binding.edtAlbum.text.toString().trim()
            val year = binding.edtYear.text.toString().trim().toIntOrNull()
            val rating = binding.ratingBar.rating

            // Basic validation: title and artist are required
            if (title.isEmpty() || artist.isEmpty()) {
                if (title.isEmpty()) binding.edtTitle.error = "Required"
                if (artist.isEmpty()) binding.edtArtist.error = "Required"

                // Hide spinner and re-enable button if validation fails
                binding.progressSave.visibility = View.GONE
                binding.btnSave.isEnabled = true
                return@setOnClickListener
            }

            // Create a Music object with the form data
            val item = Music(
                id = if (isEditing) editingId else 0,
                title = title,
                artist = artist,
                album = album,
                year = year,
                rating = rating
            )

            // Insert or update the song in the database
            if (isEditing) {
                viewModel.update(item)
            } else {
                viewModel.insert(item)
            }

            // For this simple app, we finish right away after saving.
            // The spinner will show briefly before the screen closes.
            finish()
        }
    }


    companion object {
        const val EXTRA_ID = "id"
        const val EXTRA_TITLE = "title"
        const val EXTRA_ARTIST = "artist"
        const val EXTRA_ALBUM = "album"
        const val EXTRA_YEAR = "year"
        const val EXTRA_RATING = "rating"
    }
}
