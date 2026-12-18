package com.chs.yoursplash.presentation.base

import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.toComposeImageBitmap
import org.jetbrains.skia.ColorAlphaType
import org.jetbrains.skia.ColorType
import org.jetbrains.skia.Image
import org.jetbrains.skia.ImageInfo

internal actual fun createImageBitmap(pixels: IntArray, width: Int, height: Int): ImageBitmap {
    // ARGB Int -> RGBA bytes (alpha is always 0xFF, so premul == unpremul)
    val bytes = ByteArray(pixels.size * 4)
    for (i in pixels.indices) {
        val c = pixels[i]
        val o = i * 4
        bytes[o] = (c shr 16).toByte()
        bytes[o + 1] = (c shr 8).toByte()
        bytes[o + 2] = c.toByte()
        bytes[o + 3] = (c ushr 24).toByte()
    }
    val info = ImageInfo(width, height, ColorType.RGBA_8888, ColorAlphaType.PREMUL)
    return Image.makeRaster(info, bytes, width * 4).toComposeImageBitmap()
}
