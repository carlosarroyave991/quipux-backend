package com.quipux.prueba.tecnica.application.dto;

import com.quipux.prueba.tecnica.domain.entity.CancionEntity;
import com.quipux.prueba.tecnica.domain.entity.ListaEntity;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
public class ListaModel {
    private Long id;
    private String nombre;
    private String description;
    private Set<CancionModel> canciones;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Set<CancionModel> getCanciones() {
        return canciones;
    }

    public void setCanciones(Set<CancionModel> canciones) {
        this.canciones = canciones;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
