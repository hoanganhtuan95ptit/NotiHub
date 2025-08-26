package com.tuanha.notification.manager

import android.os.Bundle
import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import android.util.Log
import com.simple.core.utils.extentions.toJson
import com.tuanha.notification.manager.data.dao.AppDatabase
import com.tuanha.notification.manager.data.dao.NotificationEntity
import com.tuanha.notification.manager.entities.NotificationMetadata
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.json.JSONObject

class NotificationListener : NotificationListenerService() {

    private val dao by lazy {
        AppDatabase.notificationDao
    }

    override fun onNotificationPosted(sbn: StatusBarNotification?) {

        Log.d("tuanha", "onNotificationPosted: ")

        sbn?.let {

            val n = it.notification
            val extras = n.extras

            val obj = NotificationMetadata(
                packageName = it.packageName,
                notifyId = it.id,
                tag = it.tag,
                postTime = it.postTime,
                isOngoing = it.isOngoing,
                importance = if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.N) {
                    n.priority // hoặc n.importance nếu muốn
                } else {
                    n.priority
                },
                channelId = if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                    n.channelId
                } else {
                    ""
                }, // lấy channelId

                title = extras.getString("android.title"),
                text = extras.getCharSequence("android.text")?.toString(),
                subText = extras.getCharSequence("android.subText")?.toString(),
                bigText = extras.getCharSequence("android.bigText")?.toString(),
                infoText = extras.getCharSequence("android.infoText")?.toString(),
                category = n.category,
                ticker = n.tickerText?.toString(),

                extrasJson = bundleToJson(extras)
            )

            val entity = NotificationEntity(
                id = "${obj.packageName}--${obj.channelId}--${obj.notifyId}",
                time = obj.postTime,
                extras = obj.toJson()
            )

            Log.d("NotificationListener", entity.toJson())

            CoroutineScope(Dispatchers.IO).launch {
                dao.insert(entity)
            }
        }
    }

    override fun onNotificationRemoved(sbn: StatusBarNotification?) {
        sbn?.let {
            Log.d("MyNotification", "Removed: ${it.packageName}")
        }
    }

    fun bundleToJson(bundle: Bundle): String {
        val json = JSONObject()
        for (key in bundle.keySet()) {
            try {
                val value = bundle.get(key)
                json.put(key, value?.toString() ?: "null")
            } catch (e: Exception) {
                json.put(key, "ERROR")
            }
        }
        return json.toString()
    }
}