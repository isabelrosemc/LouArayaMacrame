package com.example.applouaraya.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.applouaraya.viewmodel.ApiExternaViewModel

private val Terracota = Color(0xFFB85D38)
private val FondoLino = Color(0xFFFBF7F2)
private val ContenedorBeige = Color(0xFFF3ECE2)
private val TextoTierra = Color(0xFF2D231E)
private val TextoSecundario = Color(0xFF7A6E65)

@Composable
fun ApiExternaScreen(
    vm: ApiExternaViewModel = viewModel()
) {
    val estado by vm.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(FondoLino)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Inspiración y API Externa",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = TextoTierra
                )
                Text(
                    text = "Datos remotos independientes del catálogo y Room",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextoSecundario
                )
            }
            Button(
                onClick = { vm.cargarPosts() },
                colors = ButtonDefaults.buttonColors(containerColor = Terracota),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text("Actualizar", color = Color.White)
            }
        }

        if (estado.isLoading && estado.posts.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = Terracota)
            }
        }

        estado.errorMessage?.let { err ->
            Card(
                colors = CardDefaults.cardColors(containerColor = ContenedorBeige),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(err, color = Color(0xFFB3261E), style = MaterialTheme.typography.bodySmall)
                    Button(
                        onClick = { vm.cargarPosts() },
                        colors = ButtonDefaults.buttonColors(containerColor = Terracota),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text("Reintentar", color = Color.White)
                    }
                }
            }
        }

        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(estado.posts, key = { it.id }) { post ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = ContenedorBeige),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "#${post.id} · ${post.title}",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = TextoTierra
                        )
                        Text(
                            text = post.body,
                            style = MaterialTheme.typography.bodySmall,
                            color = TextoSecundario
                        )
                    }
                }
            }
        }
    }
}