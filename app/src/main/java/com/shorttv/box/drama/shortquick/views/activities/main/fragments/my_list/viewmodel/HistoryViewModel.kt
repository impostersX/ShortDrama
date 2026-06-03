package com.shorttv.box.drama.shortquick.views.activities.main.fragments.my_list.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shorttv.box.drama.shortquick.data.entity.HistoryWatchEntity
import com.shorttv.box.drama.shortquick.data.repository.HistoryWatchRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class HistoryViewModel @Inject constructor(
    private val historyWatchRepository: HistoryWatchRepository
) : ViewModel() {
    private val _watchHistory = MutableStateFlow<List<HistoryWatchEntity>>(emptyList())
    val watchHistory: StateFlow<List<HistoryWatchEntity>> = _watchHistory.asStateFlow()

    init {
        viewModelScope.launch {
            historyWatchRepository.getAllHistoryWatchMovies().collect { list ->
                _watchHistory.value = list
            }
        }
    }

    fun addToWatchHistory(movie: HistoryWatchEntity) {
        viewModelScope.launch {
            historyWatchRepository.addHistoryWatchMovie(movie)
        }
    }
}