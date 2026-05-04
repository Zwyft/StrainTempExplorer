package com.straintempexplorer.di

import android.content.Context
import androidx.room.Room
import com.straintempexplorer.data.local.database.AppDatabase
import com.straintempexplorer.data.local.database.dao.SavedStrainDao
import com.straintempexplorer.data.local.database.dao.TastingLogDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext ctx: Context): AppDatabase =
        Room.databaseBuilder(ctx, AppDatabase::class.java, "strain_temp_explorer.db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides
    fun provideTastingLogDao(db: AppDatabase): TastingLogDao = db.tastingLogDao()

    @Provides
    fun provideSavedStrainDao(db: AppDatabase): SavedStrainDao = db.savedStrainDao()
}
