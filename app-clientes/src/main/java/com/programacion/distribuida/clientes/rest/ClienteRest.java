package com.programacion.distribuida.clientes.rest;

import com.programacion.distribuida.clientes.db.Cliente;
import com.programacion.distribuida.clientes.repo.ClienteRepository;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriBuilder;

import java.util.List;

@Path("/clientes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Transactional
public class ClienteRest {

    @Inject
    ClienteRepository clienteRepository;

    @GET
    public List<Cliente> findAll() {
        return clienteRepository.listAll();
    }

    @GET
    @Path("/{id}")
    public Response findById(@PathParam("id") Integer id) {
        return clienteRepository.findByIdOptional(id)
                .map(Response::ok)
                .orElse(Response.status(Response.Status.NOT_FOUND))
                .build();
    }

    @POST
    public Response create(Cliente cliente) {
        cliente.setId(null);
        clienteRepository.persist(cliente);

        return Response.status(Response.Status.CREATED)
                .build();
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Integer id, Cliente cliente) {
        return clienteRepository.findByIdOptional(id)
                .map(existing -> {
                    existing.setNombre(cliente.getNombre());
                    existing.setApellido(cliente.getApellido());
                    existing.setDireccion(cliente.getDireccion());
                    clienteRepository.persist(existing);
                    return Response.ok().build();
                })
                .orElseGet(() -> Response.status(Response.Status.NOT_FOUND).build());
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Integer id) {
        boolean deleted = clienteRepository.deleteById(id);
        if (deleted) {
            return Response.noContent().build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }
}
