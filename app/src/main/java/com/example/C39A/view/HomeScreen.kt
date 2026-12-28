package com.example.C39A.view

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.C39A.R
import com.example.C39A.model.ProductModel
import com.example.C39A.repository.ProductRepoImpl
import com.example.C39A.ui.theme.MyApplicationTheme
import com.example.C39A.viewmodel.ProductViewModel

class HomeScreen : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                HomeBody()
            }
        }
    }
}

@Composable
fun HomeBody() {
    val isPreview = LocalInspectionMode.current
    val context = LocalContext.current
    val activity = context as? Activity

    if (isPreview) {
        val sampleProducts = listOf(
            ProductModel("1", "Sample Product 1", 29.99, "Sample description 1", null),
            ProductModel("2", "Sample Product 2", 49.99, "Sample description 2", null)
        )
        HomeScreenContent(
            allProducts = sampleProducts,
            isLoading = false,
            onEditClick = {},
            onDeleteClick = {}
        )
    } else {
        val productVM = remember {
            ProductViewModel(ProductRepoImpl())
        }

        LaunchedEffect(Unit) {
            productVM.getAllProduct()
        }

        val allProductsState = productVM.allProducts.observeAsState(initial = emptyList())
        val isLoadingState = productVM.loading.observeAsState(initial = false)

        HomeScreenContent(
            allProducts = allProductsState.value ?: emptyList(),
            isLoading = isLoadingState.value ?: false,
            onEditClick = { productId ->
                val intent = Intent(context, AddProductActivity::class.java)
                intent.putExtra("id", productId)
                activity?.startActivity(intent)
            },
            onDeleteClick = { productId ->
                productVM.deleteProduct(productId) { success, message ->
                    Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                }
            }
        )
    }
}

@Composable
fun HomeScreenContent(
    allProducts: List<ProductModel>,
    isLoading: Boolean,
    onEditClick: (String) -> Unit = {},
    onDeleteClick: (String) -> Unit = {}
) {
    Scaffold(
        containerColor = Color(0xFFF5F5F5)
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center)
                )
            } else if (allProducts.isEmpty()) {
                Text(
                    text = "No products available yet.\nTap '+' to add one!",
                    modifier = Modifier.align(Alignment.Center),
                    color = Color.Gray,
                    fontSize = 16.sp
                )
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(allProducts) { data ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 6.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = Color.White
                            ),
                            elevation = CardDefaults.cardElevation(
                                defaultElevation = 3.dp
                            )
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                // Product Image / Thumbnail
                                Box(
                                    modifier = Modifier
                                        .size(70.dp)
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(Color(0xFFEEEEEE)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (!data.imageUrl.isNullOrBlank()) {
                                        AsyncImage(
                                            model = data.imageUrl,
                                            contentDescription = data.productName,
                                            modifier = Modifier.fillMaxSize(),
                                            contentScale = ContentScale.Crop
                                        )
                                    } else {
                                        Image(
                                            painter = painterResource(R.drawable.character),
                                            contentDescription = "No Image",
                                            modifier = Modifier.fillMaxSize(),
                                            contentScale = ContentScale.Crop
                                        )
                                    }
                                }

                                // Product Details
                                Column(
                                    modifier = Modifier
                                        .weight(1f)
                                        .padding(horizontal = 12.dp)
                                ) {
                                    Text(
                                        text = data.productName,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 18.sp,
                                        color = Color.Black
                                    )
                                    Text(
                                        text = "$${data.price}",
                                        fontWeight = FontWeight.SemiBold,
                                        fontSize = 15.sp,
                                        color = Color(0xFF2E7D32),
                                        modifier = Modifier.padding(vertical = 2.dp)
                                    )
                                    Text(
                                        text = data.desc,
                                        fontSize = 14.sp,
                                        color = Color.Gray
                                    )
                                }

                                // Edit & Delete Options
                                Row(
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    IconButton(
                                        onClick = { onEditClick(data.id) }
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Edit,
                                            contentDescription = "Edit Product",
                                            tint = Color(0xFF1976D2)
                                        )
                                    }
                                    IconButton(
                                        onClick = { onDeleteClick(data.id) }
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Delete,
                                            contentDescription = "Delete Product",
                                            tint = Color(0xFFD32F2F)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomePreview() {
    MyApplicationTheme {
        HomeBody()
    }
}
