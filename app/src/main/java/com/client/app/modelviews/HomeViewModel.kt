package com.client.app.modelviews

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.client.app.models.NoteItem
import com.client.app.db.repo.NoteRepository
import kotlinx.coroutines.launch
// dùng để quản lý và cung cấp dữ liệu cho UI
class HomeViewModel(private val repository: NoteRepository) : ViewModel() {
    fun addItem(item: NoteItem) = viewModelScope.launch {
        repository.insertNote(item)
    }

    fun getAllNotes(): LiveData<List<NoteItem>> = repository.getAllNotes()


    fun deleteItem(item: NoteItem) = viewModelScope.launch {
        repository.deleteNote(item)
    }

    fun searchNote(query: String): LiveData<List<NoteItem>> {
        return repository.searchNotes(query)
    }

    fun updateNote(item: NoteItem) = viewModelScope.launch {
        repository.updateNote(item)
    }

}