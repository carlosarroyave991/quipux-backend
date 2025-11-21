package com.quipux.prueba.tecnica.domain.entity;

import jakarta.persistence.*;
import jakarta.persistence.CascadeType;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "listas")
public class ListaEntity {
    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private Long id;

    @Column
    private String nombre;
    
    @Column
    private String description;
    
    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
        name = "lista_cancion",
        joinColumns = @JoinColumn(name = "lista_id"),
        inverseJoinColumns = @JoinColumn(name = "cancion_id")
    )
    private Set<CancionEntity> canciones;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Set<CancionEntity> getCanciones() {
        return canciones;
    }

    public void setCanciones(Set<CancionEntity> canciones) {
        this.canciones = canciones;
    }
}
