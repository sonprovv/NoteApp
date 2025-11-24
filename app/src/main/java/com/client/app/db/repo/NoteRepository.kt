package com.client.app.db.repo

import androidx.lifecycle.LiveData
import com.client.app.db.NoteDatabase
import com.client.app.models.NoteItem
// Chứa các hàm xử lý logic truy vấn dữ liệu qua NoteDao
class NoteRepository(private var db: NoteDatabase) {
    suspend fun insertNote(noteItem: NoteItem) = db.getNoteDao().insertNote(noteItem)

    fun getAllNotes() = db.getNoteDao().getAllNotes()

    suspend fun deleteNote(noteItem: NoteItem) = db.getNoteDao().deleteNote(noteItem)

    fun searchNotes(query: String): LiveData<List<NoteItem>> {
        return db.getNoteDao().searchNotes("%$query%")
    }

    suspend fun updateNote(noteItem: NoteItem) = db.getNoteDao().updateNote(noteItem)

}