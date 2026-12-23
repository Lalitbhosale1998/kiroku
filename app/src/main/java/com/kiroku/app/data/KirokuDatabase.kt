package com.kiroku.app.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [MediaEntryEntity::class],
    version = 1,
    exportSchema = false
)
abstract class KirokuDatabase : RoomDatabase() {

    abstract fun mediaDao(): MediaDao

    companion object {
        @Volatile
        private var INSTANCE: KirokuDatabase? = null

        fun getInstance(context: Context): KirokuDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    KirokuDatabase::class.java,
                    "kiroku_media.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
