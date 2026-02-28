package org.delcom.pam_p4_ifs23011.ui.viewmodels

import androidx.annotation.Keep
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import okhttp3.MultipartBody
import okhttp3.RequestBody
import org.delcom.pam_p4_ifs23011.network.baju.data.ResponseBajuData
import org.delcom.pam_p4_ifs23011.network.baju.data.ResponseProfile
import org.delcom.pam_p4_ifs23011.network.baju.service.IBajuRepository
import javax.inject.Inject

sealed interface ProfileUIState {
    data class Success(val data: ResponseProfile) : ProfileUIState
    data class Error(val message: String) : ProfileUIState
    object Loading : ProfileUIState
}

sealed interface BajuListUIState {
    data class Success(val data: List<ResponseBajuData>) : BajuListUIState
    data class Error(val message: String) : BajuListUIState
    object Loading : BajuListUIState
}

sealed interface BajuUIState {
    data class Success(val data: ResponseBajuData) : BajuUIState
    data class Error(val message: String) : BajuUIState
    object Loading : BajuUIState
}

sealed interface BajuActionUIState {
    data class Success(val message: String) : BajuActionUIState
    data class Error(val message: String) : BajuActionUIState
    object Loading : BajuActionUIState
}

data class UIStateBaju(
    val profile: ProfileUIState = ProfileUIState.Loading,
    val bajuList: BajuListUIState = BajuListUIState.Loading,
    var baju: BajuUIState = BajuUIState.Loading,
    var bajuAction: BajuActionUIState = BajuActionUIState.Loading
)

@HiltViewModel
@Keep
class BajuViewModel @Inject constructor(
    private val repository: IBajuRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow(UIStateBaju())
    val uiState = _uiState.asStateFlow()

    fun getProfile() {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    profile = ProfileUIState.Loading
                )
            }
            _uiState.update { it ->
                val tmpState = runCatching {
                    repository.getProfile()
                }.fold(
                    onSuccess = {
                        if (it.status == "success") {
                            ProfileUIState.Success(it.data!!)
                        } else {
                            ProfileUIState.Error(it.message)
                        }
                    },
                    onFailure = {
                        ProfileUIState.Error(it.message ?: "Unknown error")
                    }
                )

                it.copy(
                    profile = tmpState
                )
            }
        }
    }

    fun getAllBaju(search: String? = null) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    bajuList = BajuListUIState.Loading
                )
            }
            _uiState.update { it ->
                val tmpState = runCatching {
                    repository.getAllBaju(search)
                }.fold(
                    onSuccess = {
                        if (it.status == "success") {
                            // Mengambil property baju dari ResponseBajuList
                            BajuListUIState.Success(it.data!!.baju)
                        } else {
                            BajuListUIState.Error(it.message)
                        }
                    },
                    onFailure = {
                        BajuListUIState.Error(it.message ?: "Unknown error")
                    }
                )

                it.copy(
                    bajuList = tmpState
                )
            }
        }
    }

    fun postBaju(
        nama: RequestBody,
        deskripsi: RequestBody,
        bahan: RequestBody,
        perawatan: RequestBody,
        file: MultipartBody.Part
    ) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    bajuAction = BajuActionUIState.Loading
                )
            }
            _uiState.update { it ->
                val tmpState = runCatching {
                    repository.postBaju(
                        nama = nama,
                        deskripsi = deskripsi,
                        bahan = bahan,
                        perawatan = perawatan,
                        file = file
                    )
                }.fold(
                    onSuccess = {
                        if (it.status == "success") {
                            BajuActionUIState.Success(it.data!!.bajuId)
                        } else {
                            BajuActionUIState.Error(it.message)
                        }
                    },
                    onFailure = {
                        BajuActionUIState.Error(it.message ?: "Unknown error")
                    }
                )

                it.copy(
                    bajuAction = tmpState
                )
            }
        }
    }

    fun getBajuById(bajuId: String) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    baju = BajuUIState.Loading
                )
            }
            _uiState.update { it ->
                val tmpState = runCatching {
                    repository.getBajuById(bajuId)
                }.fold(
                    onSuccess = {
                        if (it.status == "success") {
                            BajuUIState.Success(it.data!!.baju)
                        } else {
                            BajuUIState.Error(it.message)
                        }
                    },
                    onFailure = {
                        BajuUIState.Error(it.message ?: "Unknown error")
                    }
                )

                it.copy(
                    baju = tmpState
                )
            }
        }
    }

    fun putBaju(
        bajuId: String,
        nama: RequestBody,
        deskripsi: RequestBody,
        bahan: RequestBody,
        perawatan: RequestBody,
        file: MultipartBody.Part?
    ) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    bajuAction = BajuActionUIState.Loading
                )
            }
            _uiState.update { it ->
                val tmpState = runCatching {
                    repository.putBaju(
                        bajuId = bajuId,
                        nama = nama,
                        deskripsi = deskripsi,
                        bahan = bahan,
                        perawatan = perawatan,
                        file = file
                    )
                }.fold(
                    onSuccess = {
                        if (it.status == "success") {
                            BajuActionUIState.Success(it.message)
                        } else {
                            BajuActionUIState.Error(it.message)
                        }
                    },
                    onFailure = {
                        BajuActionUIState.Error(it.message ?: "Unknown error")
                    }
                )

                it.copy(
                    bajuAction = tmpState
                )
            }
        }
    }

    fun deleteBaju(bajuId: String) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    bajuAction = BajuActionUIState.Loading
                )
            }
            _uiState.update { it ->
                val tmpState = runCatching {
                    repository.deleteBaju(
                        bajuId = bajuId
                    )
                }.fold(
                    onSuccess = {
                        if (it.status == "success") {
                            BajuActionUIState.Success(it.message)
                        } else {
                            BajuActionUIState.Error(it.message)
                        }
                    },
                    onFailure = {
                        BajuActionUIState.Error(it.message ?: "Unknown error")
                    }
                )

                it.copy(
                    bajuAction = tmpState
                )
            }
        }
    }
}