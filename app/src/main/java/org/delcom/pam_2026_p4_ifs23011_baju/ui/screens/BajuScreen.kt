package org.delcom.pam_p4_ifs23011.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
        // Top App Bar
        TopAppBarComponent(
            navController = navController,
            title = "Daftar Baju",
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
        // Content
        Box(
            modifier = Modifier
                .weight(1f)
        ) {
            BajuUI(
                bajuList = bajuList,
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
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        items(bajuList) { baju ->
            BajuItemUI(
                baju,
                onOpen
            )
        }
    }

    if(bajuList.isEmpty()){
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            shape = MaterialTheme.shapes.medium,
            elevation = CardDefaults.cardElevation(4.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Text(
                text = "Tidak ada data baju!",
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            )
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
            .padding(8.dp)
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
                .padding(12.dp)
        ) {
            AsyncImage(
                model = ToolsHelper.getBajuImageUrl(baju.id),
                contentDescription = baju.nama,
                placeholder = painterResource(R.drawable.img_placeholder),
                error = painterResource(R.drawable.img_placeholder),
                modifier = Modifier
                    .size(70.dp)
                    .clip(MaterialTheme.shapes.medium),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier
                    .weight(1f)
            ) {
                Text(
                    text = baju.nama,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = baju.deskripsi,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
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