package com.client.app.views

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.client.app.db.repo.NoteRepository
import com.client.app.modelviews.HomeViewModel

@Suppress("UNCHECKED_CAST")
class HomeViewModelFactory(private var repository: NoteRepository) : ViewModelProvider.NewInstanceFactory() {
    // Ghi đè hàm create để trả về instance của HomeViewModel với repository được truyền vào
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return HomeViewModel(repository) as T
    }

}
