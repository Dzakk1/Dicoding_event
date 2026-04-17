package com.example.dicodingevent.data.repository

import android.app.Application
import androidx.lifecycle.LiveData
import com.example.dicodingevent.data.database.EventDao
import com.example.dicodingevent.data.database.EventRoomDataBase
import com.example.dicodingevent.data.database.FavoriteEvent
import com.example.dicodingevent.data.response.Event
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

class FavoriteEventRepository(application: Application) {

    private val mEventDao : EventDao
    private val executorService : ExecutorService = Executors.newSingleThreadExecutor()

    init {
        val db = EventRoomDataBase.getDatabase(application)
        mEventDao = db.eventDao()
    }



//    debugging favorite event

    fun getAllFavoriteEvents(): LiveData<List<FavoriteEvent>> {
        return mEventDao.getAllFavoriteEvents()
    }

    fun insert(event : FavoriteEvent) {

        executorService.execute { mEventDao.insert(event) }
    }

    fun getFavoriteEventById(id : Int ) : LiveData<FavoriteEvent?> {
        return mEventDao.getFavoriteEventById(id)
    }

    fun deleteFavoriteEvent(event: FavoriteEvent) {
        executorService.execute { mEventDao.deleteFavoriteEvent(event) }

    }

}

