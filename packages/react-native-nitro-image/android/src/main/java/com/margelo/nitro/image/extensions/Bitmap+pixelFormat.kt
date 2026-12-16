package com.margelo.nitro.image.extensions

import android.graphics.Bitmap
import android.hardware.HardwareBuffer
import android.os.Build
import com.margelo.nitro.image.PixelFormat

val Bitmap.pixelFormat: PixelFormat
    get() {
        when (config) {
            Bitmap.Config.ARGB_8888 -> {
                // Android exposes ARGB_8888 bitmap memory as RGBA bytes.
                // copyPixelsToBuffer copies those bytes verbatim.
                return PixelFormat.RGBA
            }
            Bitmap.Config.HARDWARE -> {
                // Hardware Buffer is either RGBA or RGBX
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                    when (hardwareBuffer.format) {
                        HardwareBuffer.RGBA_8888 -> return PixelFormat.RGBA
                        HardwareBuffer.RGBX_8888 -> return PixelFormat.RGBX
                        HardwareBuffer.RGB_888 -> return PixelFormat.RGB
                    }
                }
                return PixelFormat.UNKNOWN
            }
            else -> return PixelFormat.UNKNOWN
        }
    }
