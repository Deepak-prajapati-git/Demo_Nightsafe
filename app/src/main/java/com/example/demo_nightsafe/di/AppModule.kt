package com.example.demo_nightsafe.di

import android.content.Context
import androidx.room.Room
import com.example.demo_nightsafe.data.local.ContactDao
import com.example.demo_nightsafe.data.local.NightSafeDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.libraries.places.api.Places
import com.google.android.libraries.places.api.net.PlacesClient

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideNightSafeDatabase(@ApplicationContext context: Context): NightSafeDatabase {
        return Room.databaseBuilder(
            context,
            NightSafeDatabase::class.java,
            NightSafeDatabase.DATABASE_NAME
        ).build()
    }

    @Provides
    @Singleton
    fun provideContactDao(db: NightSafeDatabase): ContactDao {
        return db.contactDao
    }

    @Provides
    @Singleton
    fun provideFusedLocationProviderClient(@ApplicationContext context: Context): FusedLocationProviderClient {
        return LocationServices.getFusedLocationProviderClient(context)
    }

    @Provides
    @Singleton
    fun providePlacesClient(@ApplicationContext context: Context): PlacesClient {
        // TO PREVENT CRASH: We must ensure Places is initialized.
        // If you haven't replaced the key yet, we use a dummy string that satisfies the SDK's internal format check.
        val placeholder = "YOUR_API_KEY_HERE"
        val actualKey = if (placeholder == "YOUR_API_KEY_HERE") "AIzaDummyKeyForInitializationOnly" else placeholder
        
        if (!Places.isInitialized()) {
            Places.initialize(context, actualKey)
        }

        return Places.createClient(context)
    }
}
