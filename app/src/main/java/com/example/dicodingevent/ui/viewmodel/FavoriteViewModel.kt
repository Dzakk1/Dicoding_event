package com.example.dicodingevent.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.dicodingevent.data.database.FavoriteEvent
import com.example.dicodingevent.data.repository.FavoriteEventRepository
import com.example.dicodingevent.data.response.ListEventsItem

class FavoriteViewModel(application: Application) : AndroidViewModel(application) {

    private val _isLoading  = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

//    try add favorite
    private val mFavoriteEventRepository : FavoriteEventRepository = FavoriteEventRepository(application)


    fun getAllfavoriteEvents(): LiveData<List<FavoriteEvent>> {
        _isLoading.value = true
        val result = mFavoriteEventRepository.getAllFavoriteEvents()
        _isLoading.value = false
        return result
    }



    companion object {
        private  val TAG = "FavoriteViewModel"
    }


}