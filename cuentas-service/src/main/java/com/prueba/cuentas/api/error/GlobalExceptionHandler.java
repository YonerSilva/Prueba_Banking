package com.prueba.cuentas.api.error;

import com.prueba.cuentas.domain.exception.CuentaDuplicadaException;
import com.prueba.cuentas.domain.exception.RecursoNoEncontradoException;
import com.prueba.cuentas.domain.exception.SaldoNoDisponibleException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

/**
 * Convierte errores de la API de clientes en respuestas HTTP.
 *
 * @author Yoner Silva
 */
@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(SaldoNoDisponibleException.class)
	@ResponseStatus(HttpStatus.UNPROCESSABLE_ENTITY)
	public ApiError saldo(SaldoNoDisponibleException e) {
		return ApiError.of(422, e.getMessage());
	}

	@ExceptionHandler(RecursoNoEncontradoException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public ApiError noEncontrado(RecursoNoEncontradoException e) {
		return ApiError.of(404, e.getMessage());
	}

	@ExceptionHandler({ IllegalArgumentException.class, MethodArgumentNotValidException.class })
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public ApiError solicitudInvalida(Exception e) {
		return ApiError.of(400, e instanceof IllegalArgumentException ? e.getMessage() : "Solicitud inválida");
	}

	@ExceptionHandler(HttpMessageNotReadableException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public ApiError mensajeInvalido(HttpMessageNotReadableException e) {
		if (e.getMessage() != null && e.getMessage().contains("TipoMovimiento"))
			return ApiError.of(400, "Tipo de movimiento inválido. Debe ser DEPOSITO o RETIRO");
		return ApiError.of(400, "Solicitud inválida");
	}

	@ExceptionHandler(CuentaDuplicadaException.class)
	@ResponseStatus(HttpStatus.CONFLICT)
	public ApiError cuentaDuplicada(CuentaDuplicadaException e) {
		return ApiError.of(409, e.getMessage());
	}

	@ExceptionHandler(IllegalStateException.class)
	@ResponseStatus(HttpStatus.CONFLICT)
	public ApiError estadoInvalido(IllegalStateException e) {
		return ApiError.of(409, e.getMessage());
	}

	@ExceptionHandler(DataIntegrityViolationException.class)
	@ResponseStatus(HttpStatus.CONFLICT)
	public ApiError conflicto() {
		return ApiError.of(409, "Conflicto de integridad de datos");
	}
}
