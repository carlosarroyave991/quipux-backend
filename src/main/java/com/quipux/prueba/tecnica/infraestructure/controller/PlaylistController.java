package com.quipux.prueba.tecnica.infraestructure.controller;

import com.quipux.prueba.tecnica.application.dto.ListaModel;
import com.quipux.prueba.tecnica.application.service.PlaylistService;
import com.quipux.prueba.tecnica.infraestructure.dto.req.ListaRequest;
import com.quipux.prueba.tecnica.infraestructure.dto.resp.ListaResponse;
import com.quipux.prueba.tecnica.infraestructure.mapper.PlaylistControllerMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "/lists")
@RequiredArgsConstructor
@Tag(name = "Playlist Controller", description = "API para gestión de listas de reproducción")
public class PlaylistController {
    private final PlaylistService service;
    private final PlaylistControllerMapper mapper;
    
    @GetMapping
    @Operation(summary = "Obtener todas las listas", description = "Retorna todas las listas de reproducción disponibles")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Listas obtenidas exitosamente"),
        @ApiResponse(responseCode = "404", description = "No se encontraron listas")
    })
    public ResponseEntity<List<ListaResponse>> getAllPlaylists() {
        List<ListaModel> models = service.getAllList();
        if (models.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(mapper.toResponseList(models));
    }
    
    @GetMapping("/{name}")
    @Operation(summary = "Obtener lista por nombre", description = "Retorna una lista específica por su nombre")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista encontrada"),
        @ApiResponse(responseCode = "404", description = "Lista no encontrada")
    })
    public ResponseEntity<ListaResponse> getPlaylistByName(
        @Parameter(description = "Nombre de la lista") @PathVariable String name) {
        Optional<ListaModel> model = service.findByName(name);
        return model.map(m -> ResponseEntity.ok(mapper.toResponse(m)))
                   .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    @Operation(summary = "Crear nueva lista", description = "Crea una nueva lista de reproducción con canciones")
    @ApiResponse(responseCode = "200", description = "Lista creada exitosamente")
    public ResponseEntity<ListaResponse> createPlaylist(
        @Parameter(description = "Datos de la nueva lista") @RequestBody ListaRequest request) {
        try {
            System.out.println("Request recibido: " + request);
            ListaModel model = mapper.toModel(request);
            System.out.println("Model mapeado: " + model);
            ListaModel savedModel = service.save(model);
            System.out.println("Model guardado: " + savedModel);
            return ResponseEntity.ok(mapper.toResponse(savedModel));
        } catch (Exception e) {
            System.err.println("Error en createPlaylist: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }
    
    @PutMapping("/{name}")
    @Operation(summary = "Actualizar lista", description = "Actualiza una lista existente por su nombre")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista actualizada exitosamente"),
        @ApiResponse(responseCode = "404", description = "Lista no encontrada")
    })
    public ResponseEntity<ListaResponse> updatePlaylist(
        @Parameter(description = "Nombre de la lista a actualizar") @PathVariable String name,
        @Parameter(description = "Nuevos datos de la lista") @RequestBody ListaRequest request) {
        try {
            ListaModel model = mapper.toModel(request);
            ListaModel updatedModel = service.update(name, model);
            return ResponseEntity.ok(mapper.toResponse(updatedModel));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{name}")
    @Operation(summary = "Eliminar lista", description = "Elimina una lista de reproducción por su nombre")
    @ApiResponse(responseCode = "204", description = "Lista eliminada exitosamente")
    public ResponseEntity<Void> deletePlaylist(
        @Parameter(description = "Nombre de la lista a eliminar") @PathVariable String name) {
        service.deleteByName(name);
        return ResponseEntity.noContent().build();
    }
}
