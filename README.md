# API de Franquicias — Prueba Técnica Accenture

REST API reactiva para gestionar franquicias, sucursales y productos. Construida con **Spring Boot 3.3.6 + WebFlux + R2DBC + PostgreSQL 16**, siguiendo **Clean Architecture**.

---

## Requisitos Previos

- **Docker** 24+ y **Docker Compose** v2+
- **Java 21** (solo si vas a correr localmente sin Docker)
- **Maven 3.9+** (solo si vas a correr localmente sin Docker)

---

## Despliegue con Docker (recomendado)

```bash
# 1. Clonar el repositorio
git clone https://github.com/Steward999/api-accenture.git
cd api-accenture

# 2. Construir y levantar los contenedores
docker compose up --build

# La API estará disponible en http://localhost:8080
```

Para detener:
```bash
docker compose down
```

Para detener y eliminar los datos:
```bash
docker compose down -v
```

---

## Despliegue Local (sin Docker)

### 1. Levantar PostgreSQL con Docker

```bash
docker run -d \
  --name franchise_db \
  -e POSTGRES_DB=franchisedb \
  -e POSTGRES_USER=franchise_user \
  -e POSTGRES_PASSWORD=franchise_pass \
  -p 5432:5432 \
  postgres:16-alpine
```

### 2. Construir y ejecutar la aplicación

```bash
./mvnw clean package -DskipTests
java -jar target/franchise-api-1.0.0.jar
```

O directamente con Maven:
```bash
./mvnw spring-boot:run
```

La API estará disponible en `http://localhost:8080`.

---

## Variables de Entorno

| Variable | Descripción | Valor por defecto |
|----------|-------------|-------------------|
| `SPRING_R2DBC_URL` | URL de conexión R2DBC | `r2dbc:postgresql://localhost:5432/franchisedb` |
| `SPRING_R2DBC_USERNAME` | Usuario de BD | `franchise_user` |
| `SPRING_R2DBC_PASSWORD` | Contraseña de BD | `franchise_pass` |
| `SPRING_FLYWAY_URL` | URL JDBC para Flyway | `jdbc:postgresql://localhost:5432/franchisedb` |
| `SPRING_FLYWAY_USER` | Usuario Flyway | `franchise_user` |
| `SPRING_FLYWAY_PASSWORD` | Contraseña Flyway | `franchise_pass` |

---

## Endpoints

### Franquicias

| Método | Path | Descripción |
|--------|------|-------------|
| `POST` | `/api/v1/franchises` | Crear nueva franquicia |
| `PATCH` | `/api/v1/franchises/{franchiseId}/name` | Actualizar nombre de franquicia |
| `GET` | `/api/v1/franchises/{franchiseId}/top-products` | Producto con más stock por sucursal |

### Sucursales

| Método | Path | Descripción |
|--------|------|-------------|
| `POST` | `/api/v1/franchises/{franchiseId}/branches` | Agregar sucursal a una franquicia |
| `PATCH` | `/api/v1/branches/{branchId}/name` | Actualizar nombre de sucursal |

### Productos

| Método | Path | Descripción |
|--------|------|-------------|
| `POST` | `/api/v1/branches/{branchId}/products` | Agregar producto a una sucursal |
| `DELETE` | `/api/v1/branches/{branchId}/products/{productId}` | Eliminar producto |
| `PATCH` | `/api/v1/products/{productId}/stock` | Modificar stock |
| `PATCH` | `/api/v1/products/{productId}/name` | Actualizar nombre de producto |

---

## Ejemplos de Uso

### Crear una franquicia
```bash
curl -X POST http://localhost:8080/api/v1/franchises \
  -H "Content-Type: application/json" \
  -d '{"name": "Franquicia Norte"}'
```
```json
{"id": "3fa85f64-5717-4562-b3fc-2c963f66afa6", "name": "Franquicia Norte"}
```

### Agregar sucursal
```bash
curl -X POST http://localhost:8080/api/v1/franchises/{franchiseId}/branches \
  -H "Content-Type: application/json" \
  -d '{"name": "Sucursal Centro"}'
```

### Agregar producto
```bash
curl -X POST http://localhost:8080/api/v1/branches/{branchId}/products \
  -H "Content-Type: application/json" \
  -d '{"name": "Producto A", "stock": 100}'
```

### Consultar productos con más stock por sucursal
```bash
curl http://localhost:8080/api/v1/franchises/{franchiseId}/top-products
```
```json
[
  {
    "branchId": "uuid",
    "branchName": "Sucursal Centro",
    "productId": "uuid",
    "productName": "Producto A",
    "stock": 100
  }
]
```

### Modificar stock
```bash
curl -X PATCH http://localhost:8080/api/v1/products/{productId}/stock \
  -H "Content-Type: application/json" \
  -d '{"stock": 250}'
```

### Eliminar producto
```bash
curl -X DELETE http://localhost:8080/api/v1/branches/{branchId}/products/{productId}
```

---

## Respuestas de Error

```json
{
  "status": 400,
  "error": "Bad Request",
  "message": "Errores de validación",
  "timestamp": "2024-01-15T10:30:00Z",
  "errors": [
    {"field": "name", "message": "El nombre del producto es obligatorio"},
    {"field": "stock", "message": "El stock no puede ser negativo"}
  ]
}
```

| Código | Escenario |
|--------|-----------|
| `400` | Campo inválido o faltante |
| `404` | Recurso no encontrado |
| `409` | Nombre duplicado en el mismo contexto |
| `500` | Error interno |

---

## Arquitectura

El proyecto sigue **Clean Architecture** con cuatro capas bien diferenciadas:

```
domain/          → Entidades, excepciones, interfaces de repositorio (sin dependencias externas)
application/     → Casos de uso, DTOs
infrastructure/  → R2DBC entities, adapters, mappers, migraciones Flyway
presentation/    → Controllers REST, exception handler global
```

### Stack Técnico
- **Spring Boot 3.3.6** + **Spring WebFlux** (programación reactiva)
- **R2DBC + r2dbc-postgresql** (driver reactivo para PostgreSQL)
- **Flyway 10** (migraciones de esquema)
- **PostgreSQL 16** (persistencia)
- **Docker + Docker Compose** (contenedores)
- **Java 21 LTS**

---

## Ejecutar Tests

```bash
./mvnw test
```
