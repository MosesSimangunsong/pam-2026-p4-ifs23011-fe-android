package org.delcom.pam_p4_ifs23011.network.baju.service

import okhttp3.MultipartBody
import okhttp3.RequestBody
import org.delcom.pam_p4_ifs23011.helper.SuspendHelper
import org.delcom.pam_p4_ifs23011.network.data.ResponseMessage
import org.delcom.pam_p4_ifs23011.network.baju.data.ResponseBaju
import org.delcom.pam_p4_ifs23011.network.baju.data.ResponseBajuAdd
import org.delcom.pam_p4_ifs23011.network.baju.data.ResponseBajuList
import org.delcom.pam_p4_ifs23011.network.baju.data.ResponseProfile

class BajuRepository (private val bajuApiService: BajuApiService): IBajuRepository {
    override suspend fun getProfile(): ResponseMessage<ResponseProfile?> {
        return SuspendHelper.safeApiCall {
            bajuApiService.getProfile()
        }
    }

    override suspend fun getAllBaju(search: String?): ResponseMessage<ResponseBajuList?> {
        return SuspendHelper.safeApiCall {
            bajuApiService.getAllBaju(search)
        }
    }

    override suspend fun postBaju(
        nama: RequestBody,
        deskripsi: RequestBody,
        bahan: RequestBody,            // Mengganti manfaat
        perawatan: RequestBody,        // Mengganti efekSamping
        file: MultipartBody.Part
    ): ResponseMessage<ResponseBajuAdd?> {
        return SuspendHelper.safeApiCall {
            bajuApiService.postBaju(
                nama = nama,
                deskripsi = deskripsi,
                bahan = bahan,
                perawatan = perawatan,
                file = file
            )
        }
    }

    override suspend fun getBajuById(bajuId: String): ResponseMessage<ResponseBaju?> {
        return SuspendHelper.safeApiCall {
            bajuApiService.getBajuById(bajuId)
        }
    }

    override suspend fun putBaju(
        bajuId: String,
        nama: RequestBody,
        deskripsi: RequestBody,
        bahan: RequestBody,            // Mengganti manfaat
        perawatan: RequestBody,        // Mengganti efekSamping
        file: MultipartBody.Part?
    ): ResponseMessage<String?> {
        return SuspendHelper.safeApiCall {
            bajuApiService.putBaju(
                bajuId = bajuId,
                nama = nama,
                deskripsi = deskripsi,
                bahan = bahan,
                perawatan = perawatan,
                file = file
            )
        }
    }

    override suspend fun deleteBaju(bajuId: String): ResponseMessage<String?> {
        return SuspendHelper.safeApiCall {
            bajuApiService.deleteBaju(bajuId)
        }
    }
}