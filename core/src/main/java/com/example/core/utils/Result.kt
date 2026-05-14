package com.example.core.utils

/**
 * 网络请求结果封装类
 * 统一处理成功、失败、加载状态
 */
sealed class Result<out T> {
    /**
     * 加载中状态
     */
    object Loading : Result<Nothing>()
    
    /**
     * 成功状态
     * @param data 返回的数据
     */
    data class Success<out T>(val data: T) : Result<T>()
    
    /**
     * 失败状态
     * @param message 错误信息
     * @param code 错误码
     */
    data class Error(val message: String, val code: Int = -1) : Result<Nothing>()
    
    /**
     * 判断是否成功
     */
    fun isSuccess(): Boolean {
        return this is Success
    }
    
    /**
     * 判断是否失败
     */
    fun isError(): Boolean {
        return this is Error
    }
    
    /**
     * 判断是否加载中
     */
    fun isLoading(): Boolean {
        return this is Loading
    }
}
