package dev.tiagoaguiar.kingburguer.profile.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import dev.tiagoaguiar.kingburguer.common.formatted
import dev.tiagoaguiar.kingburguer.profile.data.ProfileResponse
import dev.tiagoaguiar.kingburguer.compose.theme.KingBurguerTheme
import dev.tiagoaguiar.kingburguer.core.validation.Mask
import java.util.Date

@Composable
fun ProfileScreen(
    viewModel: ProfileViewModel = hiltViewModel(),
    modifier: Modifier,
    onLogoutClick: () -> Unit,
) {
    val state = viewModel.uiState.collectAsState().value
    ProfileScreen(modifier, state, onLogoutClick)
}

@Composable
fun ProfileScreen(
    modifier: Modifier = Modifier,
    state: ProfileUiState,
    onLogoutClick: () -> Unit = {}
) {
    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        when {
            state.isLoading -> {
                Box(contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }

            state.error != null -> {
                Box(contentAlignment = Alignment.Center) {
                    Text(state.error, color = MaterialTheme.colorScheme.primary)
                }
            }

            state.profile != null -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(20.dp)
                ) {
                    Text(
                        text = "Informações de cadastro",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "${state.profile.name}, abaixo estão todos os seus dados:",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Spacer(modifier = Modifier.height(32.dp))

                    ProfileItem(label = "Identificador", value = state.profile.id.toString())
                    ProfileItem(label = "Nome", value = state.profile.name)
                    ProfileItem(label = "E-mail", value = state.profile.email)
                    ProfileItem(
                        label = "CPF",
                        value = Mask("###.###.###-##", "", state.profile.document)
                    )
                    ProfileItem(label = "Nascimento", value = state.profile.birthday.formatted())

                    Spacer(modifier = Modifier.height(48.dp))

                    Text(
                        text = "Para sair do seu perfil, clique abaixo.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(
                                width = 1.dp,
                                color = Color(0xFFB71C1C),
                                shape = RoundedCornerShape(4.dp)
                            )
                            .clickable { onLogoutClick() }
                            .padding(vertical = 12.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "SAIR DA CONTA",
                            color = Color(0xFFB71C1C),
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    /*Text(
                        text = "Para excluir o seu perfil do aplicativo King Burguer, clique no botão abaixo.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "EXCLUIR MINHA CONTA",
                        color = Color(0xFFB71C1C),
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { /* Ação de excluir */ },
                        textAlign = TextAlign.Center
                    )*/
                    
                    Spacer(modifier = Modifier.height(24.dp))
                }
            }
        }
    }
}

@Composable
private fun ProfileItem(label: String, value: String) {
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = Color.Gray
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface,
            fontWeight = FontWeight.Medium
        )
        Divider(
            modifier = Modifier.padding(top = 8.dp),
            thickness = 0.5.dp,
            color = Color.LightGray
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun LightProfileScreenPreview() {
    KingBurguerTheme(dynamicColor = false, darkTheme = false) {
        val state = ProfileUiState(
            profile = ProfileResponse(
                123, "Samuel Pinange", "samuelmoratto14@gmail.com", "70875192122", Date()
            )
        )
        ProfileScreen(state = state)
    }
}
