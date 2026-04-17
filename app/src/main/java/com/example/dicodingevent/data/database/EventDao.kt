package com.example.dicodingevent.data.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface EventDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    fun insert(favoriteEvent: FavoriteEvent)


//    fav PK event
    @Query("Select * FROM FavoriteEvent WHERE id = :id")
    fun getFavoriteEventById(id: Int): LiveData<FavoriteEvent?>

    @Query("SELECT * FROM FavoriteEvent")
    fun getAllFavoriteEvents(): LiveData<List<FavoriteEvent>>

    @Delete
    fun deleteFavoriteEvent(event: FavoriteEvent)

}