package com.agora.demo.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Clase que representa un Revisor en el sistema.
 * Contiene información como el ID, nombre, usuario de acceso y tipo de usuario.
 */
@Data // Genera getters, setters, toString, equals, y hashCode
@AllArgsConstructor // Genera un constructor con todos los argumentos
@NoArgsConstructor // Genera un constructor sin argumentos
public class Revisor {
    private String id;
    private String nombre;
    private String usuarioAcceso;
    private String tipoUsuario;
}