package com.mobileapplicationscw.mealprep.ui.components

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.os.Handler
import android.os.Looper
import android.util.LruCache
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.mobileapplicationscw.mealprep.data.network.HttpClient
import java.util.concurrent.Executors

private object ImageCache {
    private val cache = LruCache<String, Bitmap>(8 * 1024 * 1024) // ~8MB

    fun get(url: String): Bitmap? = cache.get(url)
    fun put(url: String, bitmap: Bitmap) {
        cache.put(url, bitmap)
    }
}

private val imageExecutor = Executors.newFixedThreadPool(2)
private val mainHandler = Handler(Looper.getMainLooper())

@Composable
fun NetworkImage(
    url: String?,
    contentDescription: String,
    size: Dp = 56.dp,
    modifier: Modifier = Modifier
) {
    if (url.isNullOrBlank()) {
        Box(modifier = modifier.size(size))
        return
    }

    val state: MutableState<Bitmap?> = remember(url) { mutableStateOf(ImageCache.get(url)) }
    val loading = remember(url) { mutableStateOf(state.value == null) }

    LaunchedEffect(url) {
        if (state.value != null) return@LaunchedEffect
        loading.value = true
        imageExecutor.execute {
            val bmp = runCatching {
                val bytes = HttpClient.getBytes(url)
                BitmapFactory.decodeByteArray(bytes, 0, bytes.size)
            }.getOrNull()

            if (bmp != null) {
                ImageCache.put(url, bmp)
            }
            mainHandler.post {
                state.value = bmp
                loading.value = false
            }
        }
    }

    if (state.value != null) {
        Image(
            bitmap = state.value!!.asImageBitmap(),
            contentDescription = contentDescription,
            modifier = modifier.size(size)
        )
    } else {
        Box(modifier = modifier.size(size), contentAlignment = Alignment.Center) {
            if (loading.value) {
                CircularProgressIndicator(strokeWidth = 2.dp)
            }
        }
    }
}
