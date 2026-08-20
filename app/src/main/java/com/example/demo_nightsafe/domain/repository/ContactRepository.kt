package com.example.demo_nightsafe.domain.repository

import com.example.demo_nightsafe.domain.model.TrustedContact
import kotlinx.coroutines.flow.Flow

interface ContactRepository {
    fun getContacts(): Flow<List<TrustedContact>>
    suspend fun addContact(contact: TrustedContact)
    suspend fun updateContact(contact: TrustedContact)
    suspend fun deleteContact(contact: TrustedContact)
}
