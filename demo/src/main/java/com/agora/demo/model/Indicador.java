package com.agora.demo.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Clase que representa un Indicador en el sistema.
 * Contiene información como el ID, nombre, descripción y valor.
 */
@Data // Genera getters, setters, toString, equals, y hashCode
@AllArgsConstructor // Genera un constructor con todos los argumentos
@NoArgsConstructor // Genera un constructor sin argumentos
public class Indicador {
    private String id;
    private String nombre;
    private String descripcion;
    private String valor;
}