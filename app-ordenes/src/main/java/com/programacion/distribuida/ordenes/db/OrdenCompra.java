package com.programacion.distribuida.ordenes.db;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@Entity
@Table(name = "ordenes_compra")
@Getter
@Setter
@ToString
public class OrdenCompra {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "cliente_id",  nullable = false)
    private Integer clienteId;

    @Column(name = "producto_id", nullable = false)
    private Integer productoId;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precio;
}
