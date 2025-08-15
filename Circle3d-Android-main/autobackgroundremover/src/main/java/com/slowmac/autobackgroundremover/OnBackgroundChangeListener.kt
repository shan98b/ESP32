package com.slowmac.autobackgroundremover

import android.graphics.Bitmap

interface OnBackgroundChangeListener {

    fun onSuccess(bitmap: Bitmap)

    fun onFailed(exception: OutOfMemoryError)
    fun onFailed(exception: Exception)

}