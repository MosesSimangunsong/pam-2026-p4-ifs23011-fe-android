package org.delcom.pam_p4_ifs23011.network.baju.service

import okhttp3.MultipartBody
import okhttp3.RequestBody
import org.delcom.pam_p4_ifs23011.network.data.ResponseMessage
import org.delcom.pam_p4_ifs23011.network.baju.data.ResponseBaju
import org.delcom.pam_p4_ifs23011.network.baju.data.ResponseBajuAdd
import org.delcom.pam_p4_ifs23011.network.baju.data.ResponseBajuList
import org.delcom.pam_p4_ifs23011.network.baju.data.ResponseProfile

interface IBajuRepository {
    // Ambil profile developer
    suspend fun getProfile(): ResponseMessage<ResponseProfile?>

    // Ambil semua data baju
    suspend fun getAllBaju(
        search: String? = null
    ): ResponseMessage<ResponseBajuList?>

    // Tambah data baju
    suspend fun postBaju(
        nama: RequestBody,
        deskripsi: RequestBody,
        bahan: RequestBody,            // Mengganti manfaat
        perawatan: RequestBody,        // Mengganti efekSamping
        file: MultipartBody.Part
    ): ResponseMessage<ResponseBajuAdd?>

    // Ambil data baju berdasarkan ID
    suspend fun getBajuById(
        bajuId: String                 // Mengganti plantId
    ): ResponseMessage<ResponseBaju?>

    // Ubah data baju
    suspend fun putBaju(
        bajuId: String,                // Mengganti plantId
        nama: RequestBody,
        deskripsi: RequestBody,
        bahan: RequestBody,            // Mengganti manfaat
        perawatan: RequestBody,        // Mengganti efekSamping
        file: MultipartBody.Part? = null
    ): ResponseMessage<String?>

    // Hapus data baju
    suspend fun deleteBaju(
        bajuId: String                 // Mengganti plantId
    ): ResponseMessage<String?>
}