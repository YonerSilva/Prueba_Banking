package com.prueba.clientes.api.error;

import com.prueba.clientes.domain.exception.ClienteNoEncontradoException;
import org.springframework.amqp.AmqpException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

/**
 * Convierte errores de la API de clientes en respuestas HTTP.
 *
 * @author Yoner Silva
 */
@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(ClienteNoEncontradoException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public ApiError noEncontrado(ClienteNoEncontradoException e) {
		return ApiError.of(404, e.getMessage());
	}

	@ExceptionHandler(AmqpException.class)
	@ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
	public ApiError rabbitNoDisponible() {
		return ApiError.of(503, "No fue posible publicar el evento de cliente en RabbitMQ");
	}

	@ExceptionHandler(DataIntegrityViolationException.class)
	@ResponseStatus(HttpStatus.CONFLICT)
	public ApiError conflicto() {
		return ApiError.of(409, "La identificación ya está registrada");
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public ApiError solicitudInvalida() {
		return ApiError.of(400, "Solicitud inválida");
	}
}