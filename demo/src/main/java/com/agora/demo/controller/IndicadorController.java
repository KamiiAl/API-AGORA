package com.agora.demo.controller;

import com.agora.demo.model.Indicador;
import com.agora.demo.service.IndicadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * Controlador REST para la gestión de indicadores.
 * Expone endpoints para operaciones CRUD.
 */
@RestController
@RequestMapping("/api/indicadores")
public class IndicadorController {

    @Autowired
    private IndicadorService indicadorService;

    /**
     * Endpoint para obtener todos los indicadores.
     * GET /api/indicadores
     * @return Una lista de indicadores.
     */
    @GetMapping
    public List<Indicador> getAllIndicadores() {
        return indicadorService.findAll();
    }

    /**
     * Endpoint para obtener un indicador por su ID.
     * GET /api/indicadores/{id}
     * @param id El ID del indicador.
     * @return El indicador si se encuentra, o un 404 si no.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Indicador> getIndicadorById(@PathVariable String id) {
        Optional<Indicador> indicador = indicadorService.findById(id);
        return indicador.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Endpoint para crear un nuevo indicador.
     * POST /api/indicadores
     * @param indicador El objeto Indicador a crear.
     * @return El indicador creado con estado 201 Created.
     */
    @PostMapping
    public ResponseEntity<Indicador> createIndicador(@RequestBody Indicador indicador) {
        Indicador newIndicador = indicadorService.save(indicador);
        return new ResponseEntity<>(newIndicador, HttpStatus.CREATED);
    }

    /**
     * Endpoint para actualizar un indicador.
     * PUT /api/indicadores/{id}
     * @param id El ID del indicador a actualizar.
     * @param indicadorDetails Los nuevos datos del indicador.
     * @return El indicador actualizado si se encuentra, o un 404 si no.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Indicador> updateIndicador(@PathVariable String id, @RequestBody Indicador indicadorDetails) {
        Optional<Indicador> updatedIndicador = indicadorService.update(id, indicadorDetails);
        return updatedIndicador.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Endpoint para eliminar un indicador.
     * DELETE /api/indicadores/{id}
     * @param id El ID del indicador a eliminar.
     * @return Un 204 No Content si se elimina, o un 404 si no se encuentra.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteIndicador(@PathVariable String id) {
        boolean deleted = indicadorService.deleteById(id);
        return deleted ? new ResponseEntity<>(HttpStatus.NO_CONTENT) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
