# MVVM 架构说明文档

## 📁 项目结构

```
com.example.jlb/
├── network/                    # 网络层
│   ├── RetrofitClient.kt      # Retrofit 客户端单例
│   └── ApiService.kt          # API 接口定义
├── repository/                 # 数据层
│   └── UserRepository.kt      # 用户数据仓库
├── viewmodel/                  # ViewModel 层
│   ├── BaseViewModel.kt       # ViewModel 基类
│   └── UserViewModel.kt       # 用户 ViewModel
├── utils/                      # 工具类
│   ├── Result.kt              # 结果封装类
│   └── NetworkUtils.kt        # 网络工具扩展函数
└── MainActivity.kt             # UI 层（View）
```

## 🏗️ 架构分层

### 1. **View 层（UI 层）**
- **职责**：展示数据，接收用户交互
- **组件**：Activity、Fragment
- **示例**：[MainActivity.kt](file:///D:/Android/jlb/app/src/main/java/com/example/jlb/MainActivity.kt)

### 2. **ViewModel 层**
- **职责**：管理 UI 相关数据，处理业务逻辑
- **特点**：
  - 继承自 `BaseViewModel`
  - 使用 `LiveData` 向 View 层发送数据
  - 通过 `Repository` 获取数据
- **示例**：[UserViewModel.kt](file:///D:/Android/jlb/app/src/main/java/com/example/jlb/viewmodel/UserViewModel.kt)

### 3. **Repository 层（数据层）**
- **职责**：数据获取和处理的统一入口
- **功能**：
  - 从网络或本地数据库获取数据
  - 数据转换和处理
  - 返回统一的 `Result` 封装
- **示例**：[UserRepository.kt](file:///D:/Android/jlb/app/src/main/java/com/example/jlb/repository/UserRepository.kt)

### 4. **Network 层（网络层）**
- **职责**：网络请求的封装
- **组件**：
  - `RetrofitClient`：Retrofit 单例配置
  - `ApiService`：API 接口定义
- **示例**：[RetrofitClient.kt](file:///D:/Android/jlb/app/src/main/java/com/example/jlb/network/RetrofitClient.kt)

## 🔧 核心技术栈

### 依赖库版本
- **Retrofit**: 2.9.0 - RESTful API 客户端
- **OkHttp**: 4.12.0 - HTTP 客户端
- **Lifecycle**: 2.7.0 - 生命周期感知组件
- **Coroutines**: 1.7.3 - Kotlin 协程
- **Gson**: 2.10.1 - JSON 解析

## 📝 使用说明

### 1. 添加新的 API 接口

在 [ApiService.kt](file:///D:/Android/jlb/app/src/main/java/com/example/jlb/network/ApiService.kt) 中添加接口：

```kotlin
@GET("your-endpoint")
suspend fun yourMethod(@Query("param") param: String): Response<YourDataClass>
```

### 2. 创建数据模型

```kotlin
data class YourDataClass(
    val id: String,
    val name: String,
    // ...其他字段
)
```

### 3. 在 Repository 中调用 API

```kotlin
suspend fun yourMethod(param: String): Result<YourDataClass> {
    return safeApiCall {
        val response = apiService.yourMethod(param)
        if (response.isSuccess() && response.data != null) {
            response.data
        } else {
            throw Exception(response.message)
        }
    }
}
```

### 4. 在 ViewModel 中暴露数据

```kotlin
private val _yourData = MutableLiveData<Result<YourDataClass>>()
val yourData: LiveData<Result<YourDataClass>> = _yourData

fun loadData(param: String) {
    launchCatching {
        _yourData.value = Result.Loading
        val result = repository.yourMethod(param)
        _yourData.value = result
    }
}
```

### 5. 在 Activity/Fragment 中观察数据

```kotlin
viewModel.yourData.observe(this) { result ->
    when (result) {
        is Result.Loading -> { /* 显示加载 */ }
        is Result.Success -> { /* 更新 UI */ }
        is Result.Error -> { /* 显示错误 */ }
    }
}
```

## 🎯 核心特性

### ✅ Result 状态封装
统一的三态封装：
- `Result.Loading` - 加载中
- `Result.Success(data)` - 成功，携带数据
- `Result.Error(message, code)` - 失败，携带错误信息

### ✅ 协程支持
所有网络请求都是异步的，不会阻塞主线程。

### ✅ 自动异常处理
`safeApiCall` 函数自动捕获并处理常见异常：
- HTTP 错误
- 超时
- 网络不可用
- 其他异常

### ✅ 生命周期安全
使用 `LiveData` 和 `viewModelScope`，确保在组件销毁时自动清理资源。

## ⚙️ 配置说明

### 修改 Base URL
在 [RetrofitClient.kt](file:///D:/Android/jlb/app/src/main/java/com/example/jlb/network/RetrofitClient.kt) 中修改：

```kotlin
private const val BASE_URL = "https://your-api-domain.com/"
```

### 配置 OkHttp
可以添加拦截器、认证等：

```kotlin
private val okHttpClient: OkHttpClient by lazy {
    OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .addInterceptor(yourCustomInterceptor) // 自定义拦截器
        .connectTimeout(30, TimeUnit.SECONDS)
        .build()
}
```

## 🚀 快速开始

1. **同步 Gradle**：点击 "Sync Project with Gradle Files"
2. **配置 API 地址**：修改 `RetrofitClient.kt` 中的 `BASE_URL`
3. **定义 API 接口**：在 `ApiService.kt` 中添加你的接口
4. **创建数据模型**：定义你的数据类
5. **实现业务逻辑**：在 ViewModel 中调用 Repository
6. **观察数据变化**：在 Activity/Fragment 中观察 LiveData

## 📌 注意事项

1. **不要在主线程执行网络请求**：所有 suspend 函数都会在 IO 线程执行
2. **及时取消不必要的请求**：ViewModel 会在销毁时自动取消协程
3. **处理空值和错误**：始终检查 Result 的状态
4. **避免内存泄漏**：使用 lifecycle-aware 组件（LiveData、viewModelScope）

## 🔗 相关文件

- [libs.versions.toml](file:///D:/Android/jlb/gradle/libs.versions.toml) - 依赖版本管理
- [app/build.gradle.kts](file:///D:/Android/jlb/app/build.gradle.kts) - 应用级构建配置
- [AndroidManifest.xml](file:///D:/Android/jlb/app/src/main/AndroidManifest.xml) - 权限配置

---

**提示**：这是一个完整的 MVVM 框架示例，你可以根据实际需求进行扩展和修改。
