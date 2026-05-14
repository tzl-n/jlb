package com.example.core.utils

import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * 协程扩展函数
 * 简化网络请求的调用
 */

private const val TAG = "NetworkUtils"

/**
 * 安全执行协程任务，自动处理异常
 * @param block 要执行的suspend函数
 * @return Result封装的结果
 */
suspend fun <T> safeApiCall(block: suspend () -> T): Result<T> {
    return withContext(Dispatchers.IO) {
        try {
            Log.d(TAG, "开始网络请求")
            val result = block()
            Log.d(TAG, "网络请求成功")
            Result.Success(result)
        } catch (e: retrofit2.HttpException) {
            val errorMessage = "HTTP错误: ${e.code()} - ${e.message()}"
            Log.e(TAG, errorMessage, e)
            Result.Error(errorMessage, e.code())
        } catch (e: java.net.SocketTimeoutException) {
            val errorMessage = "连接超时，请检查网络"
            Log.e(TAG, errorMessage, e)
            Result.Error(errorMessage, -2)
        } catch (e: java.net.UnknownHostException) {
            val errorMessage = "网络连接失败，请检查网络设置"
            Log.e(TAG, errorMessage, e)
            Result.Error(errorMessage, -3)
        } catch (e: Exception) {
            val errorMessage = "请求失败: ${e.message}"
            Log.e(TAG, errorMessage, e)
            Result.Error(errorMessage, -1)
        }
    }
}
