package com.example.incivisme.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import org.maplibre.compose.camera.CameraPosition
import org.maplibre.compose.interaction.ClickResult
import org.maplibre.compose.interaction.MapInteractions
import org.maplibre.compose.map.MaplibreMap
import org.maplibre.compose.map.rememberMapState
import org.maplibre.compose.overlay.MapOverlay
import org.maplibre.compose.overlay.include
import org.maplibre.compose.style.BaseStyle
import org.maplibre.spatialk.geojson.Position

private const val ESTIL_MAPA = "https://tiles.openfreemap.org/styles/liberty"

@Composable
fun IncivismeMapScreen(
    viewModel: IncivismeViewModel,
    modifier: Modifier = Modifier
) {
    val centreInicial = Position(latitude = 39.4699, longitude = -0.3763)
    val mapState = rememberMapState(
        baseStyle = BaseStyle.Uri(ESTIL_MAPA),
        initialCameraPosition = CameraPosition(center = centreInicial, zoom = 14.0),
    )
    MaplibreMap(
        modifier = modifier.fillMaxSize(),
        state = mapState,
        interactions = MapInteractions {
            callbacks {
                longClick {
                    onEvent { event ->
                        event.position?.let { punt -> viewModel.seleccionarPunt(punt) }
                        ClickResult.Consume
                    }
                }
            }
        },

        ) {

        include(MapOverlay.Full)
        viewModel.coordenades?.let { punt ->
            Text("📍", Modifier.placedAt(punt, Alignment.BottomCenter))
        }

    }
}
