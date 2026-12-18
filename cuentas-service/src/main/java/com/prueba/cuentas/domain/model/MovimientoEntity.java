package com.prueba.cuentas.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.LastModifiedBy;

import lombok.Data;

/**
 * Representa un movimiento registrado en una cuenta.
 *
 * @author Yoner Silva
 */
@Entity
@Table(name = "movimientos")
@Data
public class MovimientoEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotNull
	@Column(nullable = false)
	private LocalDateTime fecha;

	@NotNull
	@Enumerated(EnumType.STRING)
	@Column(name = "tipo_movimiento", nullable = false, length = 20)
	private TipoMovimiento tipoMovimiento;

	@NotNull
	@Column(nullable = false, precision = 19, scale = 2)
	private BigDecimal valor;

	@NotNull
	@Column(nullable = false, precision = 19, scale = 2)
	private BigDecimal saldo;

	@NotNull
	@Column(name = "numero_cuenta", nullable = false)
	private Long numeroCuenta;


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

	public void actualizar(TipoMovimiento tipo, BigDecimal valor, BigDecimal saldo) {
		tipoMovimiento = tipo;
		this.valor = valor;
		this.saldo = saldo;
	}
}
