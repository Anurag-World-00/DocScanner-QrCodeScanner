package com.codinghits.docscanner.di

import android.content.Context
import androidx.room.Room
import com.codinghits.docscanner.repo.Repo
import com.codinghits.docscanner.repoImpl.RepoImpl
import com.codinghits.docscanner.room.dao.PdfDao
import com.codinghits.docscanner.room.database.PdfDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object Module {

    @Provides
    fun provideRoom(@ApplicationContext context: Context) : PdfDatabase {
        return Room.databaseBuilder(
            context,
            PdfDatabase::class.java,"my_database"
        ).fallbackToDestructiveMigration(true).build()
    }

    @Provides
    fun provideDao(database: PdfDatabase) : PdfDao {
        return  database.dao
    }

    @Provides
    fun provideRepo(dao: PdfDao) : Repo{
        return RepoImpl(dao)
    }

}