package com.agora.demo.controller;

import com.agora.demo.model.Revisor;
import com.agora.demo.service.RevisorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * Controlador REST para la gestión de revisores.
 * Expone endpoints para operaciones CRUD.
 */
@RestController
@RequestMapping("/api/revisores")
public class RevisorController {

    @Autowired
    private RevisorService revisorService;

    /**
     * Endpoint para obtener todos los revisores.
     * GET /api/revisores
     * @return Una lista de revisores.
     */
    @GetMapping
    public List<Revisor> getAllRevisores() {
        return revisorService.findAll();
    }

    /**
     * Endpoint para obtener un revisor por su ID.
     * GET /api/revisores/{id}
     * @param id El ID del revisor.
     * @return El revisor si se encuentra, o un 404 si no.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Revisor> getRevisorById(@PathVariable String id) {
        Optional<Revisor> revisor = revisorService.findById(id);
        return revisor.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Endpoint para crear un nuevo revisor.
     * POST /api/revisores
     * @param revisor El objeto Revisor a crear.
     * @return El revisor creado con estado 201 Created.
     */
    @PostMapping
    public ResponseEntity<Revisor> createRevisor(@RequestBody Revisor revisor) {
        Revisor newRevisor = revisorService.save(revisor);
        return new ResponseEntity<>(newRevisor, HttpStatus.CREATED);
    }

    /**
     * Endpoint para actualizar un revisor.
     * PUT /api/revisores/{id}
     * @param id El ID del revisor a actualizar.
     * @param revisorDetails Los nuevos datos del revisor.
     * @return El revisor actualizado si se encuentra, o un 404 si no.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Revisor> updateRevisor(@PathVariable String id, @RequestBody Revisor revisorDetails) {
        Optional<Revisor> updatedRevisor = revisorService.update(id, revisorDetails);
        return updatedRevisor.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Endpoint para eliminar un revisor.
     * DELETE /api/revisores/{id}
     * @param id El ID del revisor a eliminar.
     * @return Un 204 No Content si se elimina, o un 404 si no se encuentra.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteRevisor(@PathVariable String id) {
        boolean deleted = revisorService.deleteById(id);
        return deleted ? new ResponseEntity<>(HttpStatus.NO_CONTENT) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}