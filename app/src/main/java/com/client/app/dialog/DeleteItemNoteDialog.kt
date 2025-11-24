package com.client.app.dialog

import android.content.Context
import android.os.Bundle
import android.util.DisplayMetrics
import android.view.Window
import android.view.WindowManager
import androidx.appcompat.app.AppCompatDialog
import com.client.app.databinding.DialogDeleteNoteBinding

@Suppress("DEPRECATION")
class DeleteItemNoteDialog(
    context: Context,
    private val onDeleteConfirmed: () -> Unit  // Thêm callback khi nhấn "Xóa"
) : AppCompatDialog(context) {

    private lateinit var viewBinding: DialogDeleteNoteBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportRequestWindowFeature(Window.FEATURE_NO_TITLE)
        viewBinding = DialogDeleteNoteBinding.inflate(layoutInflater)
        setContentView(viewBinding.root)

        // Lấy kích thước màn hình và thiết lập chiều rộng dialog
        val displayMetrics = DisplayMetrics()
        window?.windowManager?.defaultDisplay?.getMetrics(displayMetrics)

        // Tính toán chiều rộng: toàn màn hình trừ 32dp (16dp mỗi bên)
        val width = displayMetrics.widthPixels - (32 * context.resources.displayMetrics.density).toInt()

        // Thiết lập layout params cho dialog
        window?.setLayout(
            width,
            WindowManager.LayoutParams.WRAP_CONTENT
        )

        with(viewBinding) {
            // Khi nhấn nút "Xóa", gọi callback rồi đóng dialog
            tvDelete.setOnClickListener {
                onDeleteConfirmed.invoke()
                dismiss()
            }

            // Khi nhấn nút "Hủy", chỉ đóng dialog
            tvCancel.setOnClickListener {
                dismiss()
            }
        }
    }

}
