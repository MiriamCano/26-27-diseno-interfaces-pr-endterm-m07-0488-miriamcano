package es.lasalle.showstream.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import es.lasalle.showstream.presentation.ShowViewModel
import kotlinx.coroutines.launch
import androidx.compose.foundation.clickable
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics

/**
 * Pantalla principal que muestra el catálogo de series.
 */
@Composable
fun ShowListScreen(
    onLogout: () -> Unit,
    onShowClick: (Int) -> Unit,
    showViewModel: ShowViewModel = viewModel()
) {
    val uiState by showViewModel.uiState.collectAsState()
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        // Cabecera con el botón de cerrar sesión.
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.End
        ) {
            Button(
                onClick = {
                    scope.launch {
                        showViewModel.clearLocalShows()
                        onLogout()
                    }
                }
            ) {
                Text(text = "Cerrar sesión")
            }
        }

        // Indicador de carga.
        if (uiState.isLoading && uiState.shows.isEmpty()) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .semantics {
                        liveRegion = LiveRegionMode.Polite
                    },
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                CircularProgressIndicator()
                Text(
                    text = "Cargando series...",
                    modifier = Modifier.padding(top = 12.dp)
                )
            }

            // Estado de error.
        } else if (uiState.errorMessage != null && uiState.shows.isEmpty()) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .semantics {
                        liveRegion = LiveRegionMode.Polite
                    },
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(text = uiState.errorMessage ?: "Error al cargar las series.")

                Button(
                    onClick = { showViewModel.refreshShows() },
                    modifier = Modifier.padding(top = 16.dp)
                ) {
                    Text(text = "Reintentar")
                }
            }

        } else {

            // Lista desplazable de series.
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                items(uiState.shows) { show ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                onShowClick(show.id)
                            }
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        if (show.imageUrl != null) {
                            AsyncImage(
                                model = show.imageUrl,
                                contentDescription = "Póster de la serie ${show.name}",
                                modifier = Modifier
                                    .width(90.dp)
                                    .height(120.dp),
                                contentScale = ContentScale.Crop
                            )
                        } else {
                            Box(
                                modifier = Modifier
                                    .width(90.dp)
                                    .height(120.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(text = "Sin imagen")
                            }
                        }

                        Text(
                            text = show.name,
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                }
            }
        }
    }
}