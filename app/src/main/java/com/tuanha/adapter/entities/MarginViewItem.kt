package com.tuanha.adapter.entities

import com.tuanha.view.Margin

interface MarginViewItem {

    var margin: Margin?

    fun updateMargin(margin: Margin) {
        this.margin = margin
    }
}