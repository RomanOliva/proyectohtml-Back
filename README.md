# Basura Ki'teer — Backend

API REST en Spring Boot para la tienda online. Evaluación Parcial 3, DSY1104 Desarrollo Fullstack II.

- Frontend: https://github.com/RomanOliva/proyectohtml-Front
- Integrantes: [nombre 1], [nombre 2], [nombre 3]

## Tecnologías

Java 21, Spring Boot 4, Spring Security con JWT, Spring Data JPA, PostgreSQL, Maven.

## Cómo ejecutarlo

### Desarrollo local (sin base de datos externa)

Usa una base H2 en memoria con datos de prueba:

```powershell
$env:SPRING_PROFILES_ACTIVE="local"
mvn spring-boot:run
```

La API queda en `http://localhost:8080`. Los datos se reinician al detenerla.

Usuarios de prueba: `admin@test.cl` / `admin123`, `vendedor@test.cl` / `vendedor123`, `cliente@test.cl` / `cliente123`.

### Con PostgreSQL

Variables de entorno necesarias:

| Variable | Descripción |
|---|---|
| `PGHOST` | Servidor y puerto (ej. `localhost:5432`) |
| `PGDATABASE` | Nombre de la base |
| `PGUSER` / `PGPASSWORD` | Credenciales |
| `PGSSLMODE` | `require` (por defecto) o `disable` en local |
| `JWT_SECRET` | Secreto del JWT, mínimo 32 caracteres |
| `JWT_HORAS` | Duración del token en horas (por defecto 1) |
| `CORS_ORIGINS` | Orígenes permitidos (por defecto `http://localhost:5173`) |
| `ADMIN_CORREO` / `ADMIN_PASSWORD` | Administrador inicial |
| `DDL_AUTO` | `validate` (por defecto) o `update` para crear las tablas |

## Roles

| Rol | Permisos |
|---|---|
| ADMIN | Acceso total |
| VENDEDOR | Ver productos y órdenes |
| CLIENTE | Ver productos y comprar |

## Pruebas

```powershell
mvn test
```