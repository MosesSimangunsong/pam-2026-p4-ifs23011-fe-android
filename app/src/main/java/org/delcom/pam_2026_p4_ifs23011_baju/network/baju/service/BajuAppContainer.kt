package org.delcom.pam_p4_ifs23011.network.baju.service

import retrofit2.converter.gson.GsonConverterFactory
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import org.delcom.pam_p4_ifs23011.BuildConfig
import java.util.concurrent.TimeUnit

class BajuAppContainer: IBajuAppContainer {
    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = if (BuildConfig.DEBUG) {
            HttpLoggingInterceptor.Level.BODY
        } else {
            HttpLoggingInterceptor.Level.NONE
        }
    }

    val okHttpClient = OkHttpClient.Builder().apply {
        if (BuildConfig.DEBUG) {
            addInterceptor(loggingInterceptor)
        }

        connectTimeout(2, TimeUnit.MINUTES)
        readTimeout(2, TimeUnit.MINUTES)
        writeTimeout(2, TimeUnit.MINUTES)
    }.build()

    private val retrofit = Retrofit.Builder()
        // Mengubah BASE_URL_PANTS_API menjadi BASE_URL_PANTS_API
        // Pastikan Anda memperbarui variabel ini di file konfigurasi Anda (build.gradle.kts / local.properties)
        .baseUrl(BuildConfig.BASE_URL_BAJU_API)
        .addConverterFactory(GsonConverterFactory.create())
        .client(okHttpClient)
        .build()

    private val retrofitService: BajuApiService by lazy {
        retrofit.create(BajuApiService::class.java)
    }

    override val bajuRepository: IBajuRepository by lazy {
        BajuRepository(retrofitService)
    }
}