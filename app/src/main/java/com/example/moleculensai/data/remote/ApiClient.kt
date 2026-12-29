package com.example.moleculensai.data.remote

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object ApiClient {

    /**
     * Default FastAPI base URL for Android Emulator pointing to host machine localhost:8000.
     * Override via [updateBaseUrl] when deploying to a physical device or cloud backend.
     */
    const val DEFAULT_BASE_URL = "http://10.0.2.2:8000/"

    @Volatile
    private var currentBaseUrl: String = DEFAULT_BASE_URL

    @Volatile
    private var serviceInstance: MolecuLensApiService? = null

    private fun buildClient(): OkHttpClient {
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BASIC
        }
        return OkHttpClient.Builder()
            .addInterceptor(logging)
            .connectTimeout(3, TimeUnit.SECONDS)
            .readTimeout(5, TimeUnit.SECONDS)
            .writeTimeout(5, TimeUnit.SECONDS)
            .build()
    }

    fun getService(): MolecuLensApiService {
        return serviceInstance ?: synchronized(this) {
            serviceInstance ?: Retrofit.Builder()
                .baseUrl(currentBaseUrl)
                .client(buildClient())
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(MolecuLensApiService::class.java)
                .also { serviceInstance = it }
        }
    }

    fun updateBaseUrl(newUrl: String) {
        val normalized = if (newUrl.endsWith("/")) newUrl else "$newUrl/"
        synchronized(this) {
            currentBaseUrl = normalized
            serviceInstance = null
        }
    }

    fun baseUrl(): String = currentBaseUrl
}
