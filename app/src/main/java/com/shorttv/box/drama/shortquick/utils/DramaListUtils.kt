package com.shorttv.box.drama.shortquick.utils

import com.module.core_api_storage.model_ui.DramaWithGenresUIModel

object DramaListUtils {
    fun distinctItems(list: List<DramaWithGenresUIModel>): List<DramaWithGenresUIModel> {
        return list.distinctBy {
            it.dramaUIModel.dramaId.ifEmpty { it.dramaUIModel.dramaName }
        }
    }
}
