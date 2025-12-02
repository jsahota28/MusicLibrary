package com.example.musiclibrary.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.musiclibrary.data.AppDatabase
import com.example.musiclibrary.data.Music
import kotlinx.coroutines.launch

class MusicViewModel(app: Application) : AndroidViewModel(app) {
    private val dao = AppDatabase.get(app).musicDao()
    val allMusic: LiveData<List<Music>> = dao.getAll()

    fun insert(item: Music) = viewModelScope.launch { dao.insert(item) }
    fun update(item: Music) = viewModelScope.launch { dao.update(item) }
    fun delete(item: Music) = viewModelScope.launch { dao.delete(item) }
}
