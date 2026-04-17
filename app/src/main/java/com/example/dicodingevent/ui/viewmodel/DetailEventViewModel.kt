package com.example.dicodingevent.ui.viewmodel

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.dicodingevent.data.database.FavoriteEvent
import com.example.dicodingevent.data.repository.FavoriteEventRepository
import com.example.dicodingevent.data.response.DetailEventResponse
import com.example.dicodingevent.data.response.Event
import com.example.dicodingevent.data.retrofit.ApiConfig
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class DetailEventViewModel(application: Application) : AndroidViewModel(application) {

    private val _event = MutableLiveData<Event>()
    val event : LiveData<Event> = _event

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading : LiveData<Boolean> = _isLoading


//    test add favorite
    private val mFavoriteEventRepository = FavoriteEventRepository(getApplication())


//    try favorite
    companion object {
        private val TAG = "DetailEventViewModel"
        const val EVENT_ID = "event_id"

    }

    fun findDetailEvent(id: String) {
        _isLoading.value = true
        val client = ApiConfig.getApiSevice().getDetailEvent(id)
        client.enqueue(object  : Callback<DetailEventResponse> {
            override fun onResponse(
                call: Call<DetailEventResponse?>,
                response: Response<DetailEventResponse?>
            ) {
                _isLoading.value = false
                if (response.isSuccessful) {
                    response.body()?.let {
                        _event.value = it.event
                    }
                } else {
                    Log.e(TAG, "onFailure : ${response.message()}")
                }
            }

            override fun onFailure(call: Call<DetailEventResponse?>, t: Throwable) {
                _isLoading.value = false
                Log.d(TAG, "onFailure: ${t.message.toString()}")
            }
        })
    }

    fun getFavoriteEventById(id: Int) : LiveData<FavoriteEvent?> {
        return mFavoriteEventRepository.getFavoriteEventById(id)
    }

}