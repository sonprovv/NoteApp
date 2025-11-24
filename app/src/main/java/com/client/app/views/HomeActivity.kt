package com.client.app.views

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.client.app.adapters.NoteAdapter
import com.client.app.databinding.ActivityMainBinding
import com.client.app.db.NoteDatabase
import com.client.app.db.repo.NoteRepository
import com.client.app.modelviews.HomeViewModel

class HomeActivity : AppCompatActivity() {
    private lateinit var viewBinding : ActivityMainBinding
    private lateinit var viewModel : HomeViewModel
    private lateinit var adapter : NoteAdapter
    @SuppressLint("UnsafeIntentLaunch")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        viewBinding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(viewBinding.root)

        val database = NoteDatabase(this)
        val repository = NoteRepository(database)
        val noteFactory = HomeViewModelFactory(repository)
        // Lắng nghe dữ liệu từ Room Database
        viewModel = ViewModelProvider(this, factory = noteFactory)[HomeViewModel::class.java]

        // Khởi tạo Adapter
        adapter = NoteAdapter(listOf(), viewModel)
        viewBinding.recyclerViewItemNote.layoutManager = LinearLayoutManager(this)
        viewBinding.recyclerViewItemNote.adapter = adapter

        viewModel.getAllNotes().observe(this) {
            adapter.updateData(it)
            if(it.isEmpty()){
                viewBinding.llEmptyView.visibility = View.VISIBLE
            }else{
                viewBinding.llEmptyView.visibility = View.GONE
            }
        }
        viewBinding.tvAdd.setOnClickListener {
            intent = Intent(this, AddNoteActivity::class.java)
            startActivity(intent)
        }

        viewBinding.cardViewSearch.setOnClickListener {
            intent = Intent(this, SearchNoteActivity::class.java)
            startActivity(intent)
        }
    }
}