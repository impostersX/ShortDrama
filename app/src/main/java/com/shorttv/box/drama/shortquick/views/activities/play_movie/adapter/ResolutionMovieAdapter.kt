package com.shorttv.box.drama.shortquick.views.activities.play_movie.adapter

import androidx.databinding.ViewDataBinding
import com.shorttv.box.drama.shortquick.R
import com.shorttv.box.drama.shortquick.data.models.ResolutionMovieModel
import com.shorttv.box.drama.shortquick.databinding.ItemResolutionMovieBinding
import com.shorttv.box.drama.shortquick.views.bases.BaseRecyclerView
import com.shorttv.box.drama.shortquick.views.bases.ext.goneView

class ResolutionMovieAdapter(
    val onClickItem: (ResolutionMovieModel) -> Unit
) : BaseRecyclerView<ResolutionMovieModel>() {
    private var currentSelected = 0

    override fun getItemLayout(): Int = R.layout.item_resolution_movie

    fun submitListData(newData: List<ResolutionMovieModel>, newSelected: Int) {
        currentSelected = newSelected
        list.clear()
        list.addAll(newData)
        notifyDataSetChanged()
    }

    override fun submitData(newData: List<ResolutionMovieModel>) {}

    override fun setData(
        binding: ViewDataBinding,
        item: ResolutionMovieModel,
        layoutPosition: Int
    ) {
        if (binding is ItemResolutionMovieBinding) {
            binding.tvPro.goneView()
            binding.tvTitle.text = item.title
            binding.tvDes.text = item.description
            if (layoutPosition == currentSelected) {
                binding.clResolution.setBackgroundResource(R.drawable.bg_item_language_selected)
                binding.ivCheckBox.setImageResource(R.drawable.ic_checkbox_selected_2)
            } else {
                binding.clResolution.setBackgroundResource(R.drawable.bg_btn_2a2a2a)
                binding.ivCheckBox.setImageResource(R.drawable.ic_checkbox)
            }
            binding.clResolution.setOnClickListener {
                setSelectedItem(layoutPosition)
                onClickItem(item)
            }
        }
    }

    fun setSelectedItem(position: Int) {
        notifyItemChanged(currentSelected)
        notifyItemChanged(position)
        currentSelected = position
    }
}
