package com.prueba.cuentas.domain.model;

import com.prueba.cuentas.domain.exception.SaldoNoDisponibleException;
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
 * Representa una cuenta y aplica sus reglas de saldo.
 *
 * @author Yoner Silva
 */
@Entity
@Table(name = "cuentas")
@Data
public class CuentaEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "numero_cuenta", nullable = false, unique = true)
	private Long numeroCuenta;

	@NotBlank
	@Column(name = "tipo_cuenta", nullable = false)
	private String tipoCuenta;

	@NotNull
	@DecimalMin("0.00")
	@Column(name = "saldo_inicial", nullable = false, precision = 19, scale = 2)
	private BigDecimal saldoInicial;

	@NotNull
	@Column(name = "saldo_disponible", nullable = false, precision = 19, scale = 2)
	private BigDecimal saldoDisponible;

	@Column(nullable = false)
	private boolean estado;

	@NotNull
	@Column(name = "cliente_id", nullable = false)
	private Long clienteId;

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

	public void actualizar(String tipoCuenta, BigDecimal saldoInicial, boolean estado, Long clienteId) {
		this.tipoCuenta = tipoCuenta;
		this.saldoInicial = saldoInicial;
		this.estado = estado;
		this.clienteId = clienteId;
	}

	public void cambiarEstado(boolean estado) {
		this.estado = estado;
	}

	public void aplicarMovimiento(BigDecimal valor) {
		BigDecimal saldoNuevo = saldoDisponible.add(valor);
		if (saldoNuevo.signum() < 0)
			throw new SaldoNoDisponibleException();
		saldoDisponible = saldoNuevo;
	}
}