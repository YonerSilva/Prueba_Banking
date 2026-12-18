package com.prueba.cuentas.infrastructure.persistence;

import com.prueba.cuentas.domain.model.MovimientoEntity;
import com.prueba.cuentas.domain.port.MovimientoRepository;
import java.time.LocalDateTime;
import java.util.*;
import org.springframework.stereotype.Repository;

/**
 * Adapta Spring Data al puerto de persistencia de movimientos.
 *
 * @author Yoner Silva
 */
@Repository
public class MovimientoRepositoryAdapter implements MovimientoRepository {
	private final SpringDataMovimientoRepository springMovimientoRepository;

	public MovimientoRepositoryAdapter(SpringDataMovimientoRepository springMovimientoRepository) {
		this.springMovimientoRepository = springMovimientoRepository;
	}

	public MovimientoEntity guardar(MovimientoEntity movimiento) {
		return springMovimientoRepository.save(movimiento);
	}

	public Optional<MovimientoEntity> buscarPorId(Long id) {
		return springMovimientoRepository.findById(id);
	}

	public List<MovimientoEntity> listar() {
		return springMovimientoRepository.findAll();
	}

	public List<MovimientoEntity> buscarPorCuentaOrdenados(Long numeroCuenta) {
		return springMovimientoRepository.findByNumeroCuentaOrderByFechaAscIdAsc(numeroCuenta);
	}

	public List<MovimientoEntity> buscarPorCuentasYRango(List<Long> ids, LocalDateTime desde, LocalDateTime hasta) {
		return springMovimientoRepository.findByNumeroCuentaInAndFechaBetweenOrderByFechaAsc(ids, desde, hasta);
	}
}
