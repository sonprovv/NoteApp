package com.client.app.views

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.client.app.databinding.ActivityAddNoteBinding
import com.client.app.db.NoteDatabase
import com.client.app.models.NoteItem
import com.client.app.db.repo.NoteRepository
import com.client.app.modelviews.HomeViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class AddNoteActivity : AppCompatActivity() {
    private lateinit var viewBinding : ActivityAddNoteBinding
    private lateinit var noteViewModel: HomeViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Khởi tạo viewBinding
        viewBinding = ActivityAddNoteBinding.inflate(layoutInflater)
        setContentView(viewBinding.root)

        val database = NoteDatabase(this)
        val repository = NoteRepository(database)
        val factory = HomeViewModelFactory(repository)

        noteViewModel = ViewModelProvider(this, factory)[HomeViewModel::class.java]


        noteViewModel = ViewModelProvider(this)[HomeViewModel::class.java]
        viewBinding.cardViewBack.setOnClickListener {
            finish()
        }

        viewBinding.cardViewSave.setOnClickListener {
            val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())

            val title = viewBinding.edtTitle.text.toString()
            val content = viewBinding.edtContent.text.toString()
            val newNote = NoteItem(title = title, content = content, date = dateFormat.format(Date()))

            // Lưu vào SQLite
            noteViewModel.addItem(newNote)
            finish()
        }

    }
}