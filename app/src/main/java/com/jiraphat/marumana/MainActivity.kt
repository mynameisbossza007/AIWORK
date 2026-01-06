package com.jiraphat.marumana

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    private lateinit var displayText: TextView
    private lateinit var clickButton: Button

    // ตัวแปรนับจำนวนครั้งที่กดปุ่ม
    private var clickCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // เชื่อมต่อกับ View ใน Layout
        displayText = findViewById(R.id.textView)
        clickButton = findViewById(R.id.button)

        // ตั้งค่า Listener สำหรับปุ่ม
        clickButton.setOnClickListener {
            // เพิ่มจำนวนครั้งที่กด
            clickCount++

            // เปลี่ยนข้อความใน TextView
            displayText.text = "คุณกดปุ่มแล้ว $clickCount ครั้ง!"

            // แสดง Toast message
            Toast.makeText(this, "ยินดีต้อนรับสู่แอพพลิเคชั่น Android!", Toast.LENGTH_SHORT).show()

            // เปลี่ยนสีพื้นหลังของ TextView สลับกัน
            if (clickCount % 2 == 0) {
                displayText.setBackgroundColor(getColor(android.R.color.holo_blue_light))
            } else {
                displayText.setBackgroundColor(getColor(android.R.color.holo_green_light))
            }
        }
    }
}