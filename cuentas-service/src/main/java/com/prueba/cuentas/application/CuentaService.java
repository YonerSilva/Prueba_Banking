package com.prueba.cuentas.application;

import com.prueba.cuentas.domain.model.CuentaEntity;
import java.util.List;

public interface CuentaService {
  public CuentaEntity crear(CuentaEntity cuenta, String usuario);

  public List<CuentaEntity> listar();

  public CuentaEntity obtener(Long numeroCuenta);

  public CuentaEntity actualizar(Long numeroCuenta, CuentaEntity cuenta_update, String usuario);

  public CuentaEntity cambiarEstado(Long numeroCuenta, boolean estado, String usuario);
}
