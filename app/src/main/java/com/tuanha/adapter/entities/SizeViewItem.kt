package com.tuanha.adapter.entities

import com.tuanha.view.Size

interface SizeViewItem {

    var size: Size?

    fun updateSize(size: Size) {
        this.size = size
    }
}