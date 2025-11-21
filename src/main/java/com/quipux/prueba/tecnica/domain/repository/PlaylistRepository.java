package com.quipux.prueba.tecnica.domain.repository;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;
import com.quipux.prueba.tecnica.domain.entity.ListaEntity;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.Optional;

public interface PlaylistRepository extends  JpaRepository<ListaEntity, Long>{

    Optional<ListaEntity> findByNombre(String nombre);
    @Modifying
    @Transactional
    void deleteByNombre(String nombre);
}
