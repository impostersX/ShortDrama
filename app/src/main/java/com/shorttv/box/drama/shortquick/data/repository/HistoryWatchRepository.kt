package com.shorttv.box.drama.shortquick.data.repository

import com.shorttv.box.drama.shortquick.data.dao.HistoryWatchDao
import com.shorttv.box.drama.shortquick.data.entity.HistoryWatchEntity
import jakarta.inject.Inject
import jakarta.inject.Singleton
import kotlinx.coroutines.flow.Flow


@Singleton
class HistoryWatchRepository @Inject constructor(
    private val historyWatchDao: HistoryWatchDao
) {
    // Watch History
    suspend fun addHistoryWatchMovie(entity: HistoryWatchEntity) {
        historyWatchDao.addHistoryMovie(entity)
    }

    fun getAllHistoryWatchMovies(): Flow<List<HistoryWatchEntity>> {
        return historyWatchDao.getAllHistoryMovie()
    }

    suspend fun deleteHistoryWatchMovie(movieId: String) {
        historyWatchDao.deleteHistoryMovieById(movieId)
    }
}