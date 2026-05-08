package com.example.thepostsapp.repo

import com.example.thepostsapp.retrofit.ApiService
import com.example.thepostsapp.retrofit.Post
import javax.inject.Inject

class PostRepository @Inject constructor(
    private val apiService: ApiService
) {
    suspend fun getPosts() : List<Post>
    { return apiService.getPosts() }
}