package com.example.signify.Funtionalties

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.media.Image
import androidx.compose.ui.graphics.ImageBitmap
import java.net.URL

fun dowloadimage(url :URL):Bitmap {
    return BitmapFactory.decodeStream(url.openStream())
}