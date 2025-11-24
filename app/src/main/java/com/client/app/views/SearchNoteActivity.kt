package com.client.app.views

import android.annotation.SuppressLint
import android.content.Context
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.MotionEvent
import android.view.View
import android.view.inputmethod.InputMethodManager
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.client.app.adapters.NoteAdapter
import com.client.app.databinding.ActivitySearchNoteBinding
import com.client.app.db.NoteDatabase
import com.client.app.db.repo.NoteRepository
import com.client.app.modelviews.HomeViewModel

class SearchNoteActivity : AppCompatActivity() {
    lateinit var viewBinding : ActivitySearchNoteBinding
    lateinit var viewModel : HomeViewModel
    lateinit var adapter : NoteAdapter
    @SuppressLint("ClickableViewAccessibility")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        viewBinding = ActivitySearchNoteBinding.inflate(layoutInflater)
        setContentView(viewBinding.root)

        val database = NoteDatabase(this)
        val repository = NoteRepository(database)
        val noteFactory = HomeViewModelFactory(repository)

        viewModel = ViewModelProvider(this, factory = noteFactory)[HomeViewModel::class.java]
        adapter = NoteAdapter(listOf(), viewModel)
        viewBinding.recyclerViewItemNote.layoutManager = LinearLayoutManager(this)
        viewBinding.recyclerViewItemNote.adapter = adapter

        viewBinding.edtSearch.requestFocus()
        val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        imm.showSoftInput(viewBinding.edtSearch, InputMethodManager.SHOW_IMPLICIT)

        // Xử lý sự kiện nhấn vào biểu tượng xóa (drawableEnd)
        viewBinding.edtSearch.setOnTouchListener { _, event ->
            if (event.action == MotionEvent.ACTION_UP) {
                val drawableEnd = 2
                if (event.rawX >= (viewBinding.edtSearch.right - viewBinding.edtSearch.compoundDrawables[drawableEnd].bounds.width())) {
                    // Khi nhấn vào icon xóa, xóa nội dung và làm mới danh sách
                    viewBinding.edtSearch.text.clear()
                    viewModel.searchNote("").observe(this@SearchNoteActivity) {
                        adapter.updateData(it)
                    }
                    return@setOnTouchListener true
                }
            }
            false
        }

        // lang nghe su kien nhap o thanh tim kiem
        viewBinding.edtSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {

            }

            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {

            }

            override fun afterTextChanged(p0: Editable?) {
                viewModel.searchNote(p0.toString()).observe(this@SearchNoteActivity) {
                    viewBinding.llEmptyView.visibility = if (it.isEmpty()) View.VISIBLE else View.GONE
                    adapter.updateData(it)
                }
            }

        })
        viewBinding.ivBack.setOnClickListener {
            finish()
        }

    }
}