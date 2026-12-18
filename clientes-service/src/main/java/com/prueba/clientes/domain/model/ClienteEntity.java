package com.prueba.clientes.domain.model;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.LastModifiedBy;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * Representa al cliente y sus reglas de estado.
 *
 * @author Yoner Silva
 */
@Entity
@Table(name = "clientes")
@Data
public class ClienteEntity extends Persona {
	@NotBlank
	@Column(nullable = false)
	private String contrasena;

	@Column(nullable = false)
	private boolean estado;

	/* Para administrar la auditoria */
	@CreationTimestamp
	@Column(name = "created_at", updatable = false)
	private LocalDateTime createdAt;

	@UpdateTimestamp
	@Column(name = "updated_at")
	private LocalDateTime updatedAt;

	@CreatedBy
	@Column(name = "created_by", updatable = false, length = 100)
	private String createdBy;

	@LastModifiedBy
	@Column(name = "updated_by", length = 100)
	private String updatedBy;
	/* Para administrar la auditoria */

	public void actualizar(
		String nombre, String genero, Integer edad, String identificacion, String direccion,
		String telefono, String contrasena, boolean estado
	) {
		actualizarPersona(nombre, genero, edad, identificacion, direccion, telefono);
		this.contrasena = contrasena;
		this.estado = estado;
	}

	public void cambiarEstado(boolean estado) {
		this.estado = estado;
	}
}
