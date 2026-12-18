package com.prueba.cuentas.domain.exception;

/**
 * Indica que no se encontró el recurso solicitado.
 *
 * @author Yoner Silva
 */
public class RecursoNoEncontradoException extends RuntimeException {
	private static final long serialVersionUID = 1L;

	public RecursoNoEncontradoException(String message) {
		super(message);
	}
}