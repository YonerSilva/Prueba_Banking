package com.prueba.cuentas.api;

import com.prueba.cuentas.api.dto.MovimientoRequestDTO;
import com.prueba.cuentas.api.dto.MovimientoResponseDTO;
import com.prueba.cuentas.application.MovimientoServiceImpl;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/**
 * Expone los endpoints REST de movimientos y reportes.
 *
 * @author Yoner Silva
 */
@RestController
@RequestMapping("/api/movimientos")
public class MovimientoController {
	@Autowired
	private MovimientoServiceImpl movimientoService;

	public MovimientoController(MovimientoServiceImpl movimientoService) {
		this.movimientoService = movimientoService;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public MovimientoResponseDTO registrar(@Valid @RequestBody MovimientoRequestDTO request) {
		return MovimientoResponseDTO.desde(movimientoService.registrar(request.numeroCuenta(), request.tipoMovimiento(),
				request.valor(), request.usuario()));
	}

	@GetMapping
	public List<MovimientoResponseDTO> listar() {
		return movimientoService.listar().stream().map(MovimientoResponseDTO::desde).toList();
	}

	@GetMapping("/{id}")
	public MovimientoResponseDTO obtener(@PathVariable Long id) {
		return MovimientoResponseDTO.desde(movimientoService.obtener(id));
	}

	@PutMapping("/{id}")
	public MovimientoResponseDTO actualizar(@PathVariable Long id, @Valid @RequestBody MovimientoRequestDTO request) {
		return MovimientoResponseDTO
				.desde(movimientoService.actualizar(id, request.numeroCuenta(), request.tipoMovimiento(), request.valor(), request.usuario()));
	}
	
}
