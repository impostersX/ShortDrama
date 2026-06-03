package com.shorttv.box.drama.shortquick.app

import android.app.Application
import android.content.Context
import com.shorttv.box.drama.shortquick.data.AppDatabase
import com.shorttv.box.drama.shortquick.data.dao.HistoryWatchDao
import com.shorttv.box.drama.shortquick.data.dao.MovieFavoriteDao
import com.shorttv.box.drama.shortquick.data.dao.UserDao
import com.shorttv.box.drama.shortquick.network.ApiServer
import com.shorttv.box.drama.shortquick.network.RetrofitClient
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun providerApplicationContext(application: Application): Context =
        application.applicationContext

    @Provides
    @Singleton
    fun provideAppDatabase(context: Context): AppDatabase = AppDatabase.getDatabase(context)

    @Provides
    fun provideUserDao(appDatabase: AppDatabase): UserDao {
        return appDatabase.userDao
    }

    @Provides
    fun provideHistoryWatchDao(appDatabase: AppDatabase): HistoryWatchDao {
        return appDatabase.historyWatchDao
    }

    @Provides
    fun provideMovieFavorite(appDatabase: AppDatabase): MovieFavoriteDao {
        return appDatabase.movieFavoriteDao
    }
}
