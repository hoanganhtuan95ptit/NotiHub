package com.tuanha.adapter.entities

import com.tuanha.view.Background

interface BackgroundViewItem {

    var background: Background?

    fun updateBackground(margin: Background) {
        this.background = margin
    }
}