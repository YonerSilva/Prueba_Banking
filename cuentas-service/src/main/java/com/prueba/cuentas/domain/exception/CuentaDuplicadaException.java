package com.prueba.cuentas.domain.exception;

/**
 * Indica que el número de cuenta ya está registrado.
 *
 * @author Yoner Silva
 */
public class CuentaDuplicadaException extends RuntimeException {
	private static final long serialVersionUID = 1L;

	public CuentaDuplicadaException(Long numeroCuenta) {
		super("El número de cuenta ya existe: " + numeroCuenta);
	}
}