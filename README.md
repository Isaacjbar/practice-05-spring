# Practice 05 - Spring Boot REST API

API REST en Spring Boot 4 para gestión de usuarios con validación de CURP.

## Stack

- Java 25
- Spring Boot 4.0.3 (Web MVC)
- Sin base de datos (almacenamiento en memoria)

## Ejecutar

```bash
cd jbar
./mvnw spring-boot:run
```

El servidor inicia en `http://localhost:8080`

## Endpoints

| Método | Ruta | Descripción |
|--------|------|-------------|
| `GET` | `/api/users` | Listar todos los usuarios |
| `POST` | `/api/users` | Crear usuario |
| `POST` | `/api/users/{id}/identifier` | Generar identificador único |

### Crear usuario — body esperado

```json
{
  "name": "Juan Pérez",
  "age": 30,
  "curp": "PERJ930101HDFRZN09",
  "birthDate": "1993-01-01"
}
```

> La CURP debe tener 18 caracteres y la fecha de nacimiento debe coincidir con la codificada en la CURP.

## Colección Postman

Importar `jbar/jbar.postman_collection.json`
