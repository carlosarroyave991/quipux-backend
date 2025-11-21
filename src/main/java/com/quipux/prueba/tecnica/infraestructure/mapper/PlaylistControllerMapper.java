package com.quipux.prueba.tecnica.infraestructure.mapper;

import com.quipux.prueba.tecnica.application.dto.CancionModel;
import com.quipux.prueba.tecnica.application.dto.ListaModel;
import com.quipux.prueba.tecnica.infraestructure.dto.CancionDto;
import com.quipux.prueba.tecnica.infraestructure.dto.req.ListaRequest;
import com.quipux.prueba.tecnica.infraestructure.dto.resp.ListaResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
import java.util.Set;

@Mapper(componentModel = "spring")
public interface PlaylistControllerMapper {
    @Mapping(source = "descripcion", target = "description")
    ListaModel toModel(ListaRequest request);
    
    @Mapping(source = "description", target = "descripcion")
    ListaResponse toResponse(ListaModel model);
    
    List<ListaResponse> toResponseList(List<ListaModel> models);
    
    CancionModel toCancionModel(CancionDto dto);
    CancionDto toCancionDto(CancionModel model);
    Set<CancionModel> toCancionModelSet(Set<CancionDto> dtos);
    Set<CancionDto> toCancionDtoSet(Set<CancionModel> models);
}