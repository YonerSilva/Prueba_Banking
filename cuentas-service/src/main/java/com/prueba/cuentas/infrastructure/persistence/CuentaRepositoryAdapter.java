package com.prueba.cuentas.infrastructure.persistence;

import com.prueba.cuentas.domain.model.CuentaEntity;
import com.prueba.cuentas.domain.port.CuentaRepository;
import java.util.*;
import org.springframework.stereotype.Repository;

/**
 * Adapta Spring Data al puerto de persistencia de cuentas.
 *
 * @author Yoner Silva
 */
@Repository
public class CuentaRepositoryAdapter implements CuentaRepository {
	private final SpringDataCuentaRepository springCuentaRepository;

	public CuentaRepositoryAdapter(SpringDataCuentaRepository springCuentaRepository) {
		this.springCuentaRepository = springCuentaRepository;
	}

	public CuentaEntity guardar(CuentaEntity cuenta) {
		return springCuentaRepository.save(cuenta);
	}

	public Optional<CuentaEntity> buscarPorNumero(Long numeroCuenta) {
		return springCuentaRepository.findByNumeroCuenta(numeroCuenta);
	}

	public List<CuentaEntity> listar() {
		return springCuentaRepository.findAll();
	}

	public List<CuentaEntity> buscarPorCliente(Long id) {
		return springCuentaRepository.findByClienteId(id);
	}
}
