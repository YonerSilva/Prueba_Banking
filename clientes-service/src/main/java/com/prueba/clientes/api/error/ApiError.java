package com.prueba.clientes.api.error;

import java.time.Instant;

/**
 * Representa una respuesta estructurada de error.
 *
 * @author Yoner Silva
 */
public record ApiError(Instant timestamp, int status, String error) {
	public static ApiError of(int status, String message) {
		return new ApiError(Instant.now(), status, message);
	}
}