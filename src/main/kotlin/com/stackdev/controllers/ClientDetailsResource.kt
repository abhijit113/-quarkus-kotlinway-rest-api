package com.stackdev.controllers

import com.stackdev.models.ClientDetails
import com.stackdev.service.ClientDetailsService
import jakarta.inject.Inject
import jakarta.ws.rs.Consumes
import jakarta.ws.rs.DELETE
import jakarta.ws.rs.GET
import jakarta.ws.rs.POST
import jakarta.ws.rs.PUT
import jakarta.ws.rs.Path
import jakarta.ws.rs.PathParam
import jakarta.ws.rs.Produces
import jakarta.ws.rs.core.MediaType
import jakarta.ws.rs.core.Response
import kotlin.collections.isNotEmpty

@Path("/clientDetails")
class ClientDetailsResource {
    @Inject
    lateinit var clientDetailsService: ClientDetailsService

    @GET
    @Path("/all")
    @Produces(MediaType.APPLICATION_JSON)
    fun findAll(): Response =
        clientDetailsService.findAll()
            ?.takeIf { it.isNotEmpty() }
            ?.let { Response.ok(it).build() }
            ?: Response.noContent().build()

    @GET
    @Path("/id/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    fun findById(
        @PathParam("id") id: Long,
    ): Response =
        clientDetailsService.findById(id)
            ?.let { Response.ok(it).build() }
            ?: Response.status(Response.Status.NOT_FOUND).build()

    @GET
    @Path("/name/{name}")
    @Produces(MediaType.APPLICATION_JSON)
    fun findByName(
        @PathParam("name") name: String,
    ): Response =
        clientDetailsService.findByName(name)
            ?.takeIf { it.isNotEmpty() }
            ?.let { Response.ok(it).build() }
            ?: Response.status(Response.Status.NOT_FOUND).build()

    @POST
    @Path("/create")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    fun saveClient(client: ClientDetails): Response =
        clientDetailsService.saveClient(client)
            .let {
                Response.status(Response.Status.CREATED)
                    .entity(client)
                    .build()
            }

    @PUT
    @Path("/update")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    fun updateClient(client: ClientDetails): Response =
        client.id?.let { id ->
            clientDetailsService.findById(id)
                ?.let { existingClient ->
                    clientDetailsService.updateClient(client)
                    Response.ok(clientDetailsService.findById(id)).build()
                } ?: Response.status(Response.Status.NOT_FOUND)
                .entity("Client with id=$id not found")
                .build()
        } ?: Response.status(Response.Status.BAD_REQUEST)
            .entity("Client Id is required")
            .build()

    @DELETE
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    fun deleteClient(
        @PathParam("id") id: Long,
    ): Response =
        clientDetailsService.findById(id)?.let {
            clientDetailsService.deleteClient(id)
            Response.ok("Client with id=$id deleted successfully").build()
        } ?: Response.status(Response.Status.NOT_FOUND)
            .entity("Client with id=$id not found")
            .build()
}
