package com.tuanha.view

import android.view.View
import android.view.ViewGroup
import androidx.annotation.Px
import androidx.core.view.marginBottom
import androidx.core.view.marginLeft
import androidx.core.view.marginRight
import androidx.core.view.marginTop

data class Margin(
    val top: Int = 0,
    val bottom: Int = 0,
    val left: Int = 0,
    val right: Int = 0
)

fun Margin(
    margin: Int = 0
) = Margin(
    top = margin,
    bottom = margin,
    left = margin,
    right = margin
)

fun Margin(
    marginVertical: Int = 0,
    marginHorizontal: Int = 0
) = Margin(
    top = marginVertical,
    bottom = marginVertical,
    left = marginHorizontal,
    right = marginHorizontal
)

fun View.setMargin(margin: Margin? = null) {

    margin ?: return

    updateMargin(
        left = margin.left,
        top = margin.top,
        right = margin.right,
        bottom = margin.bottom
    )
}

internal fun View.updateMargin(@Px left: Int = marginLeft, @Px top: Int = marginTop, @Px right: Int = marginRight, @Px bottom: Int = marginBottom) {

    var update = false
    val layoutParams = layoutParams as? ViewGroup.MarginLayoutParams ?: return

    if (layoutParams.leftMargin != left) {
        update = true
        layoutParams.leftMargin = left
    }

    if (layoutParams.topMargin != top) {
        update = true
        layoutParams.topMargin = top
    }

    if (layoutParams.rightMargin != right) {
        update = true
        layoutParams.rightMargin = right
    }

    if (layoutParams.bottomMargin != bottom) {
        update = true
        layoutParams.bottomMargin = bottom
    }

    if (update) {
        this.layoutParams = layoutParams
    }
}