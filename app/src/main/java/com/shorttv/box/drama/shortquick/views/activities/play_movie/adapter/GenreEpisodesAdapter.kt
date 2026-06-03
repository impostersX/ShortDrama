package com.shorttv.box.drama.shortquick.views.activities.play_movie.adapter

import androidx.databinding.ViewDataBinding
import com.module.core_api_storage.model_ui.DramaGenresUIModel
import com.shorttv.box.drama.shortquick.R
import com.shorttv.box.drama.shortquick.databinding.ItemGenreEpisodesBinding
import com.shorttv.box.drama.shortquick.views.bases.BaseRecyclerView

class GenreEpisodesAdapter() : BaseRecyclerView<DramaGenresUIModel>() {
    override fun getItemLayout(): Int = R.layout.item_genre_episodes

    override fun submitData(newData: List<DramaGenresUIModel>) {
        list.clear()
        list.addAll(newData)
        notifyDataSetChanged()
    }

    override fun setData(
        binding: ViewDataBinding,
        item: DramaGenresUIModel,
        layoutPosition: Int
    ) {
        if (binding is ItemGenreEpisodesBinding) {
            binding.tvTitle.text = item.genresName
        }
    }
}