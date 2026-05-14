package com.example.core.network

import retrofit2.http.GET
import retrofit2.http.Query

/**
 * API 接口定义
 * 在此添加所有的网络请求接口
 */
interface ApiService {
    
    /**
     * 示例：获取用户列表
     * @param page 页码
     * @param pageSize 每页数量
     */
    @GET("users")
    suspend fun getUsers(
        @Query("page") page: Int = 1,
        @Query("pageSize") pageSize: Int = 10
    ): Response<List<UserResponse>>
    
    /**
     * 示例：获取用户详情
     * @param userId 用户ID
     */
    @GET("users/detail")
    suspend fun getUserDetail(
        @Query("userId") userId: String
    ): Response<UserDetailResponse>
}

// 示例数据模型
data class UserResponse(
    val id: String,
    val name: String,
    val email: String,
    val avatar: String?
)

data class UserDetailResponse(
    val id: String,
    val name: String,
    val email: String,
    val phone: String?,
    val address: String?,
    val avatar: String?
)

// 统一响应包装类
data class Response<T>(
    val code: Int,
    val message: String,
    val data: T?
) {
    fun isSuccess(): Boolean {
        return code == 200
    }
}
