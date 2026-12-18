package com.prueba.clientes.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

/**
 * Define los datos personales compartidos por las personas.
 *
 * @author Yoner Silva
 */
@MappedSuperclass
@Data
public abstract class Persona {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank
	@Column(nullable = false)
	private String nombre;

	@NotBlank
	@Column(nullable = false)
	private String genero;

	@NotNull
	@PositiveOrZero
	@Column(nullable = false)
	private Integer edad;

	@NotBlank
	@Column(nullable = false, unique = true)
	private String identificacion;

	@NotBlank
	@Column(nullable = false)
	private String direccion;

	@NotBlank
	@Column(nullable = false)
	private String telefono;

	protected void actualizarPersona(String nombre, String genero, Integer edad, String identificacion,
			String direccion, String telefono) {
		this.nombre = nombre;
		this.genero = genero;
		this.edad = edad;
		this.identificacion = identificacion;
		this.direccion = direccion;
		this.telefono = telefono;
	}
}
