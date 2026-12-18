package com.prueba.clientes.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Representa la solicitud para cambiar un estado.
 *
 * @author Yoner Silva
 */
public record EstadoRequestDTO(
	@NotNull Boolean estado,
    @NotNull @NotBlank String usuario
) {}