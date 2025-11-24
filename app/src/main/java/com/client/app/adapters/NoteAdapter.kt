package com.client.app.adapters

import android.annotation.SuppressLint
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.client.app.R
import com.client.app.databinding.ItemNoteBinding
import com.client.app.models.NoteItem
import com.client.app.dialog.DeleteItemNoteDialog
import com.client.app.modelviews.HomeViewModel
import com.client.app.views.FixNoteActivity

class NoteAdapter(
    private var items: List<NoteItem>,
    private var viewModel: HomeViewModel
) : RecyclerView.Adapter<NoteAdapter.NoteViewHolder>() {

    inner class NoteViewHolder(val viewBinding: ItemNoteBinding) :
        RecyclerView.ViewHolder(viewBinding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_note, parent, false)
        return NoteViewHolder(ItemNoteBinding.bind(view))
    }

    override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {
        val item = items[position]
        with(holder.viewBinding) {
            tvTitle.text = item.title
            tvContent.text = item.content
            tvDateNote.text = item.date
        }

        // Bắt sự kiện click để mở trang sửa
        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, FixNoteActivity::class.java).apply {
                putExtra("NOTE_ID", item.id)  // Gửi ID ghi chú sang trang sửa
                putExtra("NOTE_TITLE", item.title)
                putExtra("NOTE_CONTENT", item.content)
                putExtra("NOTE_DATE", item.date)
            }
            holder.itemView.context.startActivity(intent)
        }

        // Bắt sự kiện giữ để hiển thị hộp thoại xóa
        holder.itemView.setOnLongClickListener {
            holder.itemView.setBackgroundResource(R.drawable.bg_item_enable)
            val dialog = DeleteItemNoteDialog(holder.itemView.context) {
                viewModel.deleteItem(item)
            }
            dialog.setOnDismissListener {
                holder.itemView.setBackgroundResource(R.drawable.item_note)  // Đặt lại màu nền
            }
            dialog.show()
            true
        }
    }

    override fun getItemCount(): Int {
        return items.size
    }

    @SuppressLint("NotifyDataSetChanged")
    fun updateData(newItems: List<NoteItem>) {
        items = newItems
        notifyDataSetChanged()
    }
}
