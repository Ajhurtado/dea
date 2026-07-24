package com.programacion.distribuida.ordenes.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrdenCompraDto {

    private Integer id;
    private Integer clienteId;
    private Integer productoId;
    private String  precio;

    // datos enriquecidos desde los microservicios externos
    private ClienteDto  cliente;
    private ProductoDto producto;
}
