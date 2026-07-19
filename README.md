# Bootcamp - Reporte Microservice

[![Java](https://img.shields.io/badge/Java-17-ED8B00?style=flat-square&logo=openjdk&logoColor=white)](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.6-6DB33F?style=flat-square&logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![WebFlux](https://img.shields.io/badge/WebFlux-Reactive-6DB33F?style=flat-square&logo=spring&logoColor=white)](https://docs.spring.io/spring-framework/reference/web/webflux.html)
[![MongoDB](https://img.shields.io/badge/MongoDB-47A248?style=flat-square&logo=mongodb&logoColor=white)](https://www.mongodb.com/)
[![Gradle](https://img.shields.io/badge/Gradle-8.14-02303A?style=flat-square&logo=gradle&logoColor=white)](https://gradle.org/)
[![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](https://opensource.org/licenses/Apache-2.0)

## Descripcion

Microservicio de reportes y metricas para la plataforma **Bootcamp**. Registra reportes de bootcamps, contabiliza personas inscritas y genera reportes de los bootcamps mas exitosos.

**Puerto:** `8093`
**Base Path:** `/reporte-service`

## Stack Tecnologico

| Componente | Tecnologia |
|---|---|
| Lenguaje | Java 17 |
| Framework | Spring Boot 3.5.6 |
| Web | Spring WebFlux (Reactiva) |
| Base de datos | MongoDB (Spring Data MongoDB Reactive) |
| Build Tool | Gradle |
| Mapeo | MapStruct 1.5.5 + Lombok |
| Documentacion API | SpringDoc OpenAPI 2.6.0 (WebFlux) |
| Resiliencia | Resilience4j 2.0.2 (CircuitBreaker, Retry, Bulkhead) |
| Comunicacion | WebClient (persona-service) |
| Monitoreo | Spring Boot Actuator |
| Testing | JUnit 5 + Mockito + Reactor Test |
| Coverage | JaCoCo 0.8.8 |

## Arquitectura

Arquitectura Hexagonal (Puertos y Adaptadores) con stack reactivo:

```
com.onclass.reporte
├── application/
│   ├── config/                    # Configuracion (UseCases)
│   └── configSwagger/             # Configuracion OpenAPI/Swagger
├── domain/
│   ├── api/                       # Puertos entrantes (BootcampReporteServicePort, BootcampReporteDetalleServicePort)
│   ├── spi/                       # Puertos salientes (Persistence + Client ports)
│   ├── model/                     # Modelos de dominio (BootcampReporte, BootcampReporteDetalle)
│   ├── usecase/                   # Casos de uso (BootcampReporteUseCase, BootcampReporteDetalleUseCase)
│   ├── enums/                     # Mensajes tecnicos
│   ├── exceptions/                # Excepciones de dominio
│   └── util/                      # DomainConstants, PersonaBootcampModel, PersonaReporteModel
└── infrastructure/
    ├── entrypoints/
    │   ├── RouterRest             # Rutas funcionales WebFlux
    │   ├── handler/               # BootcampReporteHandlerImpl, BootcampReporteDetalleHandlerImpl
    │   ├── dto/                   # BootcampReporteDTO, BootcampReporteDetalleDTO
    │   ├── mapper/                # BootcampReporteMapper, BootcampReporteDetalleMapper
    │   └── util/                  # Constants, APIResponse, ErrorDTO
    └── adapters/
        ├── persistence/
        │   ├── entity/            # BootcampReporteEntity
        │   ├── repository/        # BootcampReporteRepository, BootcampReporteDetalleRepository
        │   └── mapper/            # BootcampReporteEntityMapper
        ├── clients/               # PersonaClientAdapter (WebClient)
        └── util/                  # ClientConstants, EntityConstants, MapperConstants
```

## Endpoints

Todos los endpoints requieren el header `x-message-id` para trazabilidad.

| Metodo | Ruta | Descripcion |
|---|---|---|
| `POST` | `/reporte-service/reporte-bootcamps` | Crear reporte de un bootcamp |
| `PUT` | `/reporte-service/reporte-bootcamps/{idBootcamp}/personas` | Incrementar cantidad de personas inscritas |
| `GET` | `/reporte-service/reporte-bootcamps/detalle/mas-exitoso` | Obtener bootcamp mas exitoso |

### Request - Crear Reporte de Bootcamp

```json
{
  "idBootcamp": 1,
  "nombre": "Bootcamp Full Stack",
  "descripcion": "Bootcamp intensivo de desarrollo full stack",
  "fechaLanzamiento": "2026-08-01",
  "duracion": 12,
  "cantidadCapacidades": 3,
  "cantidadTecnologias": 8,
  "cantidadPersonasInscritas": 0
}
```

**Response (201 Created):**
```json
{
  "code": "201-0",
  "message": "Reporte de bootcamp creado exitosamente",
  "identifier": "msg-uuid-123",
  "date": "2026-07-17T10:30:00"
}
```

### Request - Incrementar Personas

**PUT** `/reporte-service/reporte-bootcamps/{idBootcamp}/personas`

Incrementa en 1 la cantidad de personas inscritas del reporte del bootcamp.

**Response (200 OK):**
```json
{
  "code": "200-0",
  "message": "Cantidad de personas incrementada exitosamente",
  "identifier": "msg-uuid-456",
  "date": "2026-07-17T10:30:00"
}
```

### Request - Bootcamp Mas Exitoso

**GET** `/reporte-service/reporte-bootcamps/detalle/mas-exitoso`

Obtiene el bootcamp con mas personas inscritas, incluyendo el detalle de las personas desde persona-service.

**Response (200 OK):**
```json
{
  "code": "200-0",
  "message": "Bootcamp mas exitoso obtenido exitosamente",
  "identifier": "msg-uuid-789",
  "date": "2026-07-17T10:30:00",
  "data": {
    "idBootcamp": 1,
    "nombre": "Bootcamp Full Stack",
    "descripcion": "Bootcamp intensivo de desarrollo full stack",
    "fechaLanzamiento": "2026-08-01",
    "duracion": 12,
    "cantidadCapacidades": 3,
    "cantidadTecnologias": 8,
    "cantidadPersonasInscritas": 45,
    "personas": [
      {
        "id": 1,
        "nombre": "Juan Perez",
        "correo": "juan@email.com",
        "edad": 25
      }
    ]
  }
}
```

### Respuesta de Error

```json
{
  "code": "404-1",
  "message": "No se encontro reporte para el bootcamp indicado",
  "identifier": "msg-uuid-123",
  "date": "2026-07-17T10:30:00",
  "errors": [
    {
      "code": "404-1",
      "message": "No se encontro reporte para el bootcamp indicado",
      "param": "idBootcamp"
    }
  ]
}
```

## Modelo de Datos

### Coleccion: `reportes_bootcamp`

```json
{
  "_id": "ObjectId",
  "idBootcamp": 1,
  "nombre": "Bootcamp Full Stack",
  "descripcion": "Bootcamp intensivo de desarrollo full stack",
  "fechaLanzamiento": "2026-08-01",
  "duracion": 12,
  "cantidadCapacidades": 3,
  "cantidadTecnologias": 8,
  "cantidadPersonasInscritas": 45
}
```

## Integraciones

| Servicio | Puerto | Uso |
|---|---|---|
| bootcamp-service | 8091 | Obtener datos del bootcamp para el reporte |
| persona-service | 8092 | Obtener lista de personas inscritas y detalle de cada persona |

**Flujo de reporte mas exitoso:**

```
┌────────────────────┐       ┌────────────────────┐       ┌────────────────────┐
│  Cliente           │──────►│ reporte-service    │──────►│ persona-service    │
│                    │ GET   │   (Puerto 8093)    │ GET   │   (Puerto 8092)    │
│                    │       │                    │       │                    │
└────────────────────┘       └────────────────────┘       └────────────────────┘
                             1. Consultar reportes         2. Obtener personas
                                en MongoDB                    por bootcamp
```

## Variables de Entorno

| Variable | Descripcion | Ejemplo |
|---|---|---|
| `DB_HOST` | Host de MongoDB | `localhost` |
| `DB_PORT` | Puerto de MongoDB | `27017` |
| `DB_NAME` | Nombre de la base de datos | `reporte` |

**MongoDB** se configura directamente en `application.yaml`:
```yaml
spring:
  data:
    mongodb:
      uri: mongodb://localhost:27017/reporte
```

## Resiliencia

| Patron | Nombre | Configuracion |
|---|---|---|
| CircuitBreaker | `reporteDB` | Proteccion contra fallos de DB |
| Retry | `reporteRetry` | Max 5 intentos, backoff exponencial |
| Bulkhead | `reporteBulkhead` | Max 5 llamadas concurrentes |

## Actuator

```
/reporte-service/actuator/health
/reporte-service/actuator/metrics
/reporte-service/actuator/loggers
```

## Ejecutar el Proyecto

```bash
cd reporte-service
./gradlew bootRun
```

La aplicacion estara disponible en `http://localhost:8093`

> **Requisito:** MongoDB debe estar ejecutandose en `localhost:27017`

## Documentacion API (Swagger)

```
http://localhost:8093/swagger-ui.html
http://localhost:8093/v3/api-docs
```

## Ejecutar Tests

```bash
./gradlew test
```

## Reglas de Negocio

- El reporte de bootcamp se crea cuando se registra un bootcamp nuevo
- La cantidad de personas inscritas se incrementa automaticamente al inscribir una persona
- El bootcamp mas exitoso es el que tiene mayor cantidad de personas inscritas
- El detalle del bootcamp mas exitoso incluye la informacion de todas las personas inscritas
