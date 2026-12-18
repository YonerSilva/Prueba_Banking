package com.prueba.cuentas.application;

import com.prueba.cuentas.domain.exception.CuentaDuplicadaException;
import com.prueba.cuentas.domain.exception.RecursoNoEncontradoException;
import com.prueba.cuentas.domain.model.CuentaEntity;
import com.prueba.cuentas.domain.port.ClienteSnapshotRepository;
import com.prueba.cuentas.domain.port.CuentaRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Define los casos de uso para administrar cuentas.
 *
 * @author Yoner Silva
 */
@Service
@Transactional
public class CuentaServiceImpl implements CuentaService {
	private final CuentaRepository cuentaRepository;
	private final ClienteSnapshotRepository clienteSnapshotRepository;

	public CuentaServiceImpl(CuentaRepository cuentaRepository, ClienteSnapshotRepository clienteSnapshotRepository) {
		this.cuentaRepository = cuentaRepository;
		this.clienteSnapshotRepository = clienteSnapshotRepository;
	}

	public CuentaEntity crear(CuentaEntity cuenta, String usuario) {
		var cliente = clienteSnapshotRepository.buscarPorId(cuenta.getClienteId())
				.orElseThrow(() -> new RecursoNoEncontradoException("Cliente no encontrado: " + cuenta.getClienteId()));
		if (!cliente.isEstado())
			throw new IllegalStateException("No se pueden crear cuentas para un cliente inactivo: " + cuenta.getClienteId());
		if (cuentaRepository.buscarPorNumero(cuenta.getNumeroCuenta()).isPresent())
			throw new CuentaDuplicadaException(cuenta.getNumeroCuenta());
		cuenta.setSaldoDisponible(cuenta.getSaldoInicial());
		cuenta.setCreatedBy(usuario);
		return cuentaRepository.guardar(cuenta);
	}

	@Transactional(readOnly = true)
	public List<CuentaEntity> listar() {
		return cuentaRepository.listar();
	}

	@Transactional(readOnly = true)
	public CuentaEntity obtener(Long numeroCuenta) {
		return cuentaRepository.buscarPorNumero(numeroCuenta)
				.orElseThrow(() -> new RecursoNoEncontradoException("Cuenta no encontrada: " + numeroCuenta));
	}

	public CuentaEntity actualizar(Long numeroCuenta, CuentaEntity cuenta_update, String usuario) {
		CuentaEntity cuenta = obtener(numeroCuenta);
		cuenta.actualizar(
			cuenta_update.getTipoCuenta(), cuenta_update.getSaldoInicial(),
			cuenta_update.isEstado(), cuenta_update.getClienteId()
		);
		cuenta.setUpdatedBy(usuario);
		return cuentaRepository.guardar(cuenta);
	}

	public CuentaEntity cambiarEstado(Long numeroCuenta, boolean estado, String usuario) {
		CuentaEntity cuenta = obtener(numeroCuenta);
		cuenta.cambiarEstado(estado);
		cuenta.setUpdatedBy(usuario);
		return cuentaRepository.guardar(cuenta);
	}
}
