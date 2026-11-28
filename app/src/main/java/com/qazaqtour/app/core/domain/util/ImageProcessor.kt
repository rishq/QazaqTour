package com.qazaqtour.app.core.domain.util

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Matrix
import android.net.Uri
import androidx.exifinterface.media.ExifInterface
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream

object ImageProcessor {

    suspend fun processAvatar(context: Context, sourceUri: Uri): File? = withContext(Dispatchers.IO) {
        runCatching {
            val processedDir = File(context.cacheDir, "processed_images").apply { mkdirs() }
            val bitmap = decodeSampledBitmap(
                context, sourceUri, 512, 512, preferRgb565 = true
            ) ?: return@withContext null
            val rotated = applyExifRotation(context, sourceUri, bitmap)
            val square = cropToSquare(rotated)
            val scaled = Bitmap.createScaledBitmap(square, 512, 512, true)
            // The steps may hand back their input unchanged; never recycle the one being saved.
            setOf(bitmap, rotated, square).filter { it !== scaled }.forEach { it.recycle() }

            val avatarFile = File.createTempFile("avatar_", ".jpg", processedDir)
            FileOutputStream(avatarFile).use { out ->
                scaled.compress(Bitmap.CompressFormat.JPEG, 88, out)
            }
            scaled.recycle()
            avatarFile
        }.getOrNull()
    }

    suspend fun processPhoto(context: Context, sourceUri: Uri): File? = withContext(Dispatchers.IO) {
        runCatching {
            val processedDir = File(context.cacheDir, "processed_images").apply { mkdirs() }
            val bitmap = decodeSampledBitmap(context, sourceUri, 1600, 1600) ?: return@withContext null
            val rotated = applyExifRotation(context, sourceUri, bitmap)

            val maxDim = maxOf(rotated.width, rotated.height)
            val finalBitmap = if (maxDim > 1600) {
                val scale = 1600f / maxDim
                val w = (rotated.width * scale).toInt()
                val h = (rotated.height * scale).toInt()
                val sc = Bitmap.createScaledBitmap(rotated, w, h, true)
                if (rotated != bitmap) rotated.recycle()
                sc
            } else {
                rotated
            }
            if (bitmap != finalBitmap && bitmap != rotated) bitmap.recycle()

            val photoFile = File.createTempFile("photo_", ".jpg", processedDir)
            FileOutputStream(photoFile).use { out ->
                finalBitmap.compress(Bitmap.CompressFormat.JPEG, 85, out)
            }
            finalBitmap.recycle()
            photoFile
        }.getOrNull()
    }

    private fun decodeSampledBitmap(
        context: Context,
        uri: Uri,
        reqWidth: Int,
        reqHeight: Int,
        preferRgb565: Boolean = false
    ): Bitmap? {
        val options = BitmapFactory.Options().apply {
            inJustDecodeBounds = true
            if (preferRgb565) inPreferredConfig = Bitmap.Config.RGB_565
        }
        // A bounds-only decode always returns null, so only a missing stream is a failure.
        val boundsStream = context.contentResolver.openInputStream(uri) ?: return null
        boundsStream.use { BitmapFactory.decodeStream(it, null, options) }
        if (options.outWidth <= 0 || options.outHeight <= 0) return null

        options.inSampleSize = calculateInSampleSize(options, reqWidth, reqHeight)
        options.inJustDecodeBounds = false
        return context.contentResolver.openInputStream(uri)?.use {
            BitmapFactory.decodeStream(it, null, options)
        }
    }

    private fun calculateInSampleSize(options: BitmapFactory.Options, reqWidth: Int, reqHeight: Int): Int {
        val (height: Int, width: Int) = options.outHeight to options.outWidth
        var inSampleSize = 1
        if (height > reqHeight || width > reqWidth) {
            val halfHeight: Int = height / 2
            val halfWidth: Int = width / 2
            while (halfHeight / inSampleSize >= reqHeight && halfWidth / inSampleSize >= reqWidth) {
                inSampleSize *= 2
            }
        }
        return inSampleSize
    }

    private fun applyExifRotation(context: Context, uri: Uri, bitmap: Bitmap): Bitmap {
        val orientation = runCatching {
            context.contentResolver.openInputStream(uri)?.use { input ->
                val exif = ExifInterface(input)
                exif.getAttributeInt(ExifInterface.TAG_ORIENTATION, ExifInterface.ORIENTATION_NORMAL)
            }
        }.getOrNull() ?: ExifInterface.ORIENTATION_NORMAL

        val rotationDegrees = when (orientation) {
            ExifInterface.ORIENTATION_ROTATE_90 -> 90f
            ExifInterface.ORIENTATION_ROTATE_180 -> 180f
            ExifInterface.ORIENTATION_ROTATE_270 -> 270f
            else -> 0f
        }

        if (rotationDegrees == 0f) return bitmap

        val matrix = Matrix().apply { postRotate(rotationDegrees) }
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.width, bitmap.height, matrix, true)
    }

    private fun cropToSquare(bitmap: Bitmap): Bitmap {
        val width = bitmap.width
        val height = bitmap.height
        val minDim = minOf(width, height)
        val xOffset = (width - minDim) / 2
        val yOffset = (height - minDim) / 2
        return Bitmap.createBitmap(bitmap, xOffset, yOffset, minDim, minDim)
    }
}
