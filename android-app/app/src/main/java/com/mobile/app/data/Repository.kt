package com.mobile.app.data

import com.mobile.app.model.*
import com.mobile.app.network.ApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Repository(private val apiService: ApiService) {
    
    // Authentication
    suspend fun register(request: RegisterRequest): Result<AuthResponse> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.register(request)
            if (response.isSuccessful && response.body()?.success == true) {
                response.body()?.data?.let {
                    Result.success(it)
                } ?: Result.failure(Exception("No data received"))
            } else {
                Result.failure(Exception(response.body()?.message ?: "Registration failed"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun login(request: LoginRequest): Result<AuthResponse> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.login(request)
            if (response.isSuccessful && response.body()?.success == true) {
                response.body()?.data?.let {
                    Result.success(it)
                } ?: Result.failure(Exception("No data received"))
            } else {
                Result.failure(Exception(response.body()?.message ?: "Login failed"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    // User
    suspend fun getAllUsers(): Result<List<User>> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.getAllUsers()
            if (response.isSuccessful && response.body()?.success == true) {
                response.body()?.data?.let {
                    Result.success(it)
                } ?: Result.failure(Exception("No data received"))
            } else {
                Result.failure(Exception(response.body()?.message ?: "Failed to fetch users"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun getCurrentUser(): Result<User> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.getCurrentUser()
            if (response.isSuccessful && response.body()?.success == true) {
                response.body()?.data?.let {
                    Result.success(it)
                } ?: Result.failure(Exception("No data received"))
            } else {
                Result.failure(Exception(response.body()?.message ?: "Failed to fetch user"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    // Posts
    suspend fun getAllPosts(): Result<List<Post>> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.getAllPosts()
            if (response.isSuccessful && response.body()?.success == true) {
                response.body()?.data?.let {
                    Result.success(it)
                } ?: Result.failure(Exception("No data received"))
            } else {
                Result.failure(Exception(response.body()?.message ?: "Failed to fetch posts"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun getPublishedPosts(): Result<List<Post>> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.getPublishedPosts()
            if (response.isSuccessful && response.body()?.success == true) {
                response.body()?.data?.let {
                    Result.success(it)
                } ?: Result.failure(Exception("No data received"))
            } else {
                Result.failure(Exception(response.body()?.message ?: "Failed to fetch posts"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun getUserPosts(userId: Long): Result<List<Post>> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.getUserPosts(userId)
            if (response.isSuccessful && response.body()?.success == true) {
                response.body()?.data?.let {
                    Result.success(it)
                } ?: Result.failure(Exception("No data received"))
            } else {
                Result.failure(Exception(response.body()?.message ?: "Failed to fetch posts"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun createPost(post: Post): Result<Post> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.createPost(post)
            if (response.isSuccessful && response.body()?.success == true) {
                response.body()?.data?.let {
                    Result.success(it)
                } ?: Result.failure(Exception("No data received"))
            } else {
                Result.failure(Exception(response.body()?.message ?: "Failed to create post"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun updatePost(id: Long, post: Post): Result<Post> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.updatePost(id, post)
            if (response.isSuccessful && response.body()?.success == true) {
                response.body()?.data?.let {
                    Result.success(it)
                } ?: Result.failure(Exception("No data received"))
            } else {
                Result.failure(Exception(response.body()?.message ?: "Failed to update post"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun deletePost(id: Long): Result<Unit> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.deletePost(id)
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(Unit)
            } else {
                Result.failure(Exception(response.body()?.message ?: "Failed to delete post"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
