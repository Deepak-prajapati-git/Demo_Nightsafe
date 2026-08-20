package com.example.demo_nightsafe.data.repository

import com.example.demo_nightsafe.data.local.ContactDao
import com.example.demo_nightsafe.domain.model.TrustedContact
import com.example.demo_nightsafe.domain.repository.ContactRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ContactRepositoryImpl @Inject constructor(
    private val dao: ContactDao
) : ContactRepository {
    override fun getContacts(): Flow<List<TrustedContact>> = dao.getAllContacts()

    override suspend fun addContact(contact: TrustedContact) {
        dao.insertContact(contact)
    }

    override suspend fun updateContact(contact: TrustedContact) {
        dao.updateContact(contact)
    }

    override suspend fun deleteContact(contact: TrustedContact) {
        dao.deleteContact(contact)
    }
}
