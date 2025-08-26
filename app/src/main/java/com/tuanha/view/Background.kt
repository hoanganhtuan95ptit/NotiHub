package com.tuanha.view

import android.graphics.Color
import android.graphics.drawable.Drawable
import android.graphics.drawable.GradientDrawable
import android.view.View

interface Background {

    var drawable: Drawable?
}

data class RoundBackground(
    var backgroundColor: Int = Color.TRANSPARENT,

    val cornerRadius_TL: Int = 0,
    val cornerRadius_TR: Int = 0,
    val cornerRadius_BL: Int = 0,
    val cornerRadius_BR: Int = 0,

    val strokeWidth: Int = 0,
    val strokeColor: Int = Color.TRANSPARENT,
    val strokeDashGap: Int = 0,
    val strokeDashWidth: Int = 0
) : Background {

    override var drawable: Drawable? = null

    init {
        refresh()
    }

    fun refresh(): Background {

        drawable = GradientDrawable().apply {

            setColor(backgroundColor)

            this.shape = GradientDrawable.RECTANGLE

            // Gán corner
            this.cornerRadii = floatArrayOf(
                cornerRadius_TL.toFloat(), cornerRadius_TL.toFloat(),
                cornerRadius_TR.toFloat(), cornerRadius_TR.toFloat(),
                cornerRadius_BR.toFloat(), cornerRadius_BR.toFloat(),
                cornerRadius_BL.toFloat(), cornerRadius_BL.toFloat()
            )

            // Gán stroke nếu có
            if (strokeWidth > 0) {

                setStroke(strokeWidth, strokeColor, strokeDashWidth.toFloat(), strokeDashGap.toFloat())
            }
        }

        return this
    }
}

fun View.setBackground(background: Background?) {

    setBackground(background?.drawable)
}

fun Background(
    backgroundColor: Int = Color.TRANSPARENT,

    cornerRadius: Int = 0,

    strokeWidth: Int = 0,
    strokeColor: Int = Color.TRANSPARENT,
    strokeDashGap: Int = 0,
    strokeDashWidth: Int = 0
) = RoundBackground(
    backgroundColor = backgroundColor,

    cornerRadius_TL = cornerRadius,
    cornerRadius_TR = cornerRadius,
    cornerRadius_BL = cornerRadius,
    cornerRadius_BR = cornerRadius,

    strokeWidth = strokeWidth,
    strokeColor = strokeColor,
    strokeDashGap = strokeDashGap,
    strokeDashWidth = strokeDashWidth
)