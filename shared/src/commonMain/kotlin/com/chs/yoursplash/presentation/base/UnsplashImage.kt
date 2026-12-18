package com.chs.yoursplash.presentation.base

import coil3.ImageLoader
import coil3.PlatformContext
import coil3.map.Mapper
import coil3.request.Options
import com.chs.yoursplash.domain.model.LoadQuality

data class UnsplashImage(
    val rawUrl: String,
    val loadQuality: LoadQuality = LoadQuality.Thumb
)

expect fun PlatformContext.screenWidthPx(): Int

class UnsplashImageMapper : Mapper<UnsplashImage, String> {
    override fun map(data: UnsplashImage, options: Options): String {
        val screenWidthPx = options.context.screenWidthPx()
//        val width = options.size.width.pxOrElse { screenWidthPx }
//        val bucketWidth = ((width + WIDTH_STEP - 1) / WIDTH_STEP) * WIDTH_STEP
        val separator = if ('?' in data.rawUrl) '&' else '?'
        println(screenWidthPx)
        return when (data.loadQuality) {
            LoadQuality.Raw -> data.rawUrl
            LoadQuality.Full -> "${data.rawUrl}${separator}q=85"
            LoadQuality.Regular -> "${data.rawUrl}${separator}q=80&w=$screenWidthPx"
            LoadQuality.Small -> "${data.rawUrl}${separator}q=80&w=${screenWidthPx / 4}"
            LoadQuality.Thumb -> "${data.rawUrl}${separator}q=80&w=${screenWidthPx / 8}"
        }
//        return "${data.rawUrl}${separator}w=$bucketWidth&q=80&fm=jpg&fit=max"
    }
}

fun newImageLoader(context: PlatformContext): ImageLoader {
    return ImageLoader.Builder(context)
        .components { add(UnsplashImageMapper()) }
        .build()
}
