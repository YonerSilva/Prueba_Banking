package com.prueba.cuentas.api;

import com.prueba.cuentas.api.dto.CuentaRequestDTO;
import com.prueba.cuentas.api.dto.CuentaResponseDTO;
import com.prueba.cuentas.api.dto.EstadoRequestDTO;
import com.prueba.cuentas.application.CuentaServiceImpl;
import com.prueba.cuentas.domain.model.CuentaEntity;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/**
 * Expone los endpoints REST para administrar cuentas.
 *
 * @author Yoner Silva
 */
@RestController
@RequestMapping("/api/cuentas")
public class CuentaController {
	@Autowired
	private CuentaServiceImpl cuentaService;

	public CuentaController(CuentaServiceImpl cuentaService) {
		this.cuentaService = cuentaService;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public CuentaResponseDTO crear(@Valid @RequestBody CuentaRequestDTO request) {
		return CuentaResponseDTO.desde(cuentaService.crear(toDomain(request), request.usuario()));
	}

	@GetMapping
	public List<CuentaResponseDTO> listar() {
		return cuentaService.listar().stream().map(CuentaResponseDTO::desde).toList();
	}

	@GetMapping("/{numero}")
	public CuentaResponseDTO obtener(@PathVariable Long numero) {
		return CuentaResponseDTO.desde(cuentaService.obtener(numero));
	}

	@PutMapping("/{numero}")
	public CuentaResponseDTO actualizar(@PathVariable Long numero, @Valid @RequestBody CuentaRequestDTO request) {
		return CuentaResponseDTO.desde(cuentaService.actualizar(numero, toDomain(request), request.usuario()));
	}

	@PatchMapping("/{numero}/estado")
	public CuentaResponseDTO cambiarEstado(@PathVariable Long numero, @Valid @RequestBody EstadoRequestDTO request) {
		return CuentaResponseDTO.desde(cuentaService.cambiarEstado(numero, request.estado(), request.usuario()));
	}

	private CuentaEntity toDomain(CuentaRequestDTO request) {
		CuentaEntity cuenta = new CuentaEntity();
		cuenta.setNumeroCuenta(request.numeroCuenta());
		cuenta.setTipoCuenta(request.tipoCuenta());
		cuenta.setSaldoInicial(request.saldoInicial());
		cuenta.cambiarEstado(request.estado());
		cuenta.setSaldoInicial(request.saldoInicial());
		cuenta.setClienteId(request.clienteId());
		return cuenta;
	}
}
