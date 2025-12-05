package com.homework27.data.local.di
import android.content.Context
import androidx.room.Room
import com.homework27.data.local.db.AppDatabase
import com.homework27.data.local.dao.UserDao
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
    fun provideDatabase(context: Context): AppDatabase =
        Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "users_db"
        ).fallbackToDestructiveMigration().build()
    @Provides
    fun provideUserDao(db: AppDatabase): UserDao = db.userDao()
}
