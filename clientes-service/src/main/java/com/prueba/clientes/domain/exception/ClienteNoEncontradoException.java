package com.prueba.clientes.domain.exception;

/**
 * Indica que no existe el cliente solicitado.
 *
 * @author Yoner Silva
 */
public class ClienteNoEncontradoException extends RuntimeException {
	private static final long serialVersionUID = 1L;

	public ClienteNoEncontradoException(Long id) {
		super("Cliente no encontrado: " + id);
	}
}
