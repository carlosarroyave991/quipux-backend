package com.quipux.prueba.tecnica.infraestructure.dto.resp;

import com.quipux.prueba.tecnica.infraestructure.dto.CancionDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ListaResponse {
    private String nombre;
    private String descripcion;
    private Set<CancionDto> canciones;
}