package com.tuanha.adapter.entities

interface ViewItem {

    fun areItemsTheSame(): List<Any>

    fun getContentsCompare(): List<Pair<Any, String>> = listOf()
}