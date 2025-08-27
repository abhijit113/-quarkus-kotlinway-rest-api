package com.stackdev.service

import com.stackdev.models.ClientDetails
import com.stackdev.repositoreis.ClientDetailsRepository
import jakarta.enterprise.context.ApplicationScoped
import jakarta.inject.Inject
import jakarta.transaction.Transactional

@ApplicationScoped
@Transactional
class ClientDetailsService {
    @Inject
    lateinit var clientDetailsRepository: ClientDetailsRepository

    fun saveClient(clientDetails: ClientDetails) {
        clientDetailsRepository.persist(clientDetails)
    }

    fun findAll(): List<ClientDetails>? {
        return clientDetailsRepository.listAll().orEmpty()
    }

    fun findById(id: Long): ClientDetails? {
        return clientDetailsRepository.findByIdOptional(id).orElse(null)
    }

    fun findByName(name: String): List<ClientDetails>? {
        return clientDetailsRepository.findByNameOptional(name)
    }

    fun deleteClient(id: Long) {
        clientDetailsRepository.deleteById(id)
    }

    fun updateClient(client: ClientDetails) {
        clientDetailsRepository.updateClientDetails(client)
    }
}
