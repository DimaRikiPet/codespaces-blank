package com.example.app.di

import android.app.Application
import androidx.room.Room
import com.example.app.data.db.SleepDao
import com.example.app.data.db.SleepDatabase
import com.example.app.data.db.UserDao
import com.example.app.data.repository.SleepRepository
import com.example.app.data.repository.UserRepository
import com.example.app.domain.usecase.AddSleepUseCase
import com.example.app.domain.usecase.DeleteSleepUseCase
import com.example.app.domain.usecase.GetAllSleepUseCase
import com.example.app.domain.usecase.GetSleepByIdUseCase
import com.example.app.domain.usecase.UpdateSleepUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideSleepDatabase(app: Application): SleepDatabase {
        return Room.databaseBuilder(
            app,
            SleepDatabase::class.java,
            "sleep_database"
        )
        .fallbackToDestructiveMigration()
        .build()
    }

    @Provides
    @Singleton
    fun provideSleepDao(db: SleepDatabase): SleepDao {
        return db.sleepDao()
    }

    @Provides
    @Singleton
    fun provideUserDao(db: SleepDatabase): UserDao {
        return db.userDao()
    }

    @Provides
    @Singleton
    fun provideSleepRepository(sleepDao: SleepDao): SleepRepository {
        return SleepRepository(sleepDao)
    }

    @Provides
    @Singleton
    fun provideUserRepository(userDao: UserDao): UserRepository {
        return UserRepository(userDao)
    }

    @Provides
    @Singleton
    fun provideAddSleepUseCase(repository: SleepRepository): AddSleepUseCase {
        return AddSleepUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideUpdateSleepUseCase(repository: SleepRepository): UpdateSleepUseCase {
        return UpdateSleepUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideDeleteSleepUseCase(repository: SleepRepository): DeleteSleepUseCase {
        return DeleteSleepUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideGetAllSleepUseCase(repository: SleepRepository): GetAllSleepUseCase {
        return GetAllSleepUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideGetSleepByIdUseCase(repository: SleepRepository): GetSleepByIdUseCase {
        return GetSleepByIdUseCase(repository)
    }
}
