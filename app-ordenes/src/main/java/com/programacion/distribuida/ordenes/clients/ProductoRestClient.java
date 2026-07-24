package com.programacion.distribuida.ordenes.clients;

import com.programacion.distribuida.ordenes.dtos.ProductoDto;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import java.util.List;

@Path("/productos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RegisterRestClient(baseUri = "stork://productos-api")
public interface ProductoRestClient {

    @GET
    List<ProductoDto> findAll();

    @GET
    @Path("/{id}")
    ProductoDto findById(@PathParam("id") Integer id);
}
