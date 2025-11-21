package com.quipux.prueba.tecnica.application.service;

import com.quipux.prueba.tecnica.application.dto.ListaModel;
import com.quipux.prueba.tecnica.domain.entity.ListaEntity;
import com.quipux.prueba.tecnica.domain.mapper.PlaylistMapperEntity;
import com.quipux.prueba.tecnica.domain.repository.PlaylistRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class PlaylistService {
    private final PlaylistRepository repository;
    private final PlaylistMapperEntity mapper;

    public List<ListaModel> getAllList(){
        List<ListaEntity> entities = repository.findAll();
        return mapper.toModelList(entities);
    }

    public Optional<ListaModel> findByName(String name){
        Optional<ListaEntity> listaEntity = repository.findByNombre(name);
        return listaEntity.map(mapper::toModel);
    }

    @Transactional
    public ListaModel save(ListaModel listaModel){
        Optional<ListaEntity> existing = repository.findByNombre(listaModel.getNombre());
        if (existing.isPresent()) throw new IllegalArgumentException("Ya existe lista con ese nombre.");
        ListaEntity entity = mapper.toEntity(listaModel);
        ListaEntity savedEntity = repository.save(entity);
        return mapper.toModel(savedEntity);
    }

    public void deleteByName(String name){
        repository.deleteByNombre(name);
    }

    public ListaModel update(String name, ListaModel listaModel){
        Optional<ListaEntity> existingEntity = repository.findByNombre(name);
        if (existingEntity.isEmpty()) {
            throw new IllegalArgumentException("Lista no encontrada: " + name);
        }
        
        ListaEntity entity = existingEntity.get();
        entity.setNombre(listaModel.getNombre());
        entity.setDescription(listaModel.getDescription());
        
        ListaEntity updatedEntity = repository.save(entity);
        return mapper.toModel(updatedEntity);
    }
}
