# Pastelería 1000 Sabores — Backend

API REST de la tienda Pastelería 1000 Sabores. Spring Boot 3.5 + Spring Data JPA +
Spring Security/JWT, con MariaDB y documentación Swagger.

## Requisitos

- JDK 21+
- Maven 3.9+ (o Docker)
- MariaDB en `localhost:3306` (o Docker)

## Base de datos

```bash
docker run -d --name pasteleria-db \
  -e MARIADB_ROOT_PASSWORD=root -e MARIADB_DATABASE=pasteleria \
  -p 3306:3306 mariadb:11
```

## Ejecutar

```bash
DB_URL=jdbc:mariadb://localhost:3306/pasteleria DB_USER=root DB_PASSWORD=root \
  mvn spring-boot:run
```

- API: `http://localhost:8080/api/v1`
- Swagger: `http://localhost:8080/swagger-ui/index.html`

## Pruebas

```bash
mvn test
```

Usa el perfil `test` con H2 en memoria (7 casos JUnit).

## Cuentas de prueba

| Rol | Correo | Clave |
| --- | --- | --- |
| Administrador | `admin@duoc.cl` | `123456` |
| Vendedor | `vendedor@duoc.cl` | `123456` |
| Cliente | `cliente@gmail.com` | `123456` |

## Endpoints principales

```
POST   /api/v1/auth/registro
POST   /api/v1/auth/login
POST   /api/v1/auth/renovar
GET    /api/v1/productos
GET    /api/v1/categorias
POST   /api/v1/boletas
POST   /api/v1/mensajes
GET    /api/v1/usuarios        (ADMIN)
```

El detalle completo está disponible en Swagger.
