package com.example.fieldagentdirectory.di
import android.app.Application
import androidx.room.Room
import com.example.fieldagentdirectory.data.local.AgentDatabase
import com.example.fieldagentdirectory.data.remote.AgentApi
import com.example.fieldagentdirectory.domain.repository.AgentRepository
import com.example.fieldagentdirectory.domain.repository.AgentRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideApi(): AgentApi {
        return Retrofit.Builder()
            .baseUrl("https://dummyjson.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(AgentApi::class.java)
    }

    @Provides
    @Singleton
    fun provideDatabase(app: Application): AgentDatabase {
        return Room.databaseBuilder(app, AgentDatabase::class.java, "agent_db").build()
    }

    @Provides
    @Singleton
    fun provideRepository(api: AgentApi, db: AgentDatabase): AgentRepository {
        return AgentRepositoryImpl(api, db)
    }
}