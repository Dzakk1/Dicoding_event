package com.example.dicodingevent.ui.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.VIEW_MODEL_STORE_OWNER_KEY
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.dicodingevent.R
import com.example.dicodingevent.data.database.FavoriteEvent
import com.example.dicodingevent.data.response.ListEventsItem
import com.example.dicodingevent.databinding.FragmentFavoriteBinding
import com.example.dicodingevent.ui.adapter.EventAdapter
import com.example.dicodingevent.ui.adapter.FavoriteAdapter
import com.example.dicodingevent.ui.viewmodel.FavoriteViewModel


class FavoriteFragment : Fragment() {

    private var _binding  : FragmentFavoriteBinding ?= null
    private val binding get() = _binding!!


//    debugging favorite
    private val favoriteViewModel: FavoriteViewModel by activityViewModels {
        ViewModelProvider.AndroidViewModelFactory.getInstance(requireActivity().application)
    }
    private lateinit var adapter: FavoriteAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentFavoriteBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val layoutManager = LinearLayoutManager(requireContext())

//        debugging favorite event
        adapter = FavoriteAdapter()
        binding.rvEvents.layoutManager = layoutManager
        binding.rvEvents.adapter = adapter

        val itemDecoration = DividerItemDecoration(requireContext(), layoutManager.orientation)
        binding.rvEvents.addItemDecoration(itemDecoration)



        favoriteViewModel.getAllfavoriteEvents().observe(viewLifecycleOwner) { favoriteEvents ->

            showLoading(false)

            if (favoriteEvents.isEmpty()) {

                binding.tvEmptyFavorite.visibility = View.VISIBLE
                binding.rvEvents.visibility = View.GONE
            } else {
                binding.tvEmptyFavorite.visibility = View.GONE
                binding.rvEvents.visibility = View.VISIBLE
                adapter.submitList(favoriteEvents)
            }


        }

    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }


    private fun showLoading(isShowLoading : Boolean) {
        if (isShowLoading) {
            binding.progressBar.visibility = View.VISIBLE
        } else {
            binding.progressBar.visibility = View.GONE
        }
    }

}