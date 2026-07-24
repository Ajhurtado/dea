package com.programacion.distribuida.ordenes.rest;

import com.programacion.distribuida.ordenes.clients.ClienteRestClient;
import com.programacion.distribuida.ordenes.clients.ProductoRestClient;
import com.programacion.distribuida.ordenes.db.OrdenCompra;
import com.programacion.distribuida.ordenes.dtos.ClienteDto;
import com.programacion.distribuida.ordenes.dtos.OrdenCompraDto;
import com.programacion.distribuida.ordenes.dtos.ProductoDto;
import com.programacion.distribuida.ordenes.repo.OrdenCompraRepository;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.util.List;

@Path("/ordenes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Transactional
public class OrdenCompraRest {

    @Inject
    OrdenCompraRepository ordenRepository;

    @Inject
    @RestClient
    ClienteRestClient clienteClient;

    @Inject
    @RestClient
    ProductoRestClient productoClient;

    @GET
    public List<OrdenCompraDto> findAll() {
        return ordenRepository.listAll().stream()
                .map(this::toDto)
                .toList();
    }

    @GET
    @Path("/{id}")
    public Response findById(@PathParam("id") Integer id) {
        return ordenRepository.findByIdOptional(id)
                .map(this::toDto)
                .map(Response::ok)
                .orElse(Response.status(Response.Status.NOT_FOUND))
                .build();
    }

    @POST
    public Response create(OrdenCompra orden) {
        orden.setId(null);
        ordenRepository.persist(orden);

        return Response.status(Response.Status.CREATED)
                .build();
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Integer id, OrdenCompra orden) {
        return ordenRepository.findByIdOptional(id)
                .map(existing -> {
                    existing.setClienteId(orden.getClienteId());
                    existing.setProductoId(orden.getProductoId());
                    existing.setPrecio(orden.getPrecio());
                    ordenRepository.persist(existing);
                    return Response.ok().build();
                })
                .orElseGet(() -> Response.status(Response.Status.NOT_FOUND).build());
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Integer id) {
        boolean deleted = ordenRepository.deleteById(id);
        if (deleted) {
            return Response.noContent().build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    private OrdenCompraDto toDto(OrdenCompra orden) {
        ClienteDto  cliente  = null;
        ProductoDto producto = null;
        try {
            cliente = clienteClient.findById(orden.getClienteId());
        } catch (Exception e) {
            // Cliente no disponible
        }
        try {
            producto = productoClient.findById(orden.getProductoId());
        } catch (Exception e) {
            // Producto no disponible
        }

        return OrdenCompraDto.builder()
                .id(orden.getId())
                .clienteId(orden.getClienteId())
                .productoId(orden.getProductoId())
                .precio(orden.getPrecio() != null ? orden.getPrecio().toPlainString() : null)
                .cliente(cliente)
                .producto(producto)
                .build();
    }
}
