package com.example.core.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

/**
 * ViewModel 基类
 * 提供通用的协程启动和错误处理功能
 */
abstract class BaseViewModel : ViewModel() {
    
    /**
     * 在 viewModelScope 中启动协程
     * @param onError 错误回调
     * @param block 要执行的suspend函数
     */
    protected fun launchCatching(
        onError: ((Throwable) -> Unit)? = null,
        block: suspend () -> Unit
    ) {
        viewModelScope.launch {
            try {
                block()
            } catch (e: Exception) {
                e.printStackTrace()
                onError?.invoke(e)
            }
        }
    }
}
