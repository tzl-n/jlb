package com.example.jlb

import android.os.Bundle
import android.util.Log
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.core.utils.Result
import com.example.core.viewmodel.UserViewModel

/**
 * 主 Activity
 * 演示如何使用 MVVM 架构观察数据变化
 */
class MainActivity : AppCompatActivity() {
    
    // 使用 viewModels 委托创建 ViewModel 实例（来自 core 模块）
    private val viewModel: UserViewModel by viewModels()
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        // 初始化视图
        initView()
        
        // 观察用户列表数据
        observeUsers()
        
        // 加载数据
        viewModel.getUsers()
    }
    
    private fun initView() {
        // 在这里初始化你的视图组件
        Log.d("MainActivity", "MVVM 框架已启动")
    }
    
    /**
     * 观察用户列表数据变化
     */
    private fun observeUsers() {
        viewModel.users.observe(this) { result ->
            when (result) {
                is Result.Loading -> {
                    // 显示加载状态
                    Log.d("MainActivity", "加载中...")
                }
                is Result.Success -> {
                    // 处理成功数据
                    val users = result.data
                    Log.d("MainActivity", "获取到 ${users.size} 个用户")
                    // TODO: 更新 UI 显示用户列表
                }
                is Result.Error -> {
                    // 处理错误
                    Log.e("MainActivity", "错误: ${result.message}")
                    // TODO: 显示错误提示
                }
            }
        }
    }
}