package com.tuanha.adapter.entities

import com.tuanha.view.Padding

interface PaddingViewItem {

    var padding: Padding?

    fun updatePadding(margin: Padding) {
        this.padding = margin
    }
}