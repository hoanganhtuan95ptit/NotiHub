package com.tuanha.notification.manager.ui

import android.Manifest
import android.annotation.SuppressLint
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.widget.SimpleAdapter
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat
import com.tuanha.notification.manager.R
import com.tuanha.notification.manager.data.dao.AppDatabase
import com.tuanha.notification.manager.data.dao.NotificationEntity
import com.tuanha.notification.manager.databinding.ActivityMainBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val requestPermissionLauncher = registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
        }

        @SuppressLint("NotificationPermission")
        binding.btnPushNotification.setOnClickListener {

            val channelId = "test_channel_id"
            val channelName = "Test Channel"

            val notificationManager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

            // Tạo channel nếu Android 8.0+
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                val channel = NotificationChannel(
                    channelId,
                    channelName,
                    NotificationManager.IMPORTANCE_HIGH
                )
                notificationManager.createNotificationChannel(channel)
            }

            val notification: Notification = NotificationCompat.Builder(this, channelId)
                .setContentTitle("Test Notification")
                .setContentText("Đây là thông báo thử")
                .setSubText("SubText của notification")
                .setTicker("Ticker text")
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setAutoCancel(true)
                .build()

            // id có thể dùng bất kỳ số nào
            notificationManager.notify(1001, notification)
        }

        binding.btnAcceptPermissionPushNotification.setOnClickListener {

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                when {
                    ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED -> {
                    }

                    else -> {
                        requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                    }
                }
            }
        }

        binding.btnAcceptPermissionListenerNotification.setOnClickListener {

            val intent = Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS)
            startActivity(intent)
        }

        CoroutineScope(Dispatchers.IO).launch {

            AppDatabase.notificationDao.getAll().collect { entities ->

                val mapList = convertNotificationsToMap(entities)

                runOnUiThread {
                    val from = arrayOf("text")
                    val to = intArrayOf(R.id.tvText)

                    val adapter = SimpleAdapter(
                        this@MainActivity,
                        mapList,
                        R.layout.item_simple,
                        from,
                        to
                    )
                    binding.listView.adapter = adapter
                }
            }
        }
    }

    fun convertNotificationsToMap(list: List<NotificationEntity>): List<Map<String, String>> {
        return list.map { notif ->
            mapOf(
                "text" to (notif.extras ?: "")
            )
        }
    }
}
