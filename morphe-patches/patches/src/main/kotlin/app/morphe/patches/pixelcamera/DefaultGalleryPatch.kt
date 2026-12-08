package app.morphe.patches.pixelcamera

import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patches.pixelcamera.PixelCameraPatchUtils
import android.content.Intent

val DefaultGalleryPatch = bytecodePatch(
    name = "Default Gallery Viewer on Preview",
    description = "When previewing a photo in the gallery, use the default mobile gallery/third-party viewer instead of hardcoding Google Photos. Falls back to Android's default intent resolver when Google Photos is not installed or no explicit gallery preference is set.",
    default = true
) {
    extendWith("TomteInitHelper.dex")

    compatibleWith(
        "com.google.android.GoogleCamera" to setOf("11.1.040.982810059.19")
    )
    execute {
        // Hook gallery review intent factory methods (hpq.cD in 11.0, hwb.w in 11.1)
        // and modify the intent to use default gallery resolver instead of Google Photos
        mutableClassDefByOrNull("Lhpq;")?.let { clazz ->
            PixelCameraPatchUtils.hookGalleryReviewIntent(clazz)
        }
        mutableClassDefByOrNull("Lhwb;")?.let { clazz ->
            PixelCameraPatchUtils.hookGalleryReviewIntent(clazz)
        }
    }
}