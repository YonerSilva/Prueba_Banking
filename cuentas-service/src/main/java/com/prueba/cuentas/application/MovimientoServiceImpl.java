package com.prueba.cuentas.application;

import com.prueba.cuentas.api.dto.EstadoCuentaReporteDTO;
import com.prueba.cuentas.domain.exception.RecursoNoEncontradoException;
import com.prueba.cuentas.domain.model.*;
import com.prueba.cuentas.domain.port.*;
import java.math.BigDecimal;
import java.time.*;
import java.util.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implementa los casos de uso de movimientos y reportes.
 *
 * @author Yoner Silva
 */
@Service
@Transactional
public class MovimientoServiceImpl implements MovimientoService {
	private final CuentaRepository cuentaRepository;
	private final MovimientoRepository movimientoRepository;
	private final ClienteSnapshotRepository clienteSnapRepository;

	public MovimientoServiceImpl(CuentaRepository cuentaRepository, MovimientoRepository movimientoRepository,
			ClienteSnapshotRepository clienteSnapRepository) {
		this.cuentaRepository = cuentaRepository;
		this.movimientoRepository = movimientoRepository;
		this.clienteSnapRepository = clienteSnapRepository;
	}

	public MovimientoEntity registrar(Long numero, TipoMovimiento tipo, BigDecimal valor, String usuario) {
		CuentaEntity cuenta = cuenta(numero);
		if (!cuenta.isEstado())
			throw new IllegalStateException("La cuenta está inactiva");
		BigDecimal valorAplicado = valor.abs();
		if (tipo == TipoMovimiento.RETIRO)
			valorAplicado = valorAplicado.negate();
		cuenta.aplicarMovimiento(valorAplicado);
		cuenta.setUpdatedBy(usuario);
		cuentaRepository.guardar(cuenta);
		
		MovimientoEntity movimiento = new MovimientoEntity();
	    movimiento.setFecha(LocalDateTime.now());
	    movimiento.setTipoMovimiento(tipo);
	    movimiento.setValor(valorAplicado);
	    movimiento.setSaldo(cuenta.getSaldoDisponible());
	    movimiento.setNumeroCuenta(cuenta.getNumeroCuenta());
	    movimiento.setCreatedBy(usuario);
	    
		return movimientoRepository.guardar(movimiento);
	}

	public MovimientoEntity actualizar(Long id, Long numero, TipoMovimiento tipo, BigDecimal valor, String usuario) {
		MovimientoEntity movimiento = obtener(id);
		if (!movimiento.getNumeroCuenta().equals(numero))
			throw new IllegalArgumentException("No se puede cambiar la cuenta del movimiento");
		CuentaEntity cuenta = cuenta(numero);
		BigDecimal valorAplicado = valor.abs();
		if (tipo == TipoMovimiento.RETIRO)
			valorAplicado = valorAplicado.negate();
		movimiento.actualizar(tipo, valorAplicado, movimiento.getSaldo());
		List<MovimientoEntity> movimientos = movimientoRepository.buscarPorCuentaOrdenados(numero);
		BigDecimal saldo = cuenta.getSaldoInicial();
		for (MovimientoEntity actual : movimientos) {
			saldo = saldo.add(actual.getValor());
			if (saldo.signum() < 0)
				throw new com.prueba.cuentas.domain.exception.SaldoNoDisponibleException();
			actual.setSaldo(saldo);
			if (actual.getId().equals(id))
				actual.setUpdatedBy(usuario);
			movimientoRepository.guardar(actual);
		}
		cuenta.setSaldoDisponible(saldo);
		cuenta.setUpdatedBy(usuario);
		cuentaRepository.guardar(cuenta);
		return movimiento;
	}

	@Transactional(readOnly = true)
	public List<MovimientoEntity> listar() {
		return movimientoRepository.listar();
	}

	@Transactional(readOnly = true)
	public MovimientoEntity obtener(Long id) {
		return movimientoRepository.buscarPorId(id)
				.orElseThrow(() -> new RecursoNoEncontradoException("Movimiento no encontrado: " + id));
	}
	
	@Transactional(readOnly = true)
	public EstadoCuentaReporteDTO reporte(LocalDate desde, LocalDate hasta, Long clienteId) {
		if (desde.isAfter(hasta))
			throw new IllegalArgumentException("Rango de fechas inválido");
		
		List<CuentaEntity> lista = cuentaRepository.buscarPorCliente(clienteId);
		List<Long> numeros = lista.stream().map(CuentaEntity::getNumeroCuenta).toList();
		List<MovimientoEntity> registros = numeros.isEmpty() 
			? List.of()
			: movimientoRepository.buscarPorCuentasYRango(numeros, desde.atStartOfDay(), hasta.atTime(LocalTime.MAX));
		
		String nombre = clienteSnapRepository.buscarPorId(clienteId).map(ClienteSnapshotEntity::getNombre).orElse("Cliente " + clienteId);
		
		List<EstadoCuentaReporteDTO.CuentaReporte> detalle = lista.stream().map(
			cuenta -> new EstadoCuentaReporteDTO.CuentaReporte(
				cuenta.getNumeroCuenta(), cuenta.getTipoCuenta(), cuenta.getSaldoInicial(), 
				cuenta.getSaldoDisponible(),cuenta.isEstado(),
				registros.stream().filter(m -> m.getNumeroCuenta().equals(cuenta.getNumeroCuenta())).map(
					m -> new EstadoCuentaReporteDTO.MovimientoReporte(
						m.getFecha(), m.getTipoMovimiento(), m.getValor(), m.getSaldo()
					)
				).toList()
			)
		).toList();
		return new EstadoCuentaReporteDTO(nombre, desde, hasta, detalle);
	}

	private CuentaEntity cuenta(Long numero) {
		return cuentaRepository.buscarPorNumero(numero)
				.orElseThrow(() -> new RecursoNoEncontradoException("Cuenta no encontrada: " + numero));
	}
}
