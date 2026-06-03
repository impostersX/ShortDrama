package com.shorttv.box.drama.shortquick.views.activities.see_more.popular

import android.app.Activity
import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.module.core_api_storage.model_ui.DramaWithGenresUIModel
import com.module.core_api_storage.storage.StorageSource
import com.shorttv.box.drama.shortquick.R
import com.shorttv.box.drama.shortquick.databinding.ItemMoviePopularBinding
import com.shorttv.box.drama.shortquick.views.bases.ext.visibleView

const val TYPE_NORMAL = 1

class SeeMorePopularAdapter(
    val activity: Activity,
    private val onClickItem: (DramaWithGenresUIModel) -> Unit,
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    internal var listMovie = arrayListOf<DramaWithGenresUIModel>()

    fun submitData(newData: List<DramaWithGenresUIModel>) {
        listMovie.clear()
        listMovie.addAll(newData.filterNot { it.isAds })
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RecyclerView.ViewHolder {
        val view: ItemMoviePopularBinding = DataBindingUtil.inflate(
            LayoutInflater.from(parent.context),
            R.layout.item_movie_popular,
            parent,
            false
        )
        return MovieViewHolder(view)
    }

    override fun getItemViewType(position: Int): Int {
        return TYPE_NORMAL
    }

    override fun onBindViewHolder(
        holder: RecyclerView.ViewHolder,
        position: Int
    ) {
        val item = listMovie[position]
        (holder as MovieViewHolder).bindData(item)
    }

    override fun getItemCount(): Int {
        return listMovie.size
    }

    inner class MovieViewHolder(private var binding: ItemMoviePopularBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bindData(item: DramaWithGenresUIModel) {
            onClickView(item)
            val path = "${item.dramaUIModel.dramaName}/${item.dramaUIModel.dramaThumb}"
            StorageSource.getStorageDownloadUrl(
                path,
                onSuccess = { uri ->
                    if (activity.isFinishing || activity.isDestroyed) return@getStorageDownloadUrl
                    Glide.with(activity).load(uri).into(binding.ivBannerMovie)
                },
                onError = {
                    Log.e("TAG_drama_thumb", "bindData: ")
                })
            binding.tvMovieName.text = item.dramaUIModel.dramaName
            if (item.dramaGenresUIModel.isNotEmpty()) {
                binding.tvMovieStyle.text = item.dramaGenresUIModel[0].genresName
            }
            val listHot = listOf(0, 1, 3)
            if (layoutPosition in listHot) {
                binding.tvHot.visibleView()
            }
        }

        private fun onClickView(item: DramaWithGenresUIModel) {
            binding.root.setOnClickListener {
                onClickItem(item)
            }
        }
    }

}
