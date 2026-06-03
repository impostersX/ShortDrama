package com.shorttv.box.drama.shortquick.views.activities.play_movie.adapter

import android.app.Activity
import androidx.core.content.ContextCompat
import androidx.core.content.res.ResourcesCompat
import androidx.databinding.ViewDataBinding
import com.module.core_api_storage.model_ui.DramaEpisodeUIModel
import com.module.core_api_storage.model_ui.DramaWithGenresUIModel
import com.shorttv.box.drama.shortquick.R
import com.shorttv.box.drama.shortquick.databinding.ItemContainerEpisodeBinding
import com.shorttv.box.drama.shortquick.views.bases.BaseRecyclerView
import com.shorttv.box.drama.shortquick.views.bases.ext.goneView
import com.shorttv.box.drama.shortquick.views.bases.ext.onClickAlpha
import com.shorttv.box.drama.shortquick.views.bases.ext.setTextColorById
import com.shorttv.box.drama.shortquick.views.bases.ext.visibleView

class EpisodesMovieAdapter(
    private val activity: Activity,
    val onClickItem: (Int) -> Unit
) : BaseRecyclerView<DramaEpisodeUIModel>() {

    private var currentSelected = 0
    private var tvSeriesUiModel: DramaWithGenresUIModel? = null

    override fun getItemLayout(): Int = R.layout.item_container_episode

    override fun submitData(newData: List<DramaEpisodeUIModel>) {}

    fun submitListData(
        newData: List<DramaEpisodeUIModel>,
        currentSelect: Int,
        tvSeriesUi: DramaWithGenresUIModel
    ) {
        list.clear()
        list.addAll(newData)
        currentSelected = currentSelect
        tvSeriesUiModel = tvSeriesUi
        notifyDataSetChanged()
    }

    override fun setData(
        binding: ViewDataBinding,
        item: DramaEpisodeUIModel,
        layoutPosition: Int
    ) {
        if (binding is ItemContainerEpisodeBinding) {
            binding.tvEpisode.text = item.serialNo
            if (layoutPosition == currentSelected) {
                binding.tvEpisode.setTextColorById(R.color.white)
                binding.tvEpisode.typeface =
                    ResourcesCompat.getFont(activity, R.font.poppins_semibold)
                binding.ivPlayEpisode.visibleView()
                binding.root.setBackgroundResource(R.drawable.bg_btn_2a2a2a)
                binding.root.backgroundTintList =
                    ContextCompat.getColorStateList(activity, R.color.purple_200)
            } else {
                binding.tvEpisode.setTextColorById(R.color.white_60)
                binding.tvEpisode.typeface =
                    ResourcesCompat.getFont(activity, R.font.poppins_regular)
                binding.ivPlayEpisode.goneView()
                binding.root.setBackgroundResource(R.drawable.bg_btn_2a2a2a)
            }
            binding.ivLock.goneView()
            binding.root.onClickAlpha {
                setSelectedItem(layoutPosition)
                onClickItem(layoutPosition)
            }
        }
    }

    fun setSelectedItem(position: Int) {
        notifyItemChanged(currentSelected)
        notifyItemChanged(position)
        currentSelected = position
    }
}
