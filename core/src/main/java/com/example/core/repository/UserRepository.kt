package com.example.core.repository

import com.example.core.network.ApiService
import com.example.core.network.Response
import com.example.core.network.RetrofitClient
import com.example.core.network.UserDetailResponse
import com.example.core.network.UserResponse
import com.example.core.utils.Result
import com.example.core.utils.safeApiCall

/**
 * 用户数据仓库
 * 负责数据获取和处理，是 ViewModel 和数据来源之间的桥梁
 */
class UserRepository {
    
    private val apiService: ApiService = RetrofitClient.createService(ApiService::class.java)
    
    /**
     * 获取用户列表
     * @param page 页码
     * @param pageSize 每页数量
     * @return Result封装的用户列表结果
     */
    suspend fun getUsers(page: Int = 1, pageSize: Int = 10): Result<List<UserResponse>> {
        return safeApiCall {
            val response = apiService.getUsers(page, pageSize)
            if (response.isSuccess() && response.data != null) {
                response.data
            } else {
                throw Exception(response.message)
            }
        }
    }
    
    /**
     * 获取用户详情
     * @param userId 用户ID
     * @return Result封装的用户详情结果
     */
    suspend fun getUserDetail(userId: String): Result<UserDetailResponse> {
        return safeApiCall {
            val response = apiService.getUserDetail(userId)
            if (response.isSuccess() && response.data != null) {
                response.data
            } else {
                throw Exception(response.message)
            }
        }
    }
}
