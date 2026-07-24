package com.programacion.distribuida.ordenes.clients;

import com.programacion.distribuida.ordenes.dtos.ClienteDto;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import java.util.List;

@Path("/clientes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RegisterRestClient(baseUri = "stork://clientes-api")
public interface ClienteRestClient {

    @GET
    List<ClienteDto> findAll();

    @GET
    @Path("/{id}")
    ClienteDto findById(@PathParam("id") Integer id);
}
