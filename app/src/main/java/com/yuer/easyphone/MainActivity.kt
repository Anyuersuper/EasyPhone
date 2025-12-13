package com.yuer.easyphone

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import java.io.IOException
import java.net.URLEncoder


class MainActivity : AppCompatActivity() {
    
    private val client = OkHttpClient()
    
    // 根据运行环境选择合适的服务器地址
    private val baseUrl = "http://106.12.131.107:9842/easyphone" // 请替换为你电脑的实际IP
    
    private fun isEmulator(): Boolean {
        return (Build.FINGERPRINT.startsWith("generic")
                || Build.FINGERPRINT.startsWith("unknown")
                || Build.MODEL.contains("google_sdk")
                || Build.MODEL.contains("Emulator")
                || Build.MODEL.contains("Android SDK built for x86")
                || Build.MANUFACTURER.contains("Genymotion")
                || (Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic"))
                || "google_sdk" == Build.PRODUCT)
    }
    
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
            startWeChat();
            sendCommand("现在你就在微信页面内，请找到欲儿联系人，并给他打一个视频电话")
        }
        
        image2.setOnClickListener {
            sendCommand("现在你就在微信页面内，请找到XXX联系人，并给他打一个视频电话")
        }
        
        image3.setOnClickListener {
            sendCommand("现在你就在微信页面内，请找到XXX联系人，并给他打一个视频电话")
        }
        
        image4.setOnClickListener {
            sendCommand("现在你就在微信页面内，请找到XXX联系人，并给他打一个视频电话")
        }
    }
    private  fun  startWeChat(){
        val intent = Intent()
        intent.setClassName("com.tencent.mm", "com.tencent.mm.ui.LauncherUI")
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)  // 非 Activity 上下文需要
        startActivity(intent)
    }

    private fun sendCommand(cmd: String) {
        lifecycleScope.launch {
            try {
                // 显示正在发送请求的提示
                Toast.makeText(this@MainActivity, "正在执行: $cmd", Toast.LENGTH_SHORT).show()
                
                // 打印请求URL用于调试
                val encodedCmd = URLEncoder.encode(cmd, "UTF-8")
                val url = "$baseUrl?cmd=$encodedCmd"
                println("发送请求到: $url")
                
                // 在后台线程发送网络请求
                val response = withContext(Dispatchers.IO) {
                    makeHttpRequest(cmd)
                }
                
                // 在主线程显示结果
                if (response != null) {
                    Toast.makeText(this@MainActivity, "执行成功: $cmd", Toast.LENGTH_SHORT).show()
                    println("响应内容: $response")
                } else {
                    Toast.makeText(this@MainActivity, "执行失败: $cmd", Toast.LENGTH_SHORT).show()
                }
                
            } catch (e: Exception) {
                // 处理异常
                Toast.makeText(this@MainActivity, "网络错误: ${e.message}", Toast.LENGTH_LONG).show()
                e.printStackTrace()
            }
        }
    }
    
    private fun makeHttpRequest(cmd: String): String? {
        return try {
            // URL 编码命令参数
            val encodedCmd = URLEncoder.encode(cmd, "UTF-8")
            val url = "$baseUrl?cmd=$encodedCmd"
            
            // 构建请求
            val request = Request.Builder()
                .url(url)
                .get()
                .build()
            
            // 发送请求
            client.newCall(request).execute().use { response ->
                if (response.isSuccessful) {
                    response.body?.string()
                } else {
                    println("HTTP错误: ${response.code}")
                    null
                }
            }
        } catch (e: IOException) {
            println("网络请求异常: ${e.message}")
            null
        }
    }
}