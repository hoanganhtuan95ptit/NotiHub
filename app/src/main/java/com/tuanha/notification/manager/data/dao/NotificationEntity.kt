package com.tuanha.notification.manager.data.dao

import androidx.annotation.Keep
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import com.tuanha.notification.manager.App
import kotlinx.coroutines.flow.Flow

private const val TABLE_NAME = "notifications"

@Dao
interface NotificationDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(notification: NotificationEntity)

    @Query("SELECT * FROM notifications ORDER BY time DESC")
    fun getAll(): Flow<List<NotificationEntity>>
}

@Keep
@Entity(
    tableName = TABLE_NAME,
    primaryKeys = ["id"]
)
data class NotificationEntity(
    val id: String = "",
    val time: Long,
    val extras: String
)

@Database(entities = [NotificationEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {

    abstract fun notificationDao(): NotificationDao

    companion object {

        val notificationDao by lazy {
            Room.databaseBuilder(App.share, AppDatabase::class.java, "notifications_db").build().notificationDao()
        }
    }
}