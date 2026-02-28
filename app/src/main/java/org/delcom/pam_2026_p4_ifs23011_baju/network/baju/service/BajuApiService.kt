package org.delcom.pam_p4_ifs23011.network.baju.service

import okhttp3.MultipartBody
import okhttp3.RequestBody
import org.delcom.pam_p4_ifs23011.network.data.ResponseMessage
import org.delcom.pam_p4_ifs23011.network.baju.data.ResponseBaju
import org.delcom.pam_p4_ifs23011.network.baju.data.ResponseBajuAdd
import org.delcom.pam_p4_ifs23011.network.baju.data.ResponseBajuList
import org.delcom.pam_p4_ifs23011.network.baju.data.ResponseProfile
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Part
import retrofit2.http.Path
import retrofit2.http.Query

interface BajuApiService {
    // Ambil profile developer
    @GET("profile")
    suspend fun getProfile(): ResponseMessage<ResponseProfile?>

    // Ambil semua data baju
    @GET("baju")
    suspend fun getAllBaju(
        @Query("search") search: String? = null
    ): ResponseMessage<ResponseBajuList?>

    // Tambah data baju
    @Multipart
    @POST("baju")
    suspend fun postBaju(
        @Part("nama") nama: RequestBody,
        @Part("deskripsi") deskripsi: RequestBody,
        @Part("bahan") bahan: RequestBody,             // Mengganti manfaat
        @Part("perawatan") perawatan: RequestBody,     // Mengganti efekSamping
        @Part file: MultipartBody.Part
    ): ResponseMessage<ResponseBajuAdd?>

    // Ambil data baju berdasarkan ID
    @GET("baju/{bajuId}")
    suspend fun getBajuById(
        @Path("bajuId") bajuId: String
    ): ResponseMessage<ResponseBaju?>

    // Ubah data baju
    @Multipart
    @PUT("baju/{bajuId}")
    suspend fun putBaju(
        @Path("bajuId") bajuId: String,
        @Part("nama") nama: RequestBody,
        @Part("deskripsi") deskripsi: RequestBody,
        @Part("bahan") bahan: RequestBody,             // Mengganti manfaat
        @Part("perawatan") perawatan: RequestBody,     // Mengganti efekSamping
        @Part file: MultipartBody.Part? = null
    ): ResponseMessage<String?>

    // Hapus data baju
    @DELETE("baju/{bajuId}")
    suspend fun deleteBaju(
        @Path("bajuId") bajuId: String
    ): ResponseMessage<String?>
}