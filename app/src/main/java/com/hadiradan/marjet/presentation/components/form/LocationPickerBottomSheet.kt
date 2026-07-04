package com.hadiradan.marjet.presentation.components.form

import LocalStrings
import android.Manifest
import android.graphics.BitmapFactory
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Map
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.carto.styles.MarkerStyleBuilder
import com.carto.utils.BitmapUtils
import com.hadiradan.marjet.presentation.components.RtlPreview
import org.neshan.common.model.LatLng
import org.neshan.mapsdk.MapView
import org.neshan.mapsdk.model.Marker
import com.hadiradan.marjet.presentation.theme.AppTheme.colors


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LocationPickerBottomSheet(
    initialLat: Double = 35.6892,
    initialLng: Double = 51.3890,
    onConfirm: (lat: Double, lng: Double) -> Unit,
    onDismiss: () -> Unit,
    previewMode: Boolean = false
) {
    val strings = LocalStrings.current
    val context = LocalContext.current
    var selectedLatLng by remember { mutableStateOf(LatLng(initialLat, initialLng)) }
    var mapView by remember { mutableStateOf<MapView?>(null) }
    var currentMarker by remember { mutableStateOf<Marker?>(null) }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { /* handle if needed */ }

    LaunchedEffect(Unit) {
        if (!previewMode) {
            permissionLauncher.launch(
                arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                )
            )
        }
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {

            if (previewMode) {
                // جایگزین نقشه در حالت Preview
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(400.dp)
                        .background(colors.surfaceVariant),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Map,
                        contentDescription = "Map Preview",
                        modifier = Modifier.size(64.dp),
                        tint = colors.onSurfaceVariant
                    )
                }
            } else {
                AndroidView(
                    factory = { ctx ->
                        MapView(ctx).apply {
                            mapView = this
                            moveCamera(selectedLatLng, 0f)
                            setZoom(14f, 0f)
                            addMarkerAt(selectedLatLng)?.also { currentMarker = it }

                            setOnMapClickListener { latLng ->
                                selectedLatLng = latLng
                                currentMarker?.let { removeMarker(it) }
                                addMarkerAt(latLng)?.also { currentMarker = it }
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(400.dp)
                )
            }

            Text(
                text = "%.6f, %.6f".format(selectedLatLng.latitude, selectedLatLng.longitude),
                style = MaterialTheme.typography.bodySmall,
                color = colors.onSurface,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .padding(bottom = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = onDismiss,
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = colors.surface,
                        contentColor = colors.onErrorContainer
                    ),
                    border = BorderStroke(1.dp, colors.error)
                ) {
                    Text(strings.cancel)
                }

                OutlinedButton(
                    modifier = Modifier.weight(1f),
                    onClick = { onConfirm(selectedLatLng.latitude, selectedLatLng.longitude) },
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = colors.surface,
                        contentColor = colors.onPrimaryContainer
                    ),
                    border = BorderStroke(1.dp, colors.primary)
                ) {
                    Text(strings.confirmLocation)
                }
            }

        }
    }
}

private fun MapView.addMarkerAt(latLng: LatLng): Marker? {
    return try {
        val styleBuilder = MarkerStyleBuilder().apply {
            size = 30f
            bitmap = BitmapUtils.createBitmapFromAndroidBitmap(
                BitmapFactory.decodeResource(
                    resources,
                    org.neshan.mapsdk.R.drawable.ic_cluster_marker_blue
                )
            )
        }
        Marker(latLng, styleBuilder.buildStyle()).also { addMarker(it) }
    } catch (e: Exception) { null }
}

// --- Previews ---

@Preview(name = "LocationPickerBottomSheet", locale = "fa", showBackground = true)
@Composable
private fun LocationPickerBottomSheetPreview() {
    RtlPreview {
        LocationPickerBottomSheet(
            initialLat = 35.6892,
            initialLng = 51.3890,
            onConfirm = { _, _ -> },
            onDismiss = {},
            previewMode = true
        )
    }
}
