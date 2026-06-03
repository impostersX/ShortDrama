package com.shorttv.box.drama.shortquick.views.activities.main.fragments.home.adapter

import android.app.Activity
import android.util.Log
import androidx.core.content.ContextCompat
import androidx.databinding.ViewDataBinding
import com.bumptech.glide.Glide
import com.module.core_api_storage.model_ui.DramaWithGenresUIModel
import com.module.core_api_storage.storage.StorageSource
import com.shorttv.box.drama.shortquick.R
import com.shorttv.box.drama.shortquick.databinding.ItemMovieTopChartBinding
import com.shorttv.box.drama.shortquick.views.bases.BaseRecyclerView
import com.shorttv.box.drama.shortquick.views.bases.ext.setTextColorById

class MovieTopChartAdapter(
    val activity: Activity,
    val onClickItem: (DramaWithGenresUIModel) -> Unit
) : BaseRecyclerView<DramaWithGenresUIModel>() {
    override fun getItemLayout(): Int = R.layout.item_movie_top_chart

    override fun submitData(newData: List<DramaWithGenresUIModel>) {
        list.clear()
        list.addAll(newData)
        notifyDataSetChanged()
    }

    override fun setData(
        binding: ViewDataBinding,
        item: DramaWithGenresUIModel,
        layoutPosition: Int
    ) {
        if (binding is ItemMovieTopChartBinding) {
            val displayMetrics = binding.root.context.resources.displayMetrics
            val screenWidth = displayMetrics.widthPixels

            val params = binding.root.layoutParams
            params.width = (screenWidth * 0.8f).toInt()
            binding.root.layoutParams = params
            val pos = layoutPosition + 1
            binding.tvNumberChart.text = pos.toString()
            when (pos) {
                1 -> {
                    binding.llRankChart.backgroundTintList =
                        ContextCompat.getColorStateList(activity, R.color.red)
                    binding.tvNumberChart.setTextColorById(R.color.white)
                    binding.ivRankChart.setColorFilter(
                        ContextCompat.getColor(
                            activity,
                            R.color.white
                        )
                    )
                }

                2 -> {
                    binding.llRankChart.backgroundTintList =
                        ContextCompat.getColorStateList(activity, R.color.purple)
                    binding.tvNumberChart.setTextColorById(R.color.white)
                    binding.ivRankChart.setColorFilter(
                        ContextCompat.getColor(
                            activity,
                            R.color.white
                        )
                    )
                }

                3 -> {
                    binding.llRankChart.backgroundTintList =
                        ContextCompat.getColorStateList(activity, R.color.blue)
                    binding.tvNumberChart.setTextColorById(R.color.white)
                    binding.ivRankChart.setColorFilter(
                        ContextCompat.getColor(
                            activity,
                            R.color.white
                        )
                    )
                }

                else -> {
                    binding.llRankChart.backgroundTintList =
                        ContextCompat.getColorStateList(activity, R.color.white)
                    binding.tvNumberChart.setTextColorById(R.color.black)
                    binding.ivRankChart.setColorFilter(
                        ContextCompat.getColor(
                            activity,
                            R.color.black
                        )
                    )
                }
            }
            val path = "${item.dramaUIModel.dramaName}/${item.dramaUIModel.dramaThumb}"
            StorageSource.getStorageDownloadUrl(
                path,
                onSuccess = { uri ->
                    if (activity.isFinishing || activity.isDestroyed) return@getStorageDownloadUrl
                    Glide.with(activity).load(uri).into(binding.ivBannerMovie)
                },
                onError = {
                    Log.e("TAG", "bindData: ")
                })
            binding.tvMovieName.text = item.dramaUIModel.dramaName
            binding.tvDescription.text = item.dramaUIModel.dramaDescription
            item.dramaGenresUIModel.let { list ->
                if (list.isNotEmpty()) {
                    if (list.size > 2) {
                        binding.tvGenre2.text = list[1].genresName
                        binding.tvGenre3.text = list[2].genresName
                    } else if (list.size > 1) {
                        binding.tvGenre2.text = list[1].genresName
                    } else {
                        binding.tvGenre1.text = list[0].genresName
                    }
                }
            }
            binding.horizontalScroll.setOnTouchListener { v, event ->
                v.parent.requestDisallowInterceptTouchEvent(true)
                false
            }
        }
    }

    override fun onClickViews(
        binding: ViewDataBinding,
        obj: DramaWithGenresUIModel,
        layoutPosition: Int
    ) {
        super.onClickViews(binding, obj, layoutPosition)
        if (binding is ItemMovieTopChartBinding) {
            binding.root.setOnClickListener {
                onClickItem(obj)
            }
        }
    }
}