package com.example.core.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.core.network.UserDetailResponse
import com.example.core.network.UserResponse
import com.example.core.repository.UserRepository
import com.example.core.utils.Result

/**
 * 用户 ViewModel
 * 负责管理用户相关的数据和业务逻辑
 */
class UserViewModel : BaseViewModel() {
    
    private val repository = UserRepository()
    
    // 用户列表数据
    private val _users = MutableLiveData<Result<List<UserResponse>>>()
    val users: LiveData<Result<List<UserResponse>>> = _users
    
    // 用户详情数据
    private val _userDetail = MutableLiveData<Result<UserDetailResponse>>()
    val userDetail: LiveData<Result<UserDetailResponse>> = _userDetail
    
    /**
     * 获取用户列表
     * @param page 页码
     * @param pageSize 每页数量
     */
    fun getUsers(page: Int = 1, pageSize: Int = 10) {
        launchCatching {
            _users.value = Result.Loading
            val result = repository.getUsers(page, pageSize)
            _users.value = result
        }
    }
    
    /**
     * 获取用户详情
     * @param userId 用户ID
     */
    fun getUserDetail(userId: String) {
        launchCatching {
            _userDetail.value = Result.Loading
            val result = repository.getUserDetail(userId)
            _userDetail.value = result
        }
    }
    
    /**
     * 刷新用户列表
     */
    fun refreshUsers() {
        getUsers(1, 10)
    }
}
