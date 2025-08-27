package com.stackdev.repositoreis

import com.stackdev.models.ClientDetails
import io.quarkus.hibernate.orm.panache.PanacheRepository
import jakarta.enterprise.context.ApplicationScoped

@ApplicationScoped
class ClientDetailsRepository : PanacheRepository<ClientDetails> {
    fun findByNameOptional(name: String): List<ClientDetails>? = find("name", name).list()

    fun updateClientDetails(clientDetails: ClientDetails) {
        update(
            "name = ?1, surname = ?2, age = ?3, email = ?4, basicSalary = ?5 where id = ?6",
            clientDetails.name,
            clientDetails.surname,
            clientDetails.age,
            clientDetails.email,
            clientDetails.basicSalary,
            clientDetails.id,
        )
    }
}
