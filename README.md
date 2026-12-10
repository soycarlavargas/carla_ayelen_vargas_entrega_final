# API REST de Artículos

Backend para administrar un catálogo de artículos mediante una API REST. Está desarrollado con Java 17, Spring Boot, Spring Data JPA, Hibernate y MySQL, siguiendo una arquitectura en capas.

## Tecnologías

- Java 17
- Spring Boot 3.2.5
- Maven (Maven Wrapper incluido)
- Spring Web
- Spring Data JPA e Hibernate
- MySQL
- Postman para las pruebas manuales

## Requisitos

- JDK 17 instalado.
- MySQL Server iniciado.
- Una base de datos llamada `articulos_db`.

## Configuración de MySQL

Crear la base de datos antes de iniciar la aplicación:

```sql
CREATE DATABASE articulos_db;
```

La conexión se configura en `src/main/resources/application.properties`. Revisá que la URL, el usuario y la contraseña coincidan con tu instalación local:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/articulos_db?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Si tu usuario de MySQL tiene contraseña, asignala en `spring.datasource.password`. No publiques contraseñas privadas en GitHub. Al iniciar, Hibernate crea o actualiza la tabla `articulo` a partir de la entidad `Articulo`.

## Ejecutar la aplicación

Desde la raíz del proyecto, en Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

La API queda disponible en `http://localhost:8080`. Para detenerla, presioná `Ctrl+C` en la terminal.

## Ejecutar las pruebas

```powershell
.\mvnw.cmd clean test
```

La prueba automatizada actual verifica que Spring Boot pueda cargar el contexto de la aplicación. Las pruebas funcionales de los endpoints se realizan manualmente con Postman.

## Arquitectura

El recorrido de una solicitud es:

```text
Cliente / Postman
        ↓
ArticuloController
        ↓
ArticuloService
        ↓
ArticuloServiceImpl
        ↓
ArticuloRepository
        ↓
MySQL
```

- `model`: entidad `Articulo`, mapeada a la tabla `articulo`.
- `repository`: acceso a datos mediante `JpaRepository`.
- `service`: contrato e implementación de la lógica de artículos.
- `controller`: endpoints REST y respuestas HTTP.

## Endpoints

Base URL: `http://localhost:8080/api/articulos`

### Operaciones CRUD

| Método | Ruta | Descripción | Respuesta esperada |
|---|---|---|---|
| GET | `/api/articulos` | Lista todos los artículos | `200 OK` |
| GET | `/api/articulos/{id}` | Consulta un artículo por ID | `200 OK` o `404 Not Found` |
| POST | `/api/articulos` | Crea un artículo | `201 Created`; `400 Bad Request` si los datos no son válidos |
| PUT | `/api/articulos/{id}` | Actualiza un artículo existente | `200 OK`, `404 Not Found` o `400 Bad Request` |
| DELETE | `/api/articulos/{id}` | Elimina un artículo existente | `204 No Content` o `404 Not Found` |

Ejemplo de cuerpo JSON para crear o actualizar:

```json
{
  "nombre": "Cuaderno",
  "precio": 2500.0
}
```

El nombre no puede estar vacío y el precio debe ser mayor que cero. El ID se genera automáticamente al crear.

### Funcionalidades adicionales

| Método | Ruta | Parámetros | Descripción |
|---|---|---|---|
| GET | `/api/articulos/buscar` | `nombre` | Busca artículos cuyo nombre contenga el texto indicado, sin distinguir mayúsculas/minúsculas |
| GET | `/api/articulos/buscar/exacto` | `nombre` | Busca por nombre exacto, sin distinguir mayúsculas/minúsculas |
| GET | `/api/articulos/precio/rango` | `minimo`, `maximo` | Busca artículos dentro del rango de precios |
| GET | `/api/articulos/ordenar/precio` | `orden=asc` o `orden=desc` | Lista artículos ordenados por precio; por defecto usa `asc` |

Ejemplos:

```text
GET http://localhost:8080/api/articulos/buscar?nombre=cuaderno
GET http://localhost:8080/api/articulos/buscar/exacto?nombre=Cuaderno
GET http://localhost:8080/api/articulos/precio/rango?minimo=1000&maximo=5000
GET http://localhost:8080/api/articulos/ordenar/precio?orden=desc
```

El rango devuelve `400 Bad Request` si `minimo` es mayor que `maximo`. La búsqueda y el rango devuelven `404 Not Found` si no encuentran artículos. El orden acepta únicamente `asc` y `desc`.

## Pruebas con Postman

Importá la colección `Articulo API MySQL.postman_collection.json` en Postman y ejecutá las solicitudes con la aplicación iniciada. Para probar una actualización o eliminación, usá el ID de un artículo de prueba que exista. La solicitud de eliminación borra el artículo seleccionado.

La colección exportada se entrega como archivo JSON junto con el proyecto.

## Verificar los datos en MySQL

```sql
USE articulos_db;
DESCRIBE articulo;
SELECT * FROM articulo;
```

Después de crear, actualizar o eliminar artículos, ejecutá `SELECT * FROM articulo;` para comprobar los cambios. También se puede reiniciar la aplicación y consultar nuevamente para verificar la persistencia.

## Demo
[Ver demo en YouTube](https://www.youtube.com/watch?v=qTultkSQcfA)
