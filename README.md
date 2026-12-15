# Banco - Prueba técnica
#### REPOSITORIO
REPOSITORIO GIT https://github.com/andrewcr90/devsu.git


Microservicios (Spring Boot 3.4, Java 21, Gradle, PostgreSQL, RabbitMQ, ):

- `clientes-service` (8081): Persona, Cliente
- `cuentas-service` (8082): Cuenta, Movimientos, Reportes

Infraestructura: PostgreSQL 16, RabbitMQ 3.13.

## Infraestructura local
    docker compose up -d

## Collection postman
    se añade coleccion de postman en clientes/resources/devsu.postman_collection


## Desplegar (requisitos: Docker y Docker Compose)

```bash
docker compose up --build -d      # construye las imágenes y levanta todo
docker compose ps                
```
La primera vez, PostgreSQL ejecuta `BaseDatos.sql` (crea `clientes_db` y `cuentas_db` con esquema y datos de ejemplo). Los servicios arrancan solo cuando Postgres y RabbitMQ están saludables.
 Swagger clientes | http://localhost:8081/swagger-ui.html |
 Swagger cuentas | http://localhost:8082/swagger-ui.html |
 Panel RabbitMQ | http://localhost:15672 (usuario `banco`, clave `banco`) 


**clientes-service** · `/api/clientes` (el identificador de ruta es la *identificación*)

| POST | `/api/clientes` | Crear (genera `clienteId`) |
| GET | `/api/clientes` · `/api/clientes/{identificacion}` | Listar / consultar |
| PUT | `/api/clientes/{identificacion}` | Reemplazo completo |
| PATCH | `/api/clientes/{identificacion}` | Actualización parcial |
| PATCH | `/api/clientes/{identificacion}/contrasena` | Cambiar contraseña |
| DELETE | `/api/clientes/{identificacion}`

**cuentas-service**

| POST / GET / PUT / PATCH | `/api/cuentas` · `/api/cuentas/{numeroCuenta}` | Crear, leer y actualizar cuentas |
| POST | `/api/movimientos` | Registrar movimiento: `valor`
| GET | `/api/movimientos[?numeroCuenta=]` · `/api/movimientos/{id}` | Consultar movimientos |
| PATCH | `/api/movimientos/{id}` | Solo la descripción  |
| GET | `/api/reportes?fecha=yyyy-MM-dd,yyyy-MM-dd&cliente={identificacion}` |