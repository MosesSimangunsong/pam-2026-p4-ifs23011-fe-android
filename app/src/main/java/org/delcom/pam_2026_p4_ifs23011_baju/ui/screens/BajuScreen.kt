package org.delcom.pam_p4_ifs23011.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import org.delcom.pam_p4_ifs23011.R
import org.delcom.pam_p4_ifs23011.helper.ConstHelper
import org.delcom.pam_p4_ifs23011.helper.RouteHelper
import org.delcom.pam_p4_ifs23011.helper.ToolsHelper
import org.delcom.pam_p4_ifs23011.network.baju.data.ResponseBajuData
import org.delcom.pam_p4_ifs23011.ui.components.BottomNavComponent
import org.delcom.pam_p4_ifs23011.ui.components.LoadingUI
import org.delcom.pam_p4_ifs23011.ui.components.TopAppBarComponent
import org.delcom.pam_p4_ifs23011.ui.viewmodels.BajuViewModel
import org.delcom.pam_p4_ifs23011.ui.viewmodels.BajuListUIState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BajuScreen(
    navController: NavHostController,
    bajuViewModel: BajuViewModel
) {
    // Ambil data dari viewmodel
    val uiStateBaju by bajuViewModel.uiState.collectAsState()

    var isLoading by remember { mutableStateOf(false) }
    var searchQuery by remember {
        mutableStateOf(TextFieldValue(""))
    }

    // Kategori Filter State
    var selectedCategory by remember { mutableStateOf("Semua") }
    val categories = listOf("Semua", "Kaos", "Kemeja", "Jaket", "Celana", "Dress", "Batik")

    // Muat data
    var bajuList by remember { mutableStateOf<List<ResponseBajuData>>(emptyList()) }

    fun fetchBajuData(){
        isLoading = true
        bajuViewModel.getAllBaju(searchQuery.text)
    }

    // Picu pengambilan data baju
    LaunchedEffect(Unit) {
        fetchBajuData()
    }

    // Picu ketika terjadi perubahan data baju
    LaunchedEffect(uiStateBaju.bajuList){
        if(uiStateBaju.bajuList !is BajuListUIState.Loading){
            isLoading = false

            bajuList = if(uiStateBaju.bajuList is BajuListUIState.Success) {
                (uiStateBaju.bajuList as BajuListUIState.Success).data
            }else{
                emptyList()
            }
        }
    }

    // Tampilkan halaman loading
    if(isLoading){
        LoadingUI()
        return
    }

    // ==========================================
    // LOGIKA FILTER LOKAL BERDASARKAN KATEGORI
    // ==========================================
    val filteredBajuList = remember(bajuList, selectedCategory) {
        if (selectedCategory == "Semua") {
            bajuList
        } else {
            bajuList.filter { baju ->
                // Filter cerdas: cari kata kategori di dalam nama ATAU deskripsi baju
                baju.nama.contains(selectedCategory, ignoreCase = true) ||
                        baju.deskripsi.contains(selectedCategory, ignoreCase = true)
            }
        }
    }

    fun onOpen(bajuId: String) {
        RouteHelper.to(
            navController = navController,
            destination = "baju/${bajuId}"
        )
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Top App Bar dengan Search bawaan Backend
        TopAppBarComponent(
            navController = navController,
            title = "Koleksi Baju",
            showBackButton = false,
            withSearch = true,
            searchQuery = searchQuery,
            onSearchQueryChange = { query ->
                searchQuery = query
            },
            onSearchAction = {
                fetchBajuData()
            }
        )

        // ==========================================
        // UI BARU: ROW KATEGORI (FILTER CHIPS)
        // ==========================================
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(categories) { category ->
                FilterChip(
                    selected = selectedCategory == category,
                    onClick = { selectedCategory = category },
                    label = { Text(category) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                        selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                )
            }
        }

        // Content
        Box(
            modifier = Modifier
                .weight(1f)
        ) {
            // Berikan data yang SUDAH DIFILTER ke BajuUI
            BajuUI(
                bajuList = filteredBajuList,
                onOpen = ::onOpen
            )

            Box(
                modifier = Modifier
                    .fillMaxSize()
            )
            {
                // Floating Action Button
                FloatingActionButton(
                    onClick = {
                        RouteHelper.to(
                            navController,
                            ConstHelper.RouteNames
                                .BajuAdd
                                .path
                        )
                    },
                    modifier = Modifier
                        .align(Alignment.BottomEnd) // pojok kanan bawah
                        .padding(16.dp) // jarak dari tepi
                    ,
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Tambah Baju"
                    )
                }
            }
        }
        // Bottom Nav
        BottomNavComponent(navController = navController)
    }
}

@Composable
fun BajuUI(
    bajuList: List<ResponseBajuData>,
    onOpen: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp), // Disesuaikan agar lebih rapi
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        items(bajuList) { baju ->
            BajuItemUI(
                baju,
                onOpen
            )
        }
    }

    // Tampilan jika data kosong (atau tidak ada yang cocok dengan filter)
    if(bajuList.isEmpty()){
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                shape = MaterialTheme.shapes.medium,
                elevation = CardDefaults.cardElevation(2.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Text(
                    text = "Item tidak ditemukan. Coba kategori lain!",
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun BajuItemUI(
    baju: ResponseBajuData,
    onOpen: (String) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp) // Jarak antar card diperkecil sedikit agar padat
            .clickable {
                onOpen(baju.id)
            },
        shape = MaterialTheme.shapes.medium,
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = ToolsHelper.getBajuImageUrl(baju.id),
                contentDescription = baju.nama,
                placeholder = painterResource(R.drawable.img_placeholder),
                error = painterResource(R.drawable.img_placeholder),
                modifier = Modifier
                    .size(80.dp) // Ukuran gambar diperbesar sedikit
                    .clip(MaterialTheme.shapes.medium),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column(
                modifier = Modifier
                    .weight(1f)
            ) {
                Text(
                    text = baju.nama,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = baju.deskripsi,
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Preview(showBackground = true, name = "Light Mode")
@Composable
fun PreviewBajuUI() {
//    DelcomTheme {
//        BajuUI(
//            bajuList = emptyList(),
//            onOpen = {}
//        )
//    }
}