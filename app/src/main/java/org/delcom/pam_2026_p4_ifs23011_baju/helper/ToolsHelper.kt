package org.delcom.pam_p4_ifs23011.helper

import android.content.Context
import android.net.Uri
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import org.delcom.pam_p4_ifs23011.BuildConfig
import java.io.File

object ToolsHelper {
    // Mengubah fungsi getPlantImageUrl menjadi getBajuImageUrl
    fun getBajuImageUrl(bajuId: String): String{
        // Mengubah BASE_URL_PANTS_API menjadi BASE_URL_PANTS_API dan endpoint ke baju
        return "${BuildConfig.BASE_URL_BAJU_API}baju/${bajuId}/image"
    }

    fun getPlantImageUrl(plantId: String): String {
        return "${BuildConfig.BASE_URL_PANTS_API}plants/${plantId}/image"
    }

    fun getProfilePhotoUrl(): String{
        // Mengubah BASE_URL_PANTS_API menjadi BASE_URL_PANTS_API
        return "${BuildConfig.BASE_URL_BAJU_API}profile/photo"
    }

    fun String.toRequestBodyText(): RequestBody {
        return this.toRequestBody("text/plain".toMediaTypeOrNull())
    }

    fun uriToMultipart(
        context: Context,
        uri: Uri,
        partName: String
    ): MultipartBody.Part {
        val file = uriToFile(context, uri)

        val requestFile = file
            .asRequestBody("image/*".toMediaTypeOrNull())

        return MultipartBody.Part.createFormData(
            partName,
            file.name,
            requestFile
        )
    }

    fun uriToFile(context: Context, uri: Uri): File {
        val file = File.createTempFile("upload", ".tmp", context.cacheDir)

        context.contentResolver.openInputStream(uri)?.use { input ->
            file.outputStream().use { output ->
                input.copyTo(output)
            }
        }

        return file
    }
}