# Sistema de Reservas - CoworkLima S.A.C.

**Alumno:** Luis Albitres Melendez

**Curso:** Spring Boot Core (Nivel 2)

**Link repositorio:** https://github.com/luisenalbitres-web/cowork-api

## Cómo ejecutar el proyecto
Ejecutar el siguiente comando en la terminal desde la raíz del proyecto:
`./mvnw spring-boot:run`

El servidor arrancará en `http://localhost:9090`.

## Responsabilidad de las Capas
* **Controller:** Puerta de entrada HTTP. Recibe peticiones JSON, maneja los @PathVariables / @RequestParams y devuelve Status Codes (200, 201). Delega todo el cálculo al Service.
* **Service:** Cerebro de la aplicación. Ejecuta validaciones (ej. estado de reservas), aplica reglas de negocio y coordina las operaciones entre la base de datos y la vista.
* **Repository:** Capa de persistencia. Se encarga únicamente de guardar, buscar y eliminar datos (en este caso simulado con listas en memoria).
* **Mapper & DTO:** Los DTOs (Records) protegen los datos sensibles de las entidades y estructuran el JSON. El Mapper traduce objetos Model a DTOs y viceversa.

## Endpoints de la API

### Salas
* `GET /api/salas` - Listar todas las salas
* `GET /api/salas/{id}` - Obtener sala por ID
* `POST /api/salas` - Crear sala
* `PUT /api/salas/{id}` - Actualizar sala
* `DELETE /api/salas/{id}` - Eliminar sala (borra reservas en cascada)

### Reservas
* `GET /api/reservas` - Listar (con filtros opcionales: estado, fecha, salaId)
* `GET /api/reservas/{id}` - Obtener reserva por ID
* `GET /api/reservas/sala/{salaId}` - Listar reservas por ID de sala
* `POST /api/reservas` - Crear reserva (inicia PENDIENTE)
* `PUT /api/reservas/{id}/estado` - Cambiar estado (solo PENDIENTE, CONFIRMADA, CANCELADA)
* `DELETE /api/reservas/{id}` - Eliminar reserva
* `POST /api/reservas/{id}/comprobante` - Subir archivo PDF (Requiere Header X-Cliente-Id)

## Evidencias de Pruebas (Postman)

### 1. Información de la Aplicación (/api/info)
![Prueba de Arranque](docs/01_api_info.png)

### 2. Registro de una Nueva Sala
![Crear Sala](docs/02_crear_sala.png)

### 3. Listado Completo de Salas
![Listar Salas](docs/03_listar_salas.png)

### 4. Actualizar Datos de una Sala 
![Crear Reserva](docs/04_actualizar_sala.png)

### 5. Registro de una Reserva (Estado Inicial PENDIENTE)
![Crear Reserva](docs/05_crear_reserva.png)

### 6. Confirmar Reserva (Nuevo Estado Confirmada)
![Subir Comprobante](docs/06_confirmar_reserva.png)

### 7. Subida de Comprobante (MultipartFile & Header)
![Subir Comprobante](docs/07_subir_comprobante.png)

### 8. Eliminar Sala 
![Subir Comprobante](docs/08_eliminar_sala.png)