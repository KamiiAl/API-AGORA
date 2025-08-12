package com.agora.demo.service;

import com.agora.demo.model.Indicador;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Servicio para la gestión de Indicadores.
 * Provee métodos para operaciones CRUD (Crear, Leer, Actualizar, Borrar).
 */
@Service
public class IndicadorService {
    private final List<Indicador> indicadores = new ArrayList<>();

    public IndicadorService() {
        // Inicializa la lista con un indicador de ejemplo
        indicadores.add(new Indicador(UUID.randomUUID().toString(), "Indicador de Ejemplo", "Descripción de ejemplo.", "100"));
    }

    /**
     * Obtiene todos los indicadores registrados.
     * @return Una lista de objetos Indicador.
     */
    public List<Indicador> findAll() {
        return indicadores;
    }

    /**
     * Guarda un nuevo indicador. Si el ID es nulo, genera uno nuevo.
     * @param indicador El objeto Indicador a guardar.
     * @return El indicador guardado.
     */
    public Indicador save(Indicador indicador) {
        if (indicador.getId() == null) {
            indicador.setId(UUID.randomUUID().toString());
        }
        indicadores.add(indicador);
        return indicador;
    }

    /**
     * Busca un indicador por su ID.
     * @param id El ID del indicador.
     * @return Un Optional que contiene el indicador si se encuentra, o vacío si no.
     */
    public Optional<Indicador> findById(String id) {
        return indicadores.stream().filter(i -> i.getId().equals(id)).findFirst();
    }

    /**
     * Actualiza un indicador existente.
     * @param id El ID del indicador a actualizar.
     * @param indicadorDetails Los nuevos datos del indicador.
     * @return El indicador actualizado si se encuentra, o un Optional vacío si no.
     */
    public Optional<Indicador> update(String id, Indicador indicadorDetails) {
        Optional<Indicador> existingIndicador = findById(id);
        if (existingIndicador.isPresent()) {
            Indicador indicador = existingIndicador.get();
            indicador.setNombre(indicadorDetails.getNombre());
            indicador.setDescripcion(indicadorDetails.getDescripcion());
            indicador.setValor(indicadorDetails.getValor());
            return Optional.of(indicador);
        }
        return Optional.empty();
    }

    /**
     * Elimina un indicador por su ID.
     * @param id El ID del indicador a eliminar.
     * @return true si el indicador fue eliminado, false en caso contrario.
     */
    public boolean deleteById(String id) {
        return indicadores.removeIf(i -> i.getId().equals(id));
    }
}