package com.shorttv.box.drama.shortquick.views.activities.language

import android.annotation.SuppressLint
import androidx.databinding.ViewDataBinding
import com.shorttv.box.drama.shortquick.R
import com.shorttv.box.drama.shortquick.data.models.LanguageModel
import com.shorttv.box.drama.shortquick.databinding.ItemLanguageBinding
import com.shorttv.box.drama.shortquick.views.bases.BaseRecyclerView
import com.shorttv.box.drama.shortquick.views.bases.ext.invisibleView
import com.shorttv.box.drama.shortquick.views.bases.ext.visibleView

class LanguageAdapter(
    val isLanguageDup: Boolean = false,
    val isLanguageSetting: Boolean = false,
    val onClickItemLanguage: (LanguageModel, Int) -> Unit
) : BaseRecyclerView<LanguageModel>() {

    private var currentSelected = -1

    override fun setData(
        binding: ViewDataBinding,
        item: LanguageModel,
        layoutPosition: Int
    ) {
        if (binding is ItemLanguageBinding) {
            context?.let { ctx ->
                binding.tvLanguage.text = item.languageName
                item.isCheck = currentSelected == layoutPosition
                if (item.isCheck) {
                    binding.ivCheck.setImageResource(R.drawable.ic_checkbox_selected)
                } else {
                    binding.ivCheck.setImageResource(R.drawable.ic_checkbox)
                }
            }

            if (isLanguageSetting) {
                binding.lavHand.invisibleView()
            } else {
                if (isLanguageDup) {
                    binding.lavHand.invisibleView()
                } else {
                    if (layoutPosition == 2) {
                        binding.lavHand.visibleView()
                    } else {
                        binding.lavHand.invisibleView()
                    }
                }
            }
        }
    }

    override fun getItemLayout(): Int = R.layout.item_language

    @SuppressLint("NotifyDataSetChanged")
    override fun submitData(newData: List<LanguageModel>) {
        list.clear()
        list.addAll(newData)
        notifyDataSetChanged()
    }

    override fun getItemCount(): Int {
        if (list.isNotEmpty()) {
            return list.size
        }
        return 0
    }

    override fun onClickViews(binding: ViewDataBinding, obj: LanguageModel, layoutPosition: Int) {
        super.onClickViews(binding, obj, layoutPosition)
        if (binding is ItemLanguageBinding) {
            binding.clRoot.setOnClickListener {
                if (currentSelected != layoutPosition) {
                    setSelectedItem(layoutPosition)
                    onClickItemLanguage(obj, layoutPosition)

                }
            }
        }
    }

    fun setSelectedItem(position: Int) {
        notifyItemChanged(currentSelected)
        notifyItemChanged(position)
        currentSelected = position
    }
}