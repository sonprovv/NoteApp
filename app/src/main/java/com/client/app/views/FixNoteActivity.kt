package com.client.app.views

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.client.app.databinding.ActivityFixNoteBinding
import com.client.app.db.NoteDatabase
import com.client.app.db.repo.NoteRepository
import com.client.app.models.NoteItem
import com.client.app.modelviews.HomeViewModel

class FixNoteActivity : AppCompatActivity() {
    private lateinit var viewBinding: ActivityFixNoteBinding
    private lateinit var viewModel: HomeViewModel
    private var mnoteId: Int = -1
    private var mdate: String = ""
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        viewBinding = ActivityFixNoteBinding.inflate(layoutInflater)
        setContentView(viewBinding.root)

        val database = NoteDatabase(this)
        val repository = NoteRepository(database)
        val noteFactory = HomeViewModelFactory(repository)

        intent.extras?.let {
            mnoteId = it.getInt("NOTE_ID", -1)
            val title = it.getString("NOTE_TITLE", "")
            val content = it.getString("NOTE_CONTENT", "")
            mdate = it.getString("NOTE_DATE", "")
            // Hiển thị dữ liệu lên EditText
            viewBinding.edtTitle.setText(title)
            viewBinding.edtContent.setText(content)
        }
        // Lắng nghe dữ liệu từ Room Database
        viewModel = ViewModelProvider(this, factory = noteFactory)[HomeViewModel::class.java]

        viewBinding.cardViewBack.setOnClickListener {
            finish()
        }
        viewBinding.cardViewSave.setOnClickListener {
            val title = viewBinding.edtTitle.text.toString()
            val content = viewBinding.edtContent.text.toString()

            if (mnoteId != -1) { // Kiểm tra xem có ID hợp lệ không
                val updatedNote = NoteItem(
                    id = mnoteId,
                    title = title,
                    content = content,
                    date = mdate
                )
                viewModel.updateNote(updatedNote)
                finish()
            }
        }
    }
}