package com.yuer.easyphone

import android.os.Bundle
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        // 设置工具栏
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        
        // 设置图片点击事件
        setupImageClickListeners()
    }
    
    private fun setupImageClickListeners() {
        val image1 = findViewById<ImageView>(R.id.image1)
        val image2 = findViewById<ImageView>(R.id.image2)
        val image3 = findViewById<ImageView>(R.id.image3)
        val image4 = findViewById<ImageView>(R.id.image4)
        
        image1.setOnClickListener {
            Toast.makeText(this, "点击了图片1", Toast.LENGTH_SHORT).show()
        }
        
        image2.setOnClickListener {
            Toast.makeText(this, "点击了图片2", Toast.LENGTH_SHORT).show()
        }
        
        image3.setOnClickListener {
            Toast.makeText(this, "点击了图片3", Toast.LENGTH_SHORT).show()
        }
        
        image4.setOnClickListener {
            Toast.makeText(this, "点击了图片4", Toast.LENGTH_SHORT).show()
        }
    }
}