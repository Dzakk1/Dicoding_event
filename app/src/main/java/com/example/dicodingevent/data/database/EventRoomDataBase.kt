package com.example.dicodingevent.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlin.concurrent.Volatile

@Database(entities = [FavoriteEvent::class], version = 4)

abstract class EventRoomDataBase : RoomDatabase() {

    abstract  fun eventDao() : EventDao

    companion object {

        @Volatile
        private var INSTANCE : EventRoomDataBase ?= null

        @JvmStatic
        fun getDatabase(context: Context) : EventRoomDataBase {
            if (INSTANCE == null) {
                synchronized(EventRoomDataBase::class.java) {
                    INSTANCE = Room.databaseBuilder(context.applicationContext,
                        EventRoomDataBase::class.java, "event_database").fallbackToDestructiveMigration().build()
                }
            }

            return INSTANCE as EventRoomDataBase
        }
    }


}