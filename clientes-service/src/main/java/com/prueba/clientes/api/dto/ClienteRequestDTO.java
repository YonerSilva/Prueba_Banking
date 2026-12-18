package com.prueba.clientes.api.dto;

import jakarta.validation.constraints.*;

/**
 * Valida los datos recibidos para crear o actualizar clientes.
 *
 * @author Yoner Silva
 */
public record ClienteRequestDTO(
    @NotBlank String nombre,
    @NotBlank String genero,
    @NotNull @PositiveOrZero Integer edad,
    @NotBlank String identificacion,
    @NotBlank String direccion,
    @NotBlank String telefono,
    @NotBlank String contrasena,
    boolean estado,
    @NotNull @NotBlank String usuario
) {}