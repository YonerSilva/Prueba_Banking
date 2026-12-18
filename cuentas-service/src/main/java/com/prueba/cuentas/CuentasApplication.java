package com.prueba.cuentas;

import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.*;

/**
 * Punto de entrada del microservicio de cuentas y movimientos.
 *
 * @author Yoner Silva
 */
@SpringBootApplication
public class CuentasApplication {
  public static void main(String[] a) {
    SpringApplication.run(CuentasApplication.class, a);
  }
}
