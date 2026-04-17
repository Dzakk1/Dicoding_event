package com.example.dicodingevent.ui.activity

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.text.Html
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.text.HtmlCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.bumptech.glide.Glide
import com.example.dicodingevent.R
import com.example.dicodingevent.data.database.FavoriteEvent
import com.example.dicodingevent.data.repository.FavoriteEventRepository
import com.example.dicodingevent.data.response.Event
import com.example.dicodingevent.databinding.ActivityDetailEventBinding
import com.example.dicodingevent.ui.viewmodel.DetailEventViewModel

class DetailEventActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailEventBinding
    private lateinit var viewModel: DetailEventViewModel


//    test add favorite
    private lateinit var mFavoriteEventRepository : FavoriteEventRepository


    private var currentEvent : Event ?= null

    fun insert(favoriteEvent: FavoriteEvent) {
        mFavoriteEventRepository.insert(favoriteEvent)
    }

    companion object {
        const val EVENT_ID = "event_id"
        //        try add favorite
        const val EXTRA_FAVORITE = "extra_favorite"
        const val ALERT_DIALOG_CLOSE = 10
        const val ALERT_DIALOG_DELETE = 20
    }

    //    try add favorite
    private var isEdit = false
    private var favorite: FavoriteEvent ?= null

//    variabel favorite
    private var isFavorite = false
    private var currentFavorite : FavoriteEvent ?= null



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()


        binding = ActivityDetailEventBinding.inflate(layoutInflater)
        setContentView(binding.root)

//        try add favevent
        mFavoriteEventRepository = FavoriteEventRepository(application)

        viewModel = ViewModelProvider(this)[DetailEventViewModel::class.java]

        val eventId = intent.getIntExtra(EVENT_ID, 0)

        viewModel.findDetailEvent(eventId.toString())

        viewModel.isLoading.observe(this) { isLoading ->
            showLoading(isLoading)
        }


//        check favorite
        viewModel.getFavoriteEventById(eventId).observe(this) { favorite ->
            if (favorite != null) {
                binding.btnAddFavorite.setIconResource(R.drawable.fill_favorite_24px)
            } else {
                binding.btnAddFavorite.setIconResource(R.drawable.favorite_24px)
            }
        }

//        try add favorite events
        favorite = intent.getParcelableExtra(EXTRA_FAVORITE)
        if (favorite != null) {
            isEdit = true
        } else {
            favorite = FavoriteEvent()
        }

        val actionBarTitle : String
        val btnTitle : String

        if (isEdit) {
            actionBarTitle = "Edit Favorite"
            btnTitle = "Update"

            if (favorite != null) {
                favorite?.let { favoriteEvent ->
                    binding.eventName.text = favoriteEvent.name
                }
            }
        } else  {
            actionBarTitle = "add favorite"
            btnTitle = "save"
        }

        supportActionBar?.title = actionBarTitle
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.regrisButton.text = btnTitle


        viewModel.event.observe(this) {event ->

//            debuggin favorite
            currentEvent = event

            showLoading(false)

            binding.eventName.text = event.name
            binding.ownerName.text = event.ownerName
            binding.beginStart.text =event.beginTime
            binding.quota.text = (event.quota - event.registrants).toString()

            binding.eventDescription.text = Html.fromHtml(
                event.description.toString(),
                HtmlCompat.FROM_HTML_MODE_LEGACY
            )

            binding.regrisButton.setOnClickListener {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(event.link))
                startActivity(intent)
            }

            Glide.with(this)
                .load(event.imageLogo)
                .into(binding.imgEvent)

        }


//        debbug 2
        viewModel.getFavoriteEventById(eventId).observe(this) { favoriteEvent ->
            if (favoriteEvent != null) {
                isFavorite = true
                currentFavorite = favoriteEvent
                binding.btnAddFavorite.setIconResource(R.drawable.fill_favorite_24px)
            } else {
                isFavorite = false
                currentFavorite = null
                binding.btnAddFavorite.setIconResource(R.drawable.favorite_24px)
            }
        }


        binding.btnAddFavorite.setOnClickListener {

            val event = currentEvent ?: return@setOnClickListener

            if (!isFavorite) {
                val newFavoriteEvent = FavoriteEvent(
                    id = event.id,
                    name = event.name,
                    mediaCover = event.mediaCover,
                )

                mFavoriteEventRepository.insert(newFavoriteEvent)
                showToast("Berhasil menambahkan favorite")
            } else {
                currentFavorite?.let {
                    currentFavorite?.let {
                        mFavoriteEventRepository.deleteFavoriteEvent(it)
                        showToast("Berhasil menghapus favorite")
                    }
                }

            }
            
        }

    }

    private fun showLoading(isLoading : Boolean) {
        if (isLoading) {
            binding.progressBar.visibility = View.VISIBLE
        } else  {
            binding.progressBar.visibility = View.GONE
        }
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}