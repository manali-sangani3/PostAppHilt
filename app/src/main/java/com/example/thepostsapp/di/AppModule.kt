package com.example.thepostsapp.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import com.example.thepostsapp.retrofit.ApiService
import com.example.thepostsapp.retrofit.RetrofitInstance
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    // Provide Retrofit Instance
    @Provides
    @Singleton
    fun provideRetrofitInstance(): RetrofitInstance {
        return RetrofitInstance()
    }

    // Provide ApiService
    @Provides
    @Singleton
    fun provideApiService(retrofitInstance: RetrofitInstance): ApiService {
        return retrofitInstance.api
    }




}