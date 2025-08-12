package com.agora.demo.service;

import com.agora.demo.model.Revisor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Servicio para la gestión de Revisores.
 * Provee métodos para operaciones CRUD (Crear, Leer, Actualizar, Borrar).
 */
@Service
public class RevisorService {
    private final List<Revisor> revisores = new ArrayList<>();

    public RevisorService() {
        // Inicializa la lista con un revisor de ejemplo
        revisores.add(new Revisor(UUID.randomUUID().toString(), "Revisor de Ejemplo", "revisor.ejemplo", "Revisor"));
    }

    /**
     * Obtiene todos los revisores registrados.
     * @return Una lista de objetos Revisor.
     */
    public List<Revisor> findAll() {
        return revisores;
    }

    /**
     * Guarda un nuevo revisor. Si el ID es nulo, genera uno nuevo.
     * @param revisor El objeto Revisor a guardar.
     * @return El revisor guardado.
     */
    public Revisor save(Revisor revisor) {
        if (revisor.getId() == null) {
            revisor.setId(UUID.randomUUID().toString());
        }
        revisores.add(revisor);
        return revisor;
    }

    /**
     * Busca un revisor por su ID.
     * @param id El ID del revisor.
     * @return Un Optional que contiene el revisor si se encuentra, o vacío si no.
     */
    public Optional<Revisor> findById(String id) {
        return revisores.stream().filter(r -> r.getId().equals(id)).findFirst();
    }

    /**
     * Actualiza un revisor existente.
     * @param id El ID del revisor a actualizar.
     * @param revisorDetails Los nuevos datos del revisor.
     * @return El revisor actualizado si se encuentra, o un Optional vacío si no.
     */
    public Optional<Revisor> update(String id, Revisor revisorDetails) {
        Optional<Revisor> existingRevisor = findById(id);
        if (existingRevisor.isPresent()) {
            Revisor revisor = existingRevisor.get();
            revisor.setNombre(revisorDetails.getNombre());
            revisor.setUsuarioAcceso(revisorDetails.getUsuarioAcceso());
            revisor.setTipoUsuario(revisorDetails.getTipoUsuario());
            return Optional.of(revisor);
        }
        return Optional.empty();
    }

    /**
     * Elimina un revisor por su ID.
     * @param id El ID del revisor a eliminar.
     * @return true si el revisor fue eliminado, false en caso contrario.
     */
    public boolean deleteById(String id) {
        return revisores.removeIf(r -> r.getId().equals(id));
    }
}