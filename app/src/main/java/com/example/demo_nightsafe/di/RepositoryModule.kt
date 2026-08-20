package com.example.demo_nightsafe.di

import com.example.demo_nightsafe.data.repository.ContactRepositoryImpl
import com.example.demo_nightsafe.data.repository.RouteRepositoryImpl
import com.example.demo_nightsafe.domain.repository.ContactRepository
import com.example.demo_nightsafe.domain.repository.RouteRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindContactRepository(
        contactRepositoryImpl: ContactRepositoryImpl
    ): ContactRepository

    @Binds
    @Singleton
    abstract fun bindRouteRepository(
        routeRepositoryImpl: RouteRepositoryImpl
    ): RouteRepository
}
