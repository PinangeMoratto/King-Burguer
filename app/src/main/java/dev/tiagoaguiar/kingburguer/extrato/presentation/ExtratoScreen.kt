package dev.tiagoaguiar.kingburguer.extrato.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import dev.tiagoaguiar.kingburguer.clube.presentation.ClubeViewModel
import dev.tiagoaguiar.kingburguer.clube.presentation.ExtratoTransaction
import dev.tiagoaguiar.kingburguer.clube.presentation.TransactionType
import dev.tiagoaguiar.kingburguer.compose.component.KingTextTitle
import java.text.SimpleDateFormat
import java.util.Locale

@Composable
fun ExtratoScreen(
    modifier: Modifier = Modifier,
    viewModel: ClubeViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()

    // Formatação de data
    val monthFormat = remember { SimpleDateFormat("MMMM/yyyy", Locale("pt", "BR")) }

    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
        ) {
            KingTextTitle(text = "Saldo de pontos: ${state.points}")

            Spacer(modifier = Modifier.height(24.dp))

            LazyColumn(
                modifier = Modifier.weight(1f)
            ) {
                // Agrupando transações por mês/ano
                val grouped = state.transactions.groupBy { monthFormat.format(it.date).replaceFirstChar { it.uppercase() } }

                grouped.forEach { (month, transactionsInMonth) ->
                    item {
                        MonthHeader(month)
                    }

                    items(transactionsInMonth) { transaction ->
                        TransactionItem(transaction)
                    }
                }
            }

            // Rodapé
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Confira seus vouchers resgatados",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "MEUS RESGATES",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Composable
fun MonthHeader(month: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        contentAlignment = Alignment.Center
    ) {
        Surface(
            color = MaterialTheme.colorScheme.surfaceVariant,
            shape = RoundedCornerShape(16.dp),
            shadowElevation = 2.dp
        ) {
            Text(
                text = month,
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 4.dp),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun TransactionItem(transaction: ExtratoTransaction) {
    val dateFormat = remember { SimpleDateFormat("EEE - dd/MM", Locale("pt", "BR")) }
    val isGain = transaction.type == TransactionType.GAIN
    val warningYellow = Color(0xFFFBC02D) // Amarelo para alertas

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
    ) {
        // Coluna da Linha do Tempo
        Box(
            modifier = Modifier.width(40.dp),
            contentAlignment = Alignment.TopCenter
        ) {
            // Linha Vertical
            Divider(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(2.dp),
                color = MaterialTheme.colorScheme.outlineVariant
            )

            // Ícone sobre a linha
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .background(MaterialTheme.colorScheme.background, RoundedCornerShape(4.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (isGain) Icons.Default.Star else Icons.Default.Warning,
                    contentDescription = null,
                    tint = if (isGain) MaterialTheme.colorScheme.primary else warningYellow,
                    modifier = Modifier.size(20.dp)
                )
            }
        }

        // Conteúdo da Transação
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(bottom = 24.dp, start = 8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = dateFormat.format(transaction.date).uppercase(),
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = transaction.description,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Bold,
                        color = if (isGain) Color(0xFF43A047) else MaterialTheme.colorScheme.onSurface
                    )
                }
                Text(
                    text = if (isGain) "+${transaction.points} pontos" else "${transaction.points} pontos",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    color = if (isGain) Color(0xFF43A047) else MaterialTheme.colorScheme.onSurface
                )
            }

            if (!isGain) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Fique atento nos pontos próximos a data de expiração.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
