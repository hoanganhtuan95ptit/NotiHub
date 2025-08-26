package com.tuanha.notification.manager.entities

data class NotificationMetadata(

    // Thông tin hệ thống
    val packageName: String,
    val notifyId: Int,
    val tag: String?,
    val postTime: Long,
    val isOngoing: Boolean,
    val importance: Int,
    val channelId: String?, // thêm channelId

    // Thông tin hiển thị chính
    val title: String?,
    val text: String?,
    val subText: String?,
    val bigText: String?,
    val infoText: String?,
    val category: String?,
    val ticker: String?,

    // Toàn bộ extras dưới dạng JSON
    val extrasJson: String
)
