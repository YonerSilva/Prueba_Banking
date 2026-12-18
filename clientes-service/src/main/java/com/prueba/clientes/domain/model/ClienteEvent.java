package com.prueba.clientes.domain.model;

/**
 * Transporta los cambios de cliente entre microservicios.
 *
 * @author Yoner Silva
 */
public record ClienteEvent(Long id, String nombre, boolean estado, Accion accion) {
	public enum Accion {
		UPSERT, DELETE
	}
}
