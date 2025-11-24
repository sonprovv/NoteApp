package com.client.app.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.client.app.models.NoteItem

// Sử dụng annotation @Database để khai báo database Room
// - entities: Danh sách các entity (bảng) trong database
// - version: Phiên bản của database, dùng để xử lý migration khi có thay đổi schema
@Database(
    entities = [NoteItem::class],
    version = 2
)
abstract class NoteDatabase : RoomDatabase() {
    abstract fun getNoteDao(): NoteDao
    companion object {
        // @Volatile đảm bảo rằng thay đổi của biến sẽ được thấy ngay ở các thread khác
        @Volatile
        private var instance : NoteDatabase ?= null
        // Object khóa để đảm bảo chỉ tạo 1 instance duy nhất
        private var LOCK = Any()
        // Hàm invoke giúp gọi trực tiếp bằng NoteDatabase(context), trả về instance nếu đã có
        operator fun invoke(context : Context) = instance ?:
        synchronized(LOCK) {
            instance ?: createDatabase(context).also {
                instance = it
            }
        }
        // Hàm tạo database
        private fun createDatabase(context: Context) = Room.databaseBuilder(
            context.applicationContext, NoteDatabase::class.java,
            "note_db"
        )
            .fallbackToDestructiveMigration()
            .build()
    }
}