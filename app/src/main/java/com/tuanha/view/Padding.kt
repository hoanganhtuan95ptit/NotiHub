package com.tuanha.view

import android.view.View
import androidx.core.view.updatePadding

data class Padding(
    val top: Int = 0,
    val bottom: Int = 0,
    val left: Int = 0,
    val right: Int = 0
)

fun Padding(
    padding: Int = 0
) = Padding(
    top = padding,
    bottom = padding,
    left = padding,
    right = padding
)

fun Padding(
    paddingVertical: Int = 0,
    paddingHorizontal: Int = 0
) = Padding(
    top = paddingVertical,
    bottom = paddingVertical,
    left = paddingHorizontal,
    right = paddingHorizontal
)

fun View.setPadding(padding: Padding? = null) {

    padding ?: return

    updatePadding(
        left = padding.left,
        top = padding.top,
        right = padding.right,
        bottom = padding.bottom
    )
}