package com.example.btvn_tuan2_bai1

import android.annotation.SuppressLint
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Tìm kiếm các thành phần của giao diện app
        val edtNumber = findViewById<EditText>(R.id.edtNumber)
        val btnCreate = findViewById<Button>(R.id.btnCreate)
        val txtError = findViewById<TextView>(R.id.txtError)
        val containerLayout = findViewById<LinearLayout>(R.id.containerLayout)


        // 2. Xử lý event cho nút "Tạo"
        btnCreate.setOnClickListener {
            val inputString = edtNumber.text.toString()//Lấy dữ liệu từ ô nhập
            val number = inputString.toIntOrNull()//Hàm chuyển chuỗi về số nguyên
            containerLayout.removeAllViews()//Xóa nút cũ ,hiện nút mới

            if (number == null || number < 0) {
                // === TRƯỜNG HỢP 1: Nhập sai định dạng hoặc số âm ===
                txtError.text = "Dữ liệu bạn nhập không hợp lệ"
                txtError.visibility = View.VISIBLE

            } else if (number > 100) {
                // === TRƯỜNG HỢP 2: Số quá lớn ===
                txtError.text = "Số quá lớn! Vui lòng nhập dưới 100"
                txtError.visibility = View.VISIBLE

            } else {
                // === TRƯỜNG HỢP 3: Hợp lệ ===
                txtError.visibility = View.GONE
                // Vòng lặp tạo nút
                for (i in 1..number) {
                    val newButton = Button(this)
                    newButton.text = i.toString()
                    newButton.setTextColor(Color.WHITE)

                    // Set màu đỏ cho các số chẵn
                    if (i % 2 == 0) {
                    try {
                        newButton.setBackgroundColor(Color.parseColor("#F44336"))
                    } catch (e: Exception) {
                        newButton.setBackgroundColor(Color.RED)
                    }

                    // Thêm margin(khoảng cách bên ngoài)
                    val params = LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                    )
                    params.setMargins(0, 0, 0, 20)
                    newButton.layoutParams = params

                    // Thêm nút vào layout
                    containerLayout.addView(newButton)
                }
            }
        }
    }
}}