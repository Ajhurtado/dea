package com.programacion.distribuida.ordenes.dtos;

import jakarta.json.bind.annotation.JsonbProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductoDto {

    @JsonbProperty("id")
    private Integer id;

    @JsonbProperty("nombre")
    private String nombre;

    @JsonbProperty("precio")
    private BigDecimal precio;
}
