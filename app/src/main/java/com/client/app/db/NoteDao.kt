package com.client.app.db

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.client.app.models.NoteItem

@Dao
interface NoteDao {
    // them 1 ghi chu
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNote(noteItem: NoteItem)
    // lay tat ca ghi chu
    @Query("SELECT * FROM notes")
    fun getAllNotes(): LiveData<List<NoteItem>>
    // xoa 1 ghi chu
    @Delete
    suspend fun deleteNote(noteItem: NoteItem)
    // tim kiem ghi chu
    @Query("SELECT * FROM notes WHERE title LIKE :query")
    fun searchNotes(query: String): LiveData<List<NoteItem>>
    // sua ghi chu
    @Update
    suspend fun updateNote(noteItem: NoteItem)

}