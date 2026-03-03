package org.delcom.pam_p4_ifs23011

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import dagger.hilt.android.AndroidEntryPoint
import org.delcom.pam_p4_ifs23011.ui.UIApp
import org.delcom.pam_p4_ifs23011.ui.theme.DelcomTheme
// Ubah import dari PlantViewModel ke BajuViewModel
import org.delcom.pam_p4_ifs23011.ui.viewmodels.BajuViewModel
import org.delcom.pam_p4_ifs23011.ui.viewmodels.PlantViewModel

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    // Ubah inisialisasi ViewModel menjadi BajuViewModel
    private val bajuViewModel: BajuViewModel by viewModels()
    private val plantViewModel: PlantViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DelcomTheme {
                UIApp(
                    // Ubah parameter yang dikirimkan ke UIApp
                    bajuViewModel = bajuViewModel,
                    plantViewModel = plantViewModel
                )
            }
        }
    }
}