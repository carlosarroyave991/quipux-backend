package com.quipux.prueba.tecnica.infraestructure.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CancionDto {
    private String titulo;
    private String artista;
    private String album;
    private Date anno;
    private String genero;
}