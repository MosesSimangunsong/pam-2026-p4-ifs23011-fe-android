package org.delcom.pam_p4_ifs23011.network.baju.data

import kotlinx.serialization.Serializable

@Serializable
data class ResponseBajuList (
    // Sesuai dengan key mapOf("baju" to bajuList) di backend
    val baju: List<ResponseBajuData>
)

@Serializable
data class ResponseBaju (
    // Sesuai dengan key mapOf("baju" to baju) di backend
    val baju: ResponseBajuData
)

@Serializable
data class ResponseBajuAdd (
    // Sesuai dengan key mapOf("bajuId" to bajuId) di backend
    val bajuId: String
)

@Serializable
data class ResponseBajuData(
    val id: String,
    val nama: String,
    val deskripsi: String,
    val bahan: String,         // Mengganti manfaat
    val perawatan: String,     // Mengganti efekSamping
    val pathGambar: String = "", // Ditambahkan agar aplikasi bisa membaca path gambar dari API
    val createdAt: String,
    val updatedAt: String
)