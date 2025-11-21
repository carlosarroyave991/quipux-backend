package com.quipux.prueba.tecnica.domain.mapper;

import com.quipux.prueba.tecnica.application.dto.ListaModel;
import com.quipux.prueba.tecnica.domain.entity.ListaEntity;
import org.mapstruct.Mapper;

import java.util.List;
import org.mapstruct.NullValueCheckStrategy;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.IGNORE,
        nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS
)
public interface PlaylistMapperEntity {
    ListaEntity toEntity(ListaModel model);
    ListaModel toModel(ListaEntity entity);
    List<ListaModel> toModelList(List<ListaEntity> entities);
}
