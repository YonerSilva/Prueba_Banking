package com.prueba.cuentas.domain.model;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.*;
import lombok.Data;

/**
 * Mapea en JPA la proyección local de clientes.
 *
 * @author Yoner Silva
 */
@Entity
@Table(name = "clientes_proyeccion")
@Data
public class ClienteSnapshotEntity {
	@Id
	private Long id;

	@Column(nullable = false)
	private String nombre;

	@Column(nullable = false)
	private boolean estado;
	
	/* Para administrar la auditoria */
	@CreationTimestamp
	@Column(name = "created_at", updatable = false)
	private LocalDateTime createdAt;

	@UpdateTimestamp
	@Column(name = "updated_at")
	private LocalDateTime updatedAt;
	/* Para administrar la auditoria */

	public void actualizar(String nombre, boolean estado) {
		this.nombre = nombre;
		this.estado = estado;
	}
}
