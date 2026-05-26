package dev.tiagoaguiar.kingburguer.coupon.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import dev.tiagoaguiar.kingburguer.common.formatted
import dev.tiagoaguiar.kingburguer.product.data.CouponResponse

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CouponScreen(
    modifier: Modifier,
    viewModel: CouponViewModel = hiltViewModel()
) {

    //Atualiza sempre que a tela é visível
    LaunchedEffect(Unit) {
        viewModel.fetchCoupons()
    }

    val state by viewModel.uiState.collectAsState()

    Column(modifier = modifier.fillMaxSize()) {
        // Filtros (Tabs ou Chips)
        Row(Modifier
            .fillMaxWidth()
            .padding(8.dp), horizontalArrangement = Arrangement.SpaceEvenly) {
            FilterChip(
                selected = state.filter == CouponFilter.ACTIVE,
                onClick = { viewModel.applyFilter(CouponFilter.ACTIVE) },
                label = { Text("Ativos") }
            )
            FilterChip(
                selected = state.filter == CouponFilter.EXPIRED,
                onClick = { viewModel.applyFilter(CouponFilter.EXPIRED) },
                label = { Text("Expirados") }
            )
        }

        if (state.isLoading) {
            CircularProgressIndicator(Modifier.align(Alignment.CenterHorizontally))
        } else {
            LazyColumn {
                items(state.filteredCoupons) { coupon ->
                    val productName = state.productsNames[coupon.productId] ?: "Carregando..."
                    CouponItem(coupon, productName)
                }
            }
        }
    }
}

@Composable
fun CouponItem(coupon: CouponResponse, productName: String) {
    Card(modifier = Modifier
        .padding(8.dp)
        .fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Text(text = "Código: ${coupon.coupon}", style = MaterialTheme.typography.titleLarge)
            Text(text = "Expira em: ${coupon.expiresDate.formatted()}", color = Color.Gray)
            // Aqui você usaria o fetchProductById se precisasse do nome/imagem do produto
            Text(text = productName, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary)
        }
    }
}