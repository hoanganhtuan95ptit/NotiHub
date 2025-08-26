package com.tuanha.view

import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.core.view.updateLayoutParams

data class Size(
    val width: Int = ViewGroup.LayoutParams.WRAP_CONTENT,
    val height: Int = ViewGroup.LayoutParams.WRAP_CONTENT,
    val weight: Float = 0f
)

fun View.setSize(size: Size? = null) {

    size ?: return

    updateLayoutParams {
        width = size.width
        height = size.height

        if (this is LinearLayout.LayoutParams) {
            weight = size.weight
        }
    }
}