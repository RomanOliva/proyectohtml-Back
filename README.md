# 🛒 Basura Ki'teer: Backend de la Tienda Online

**Basura Ki'teer** es la API REST de una tienda online inspirada en Warframe Market, una parodia que vende los ítems menos usados del juego: mods, arcanos y piezas de armas. Permite gestionar el catálogo de productos y categorías, registrar usuarios con distintos roles y procesar compras con control de stock, protegido mediante autenticación JWT.

Evaluación Parcial 3 — DSY1104 Desarrollo Fullstack II.

## 🏗️ Arquitectura del Sistema

El backend sigue una arquitectura en capas sobre Spring Boot, desplegada en la nube y conectada a una base de datos PostgreSQL administrada. El frontend (React + Vite) consume la API mediante peticiones HTTP con tokens JWT.

### Capas implementadas

- **Controller:** expone los endpoints REST y valida los datos de entrada.
- **Service:** aplica las reglas de negocio (stock, precios, permisos y emisión de boletas).
- **Repository:** acceso a datos con Spring Data JPA.
- **Model:** entidades JPA (usuarios, categorías, ítems, boletas y detalles).
- **DTO:** objetos de entrada y salida de la API.
- **Assembler:** conversión de entidades a DTO con Spring HATEOAS.
- **Config:** seguridad, filtro JWT, CORS, Swagger y datos iniciales.

### Módulos funcionales

- **Autenticación:** registro, inicio de sesión y renovación de token.
- **Catálogo:** gestión de productos, ítems y categorías.
- **Ventas:** emisión de boletas con descuento automático de stock.
- **Historial:** compras propias del cliente y listado general para administración.

## 🛠️ Tecnologías Utilizadas

- **Backend:** Java 21, Spring Boot 4.0.6, Spring Security, Spring HATEOAS.
- **Seguridad:** JWT y contraseñas cifradas con BCrypt.
- **Persistencia:** PostgreSQL en Neon (producción) y H2 en memoria (desarrollo).
- **Documentación:** Swagger UI (springdoc-openapi).
- **Despliegue:** Docker y Render.
- **Herramientas:** Maven, Postman, Git/GitHub.

## ☁️ Despliegue en la Nube

El backend está publicado en **Render** con el `Dockerfile` del repositorio y conectado a **Neon** (PostgreSQL).

- **API:** https://proyectohtml-back-2.onrender.com
- **Swagger:** https://proyectohtml-back-2.onrender.com/swagger-ui.html
- **Frontend:** https://github.com/RomanOliva/proyectohtml-Front

> Al usar el plan gratuito de Render, si el servicio estuvo inactivo la primera petición puede tardar cerca de un minuto.

## 🚀 Despliegue Local

Para ejecutar el backend en tu equipo solo necesitas **Java 21**. No hace falta instalar Maven, porque el proyecto incluye el wrapper `mvnw`.

1. **Clona el repositorio:**

   ```bash
   git clone https://github.com/RomanOliva/proyectohtml-Back.git
   cd proyectohtml-Back
   ```

2. **Lanza la aplicación con el perfil local** (base H2 en memoria con datos de prueba):

   Windows (PowerShell):

   ```powershell
   $env:SPRING_PROFILES_ACTIVE="local"
   .\mvnw spring-boot:run
   ```

   Linux / macOS / Git Bash:

   ```bash
   SPRING_PROFILES_ACTIVE=local ./mvnw spring-boot:run
   ```

3. **Acceso a servicios:**

   - API: http://localhost:8080
   - Swagger: http://localhost:8080/swagger-ui.html

4. **Usuarios de prueba:**

   | Rol | Correo | Contraseña |
   |---|---|---|
   | ADMIN | `admin@test.cl` | `admin123` |
   | VENDEDOR | `vendedor@test.cl` | `vendedor123` |
   | CLIENTE | `cliente@test.cl` | `cliente123` |

Para conectarlo a PostgreSQL se usan las variables de entorno `PGHOST`, `PGDATABASE`, `PGUSER`, `PGPASSWORD`, `PGSSLMODE`, `JWT_SECRET`, `CORS_ORIGINS`, `ADMIN_CORREO`, `ADMIN_PASSWORD` y `DDL_AUTO`.

## 🔐 Seguridad y Roles

Las rutas protegidas requieren el header `Authorization: Bearer <token>`, que se obtiene en `POST /api/v1/auth/login`.

| Rol | Permisos |
|---|---|
| ADMIN | Acceso total: gestiona productos, ítems y categorías |
| VENDEDOR | Ve productos y todas las órdenes |
| CLIENTE | Ve productos, compra y revisa sus compras |

## 📡 Endpoints Principales

| Método | Ruta | Acceso |
|---|---|---|
| POST | `/api/v1/auth/register` · `/login` | Público |
| POST | `/api/v1/auth/refresh` | Con sesión |
| GET | `/api/v1/productos` · `/items` · `/categorias` | Público |
| POST / PUT / PATCH / DELETE | `/api/v1/productos` · `/items` · `/categorias` | ADMIN |
| POST | `/api/v1/boletas` | Con sesión |
| GET | `/api/v1/boletas/mias` | Con sesión |
| GET | `/api/v1/boletas` | ADMIN, VENDEDOR |

El detalle completo de cada endpoint está disponible en Swagger.

## 📦 Estructura del Repositorio

```plaintext
├── src/main/java/com/example/ms_warframe/
│   ├── assembler/        # Conversión entidad → DTO (HATEOAS)
│   ├── config/           # Seguridad, JWT, CORS, Swagger, datos iniciales
│   ├── controller/       # Endpoints REST
│   ├── DTO/              # Objetos de entrada y salida
│   ├── exception/        # Excepciones y manejador global de errores
│   ├── model/            # Entidades JPA
│   ├── repository/       # Acceso a datos
│   └── service/          # Lógica de negocio
├── src/main/resources/
│   ├── application.yml         # Configuración de producción
│   └── application-local.yml   # Perfil local con H2
├── Dockerfile            # Imagen para el despliegue en Render
└── pom.xml               # Dependencias Maven
```

## 🧪 Pruebas

```bash
./mvnw test
```

En Windows: `.\mvnw test`. Las pruebas usan el perfil local, así que no necesitan base de datos externa.

## ✒️ Guía de Trabajo Git

Utiliza estos comandos en la terminal para mantener el proyecto sincronizado:

- **Crear una rama para tu cambio:** `git checkout -b nombre-de-la-rama`
- **Preparar archivos:** `git add .`
- **Confirmar cambios:** `git commit -m "Descripción de tu avance"`
- **Traer cambios de compañeros:** `git pull origin main`
- **Subir tu rama:** `git push origin nombre-de-la-rama`
- **Integrar:** abre un Pull Request en GitHub hacia `main`.

## 👥 Autores

- Roman Oliva
- Steven Peralta
- Gerardo Silva

*Proyecto Académico - 2026.*
