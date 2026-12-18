package com.prueba.cuentas.domain.exception;

/**
 * Indica que una operación excede el saldo disponible.
 *
 * @author Yoner Silva
 */
public class SaldoNoDisponibleException extends RuntimeException {
	private static final long serialVersionUID = 1L;

	public SaldoNoDisponibleException() {
		super("Saldo no disponible");
	}
}