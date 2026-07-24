package com.programacion.distribuida.ordenes.dtos;

import jakarta.json.bind.annotation.JsonbProperty;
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
public class ClienteDto {

    @JsonbProperty("id")
    private Integer id;

    @JsonbProperty("nombre")
    private String nombre;

    @JsonbProperty("apellido")
    private String apellido;

    @JsonbProperty("direccion")
    private String direccion;
}
