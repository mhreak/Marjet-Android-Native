package com.hadiradan.marjet.presentation.components.form

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import coil.compose.AsyncImage

@Composable
fun MapPreview(lat: Double, lng: Double, modifier: Modifier = Modifier) {
    val url = buildStaticMapUrl(lat, lng)
    Log.d("MapPreview", "URL: $url")
    AsyncImage(
        model = url,
        contentDescription = null,
        modifier = modifier,
        contentScale = ContentScale.Crop
    )
}

private fun buildStaticMapUrl(lat: Double, lng: Double): String {
    val apiKey = "service.9241efb379bc458aa67e6bacd809c4a6"
    val markerToken = "54133.um6BuaIli"
    return "https://api.neshan.org/v5/static" +
            "?key=$apiKey" +
            "&style=light" +
            "&zoom=17" +
            "&width=1300" +
            "&height=1200" +
            "&latitude=$lat" +
            "&longitude=$lng" +
            "&marker=$markerToken"
}
