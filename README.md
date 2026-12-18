# Plataforma bancaria

Dos microservicios Java 21 / Spring Boot 3.5.16, PostgreSQL y RabbitMQ. Clientes publica eventos de alta, actualización y baja; Cuentas mantiene una proyección local del cliente para evitar llamadas síncronas entre servicios. Los servicios comparten esquema relacional y el broker desacopla la propagación de datos de cliente.

## Organización del código

Cada microservicio separa `domain` (modelos, puertos y excepciones), `application` (casos de uso), `infrastructure` (adaptadores JPA y RabbitMQ) y `api` (controladores, DTOs y manejo de errores). Los controladores convierten solicitudes a modelos de dominio y no acceden directamente a Spring Data.

## Arranque

Requiere Docker Desktop con Compose. Desde la raíz:

```powershell
docker compose up --build
```

- Clientes: `http://localhost:8081/api/clientes`
- Cuentas: `http://localhost:8082/api/cuentas`
- Movimientos: `http://localhost:8082/api/movimientos`
- Reporte: `GET http://localhost:8082/api/reportes?desde=2022-02-01&hasta=2022-02-28&cliente=1`
- RabbitMQ management: `http://localhost:15672` (`banking` / `banking` en Docker; `guest` / `guest` al ejecutar RabbitMQ localmente).

La base se inicializa con `BaseDatos.sql`; para reinicializarla, elimine el volumen `postgres_data` con `docker compose down -v` y vuelva a iniciar. Las variables `DB_URL`, `DB_USER`, `DB_PASSWORD`, `RABBIT_HOST`, `RABBIT_PORT`, `RABBIT_USER`, `RABBIT_PASSWORD`, `SERVER_PORT` y `DDL_AUTO` son externalizables.

## API

Clientes ofrece POST/GET/PUT/PATCH/DELETE. Cuentas ofrece POST/GET/PUT y PATCH de estado. Movimientos ofrece POST/GET/PUT para registrar, consultar y actualizar operaciones. Los importes son decimales: positivo para abono y negativo para retiro. Saldo insuficiente responde HTTP 422 con `{"status":422,"error":"Saldo no disponible"}`. El reporte usa fechas ISO (`desde`, `hasta`) y `cliente` como identificador.

Importe en Postman la colección `postman/Banca.postman_collection.json`. Ajuste `clienteId` y `numeroCuenta` en variables al crear registros.

## Importación en Spring Tools Suite

En STS selecciona **File > Import > Maven > Existing Maven Projects**, elige la carpeta raíz que contiene el POM agregador y confirma ambos módulos. Después, ejecuta **Run As > Maven install** sobre el proyecto raíz. El JDK configurado debe ser Java 21.

## Pruebas

Desde la raíz, con JDK 21 y Maven:

```powershell
mvn test
```

Incluye prueba unitaria del dominio Cliente y prueba de integración de persistencia JPA con H2.

## Construcción individual

El Dockerfile multi-stage recibe el argumento `SERVICE` (clientes-service o cuentas-service). Compose construye ambos servicios junto con PostgreSQL y RabbitMQ. El esquema compartido simplifica el ejercicio; en una evolución, separar bases por servicio y aplicar outbox/idempotencia mejora aislamiento y resiliencia.
