package es.lasalle.showstream.ui.screens

import android.content.Intent
import android.net.Uri
import android.text.Html
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import es.lasalle.showstream.presentation.ShowDetailViewModel
import androidx.compose.foundation.layout.Box
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics

/**
 * Muestra toda la información disponible de una serie.
 *
 * @param showId Identificador de la serie seleccionada.
 * @param onBack Acción para volver al catálogo.
 */
@Composable
fun ShowDetailScreen(
    showId: Int,
    onBack: () -> Unit,
    showDetailViewModel: ShowDetailViewModel = viewModel()
) {
    val show by showDetailViewModel.show.collectAsState()
    val context = LocalContext.current

    LaunchedEffect(showId) {
        showDetailViewModel.loadShow(showId)
    }

    if (show == null) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .semantics {
                    liveRegion = LiveRegionMode.Polite
                },
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            CircularProgressIndicator()

            Text(
                text = "Cargando información...",
                modifier = Modifier.padding(top = 12.dp)
            )
        }
    } else {
        val series = show!!

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            Button(onClick = onBack) {
                Text(text = "Volver")
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (series.imageUrl != null) {
                AsyncImage(
                    model = series.imageUrl,
                    contentDescription = "Imagen de la serie ${series.name}",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(280.dp),
                    contentScale = ContentScale.Fit
                )
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(280.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "Imagen no disponible")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = series.name,
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(text = "Géneros: ${series.genres.ifBlank { "No disponible" }}")
            Text(text = "Estreno: ${series.premiered ?: "No disponible"}")
            Text(text = "Valoración: ${series.rating ?: "No disponible"}")
            Text(text = "Estado: ${series.status ?: "No disponible"}")

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Sinopsis",
                style = MaterialTheme.typography.titleLarge
            )

            val summaryText = series.summary?.let {
                Html.fromHtml(it, Html.FROM_HTML_MODE_COMPACT).toString()
            } ?: "Sinopsis no disponible"

            Text(
                text = summaryText,
                modifier = Modifier.padding(top = 8.dp)
            )

            if (!series.officialSite.isNullOrBlank()) {
                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {
                        val intent = Intent(
                            Intent.ACTION_VIEW,
                            Uri.parse(series.officialSite)
                        )
                        context.startActivity(intent)
                    }
                ) {
                    Text(text = "Más info (sitio oficial)")
                }
            }
        }
    }
}