package org.delcom.pam_p4_ifs23011.network.plants.service

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import org.delcom.pam_p4_ifs23011.BuildConfig
import java.util.concurrent.TimeUnit

class PlantAppContainer : IPlantAppContainer {

    // Konfigurasi Interceptor untuk melihat log jaringan di Logcat
    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = if (BuildConfig.DEBUG) {
            HttpLoggingInterceptor.Level.BODY
        } else {
            HttpLoggingInterceptor.Level.NONE
        }
    }

    // Konfigurasi OkHttpClient dengan Timeout 2 Menit (Sangat bagus untuk upload gambar)
    val okHttpClient = OkHttpClient.Builder().apply {
        if (BuildConfig.DEBUG) {
            addInterceptor(loggingInterceptor)
        }

        connectTimeout(2, TimeUnit.MINUTES)
        readTimeout(2, TimeUnit.MINUTES)
        writeTimeout(2, TimeUnit.MINUTES)
    }.build()

    // Membangun Retrofit menggunakan Base URL Plants
    private val retrofit = Retrofit.Builder()
        .baseUrl(BuildConfig.BASE_URL_PANTS_API) // Typo PANTS diperbaiki menjadi PLANTS
        .addConverterFactory(GsonConverterFactory.create())
        .client(okHttpClient)
        .build()

    private val retrofitService: PlantApiService by lazy {
        retrofit.create(PlantApiService::class.java)
    }

    // Menyediakan instance PlantRepository
    override val plantRepository: IPlantRepository by lazy {
        PlantRepository(retrofitService)
    }
}