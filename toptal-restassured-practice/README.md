# Toptal REST Assured Practice

Mini proyecto para practicar entrevistas live coding de Java + REST Assured.

La suite levanta una API local fake durante los tests. Esto permite practicar sin depender de una API externa.

## Como correr

```bash
mvn test
```

Tambien se puede correr con salida limpia desde Maven:

```bash
mvn clean test
```

## Logging

La suite usa SLF4J con Logback para logs de framework y un REST Assured filter para registrar informacion HTTP segura.

El formato y los niveles se configuran en:

```text
src/test/resources/logback-test.xml
```

Para cambiar el nivel de logs del framework, editar:

```xml
<logger name="com.franciscotrabucco.practice" level="DEBUG"/>
```

Valores comunes:

```text
DEBUG -> muestra debug, info, warn y error
INFO  -> muestra info, warn y error
ERROR -> muestra solo errores
```

## Allure report

Ejecutar tests y generar resultados:

```bash
mvn clean test
```

Generar reporte HTML:

```bash
mvn allure:report
```

Servir el reporte localmente:

```bash
mvn allure:serve
```

Los resultados quedan en:

```text
target/allure-results
```

## Estructura del proyecto

```text
src/test/java/com/franciscotrabucco/practice/api
-> framework principal de API testing con REST Assured
-> clients, models, config, request specs, logging filter y tests de Users/Auth

src/test/java/com/franciscotrabucco/practice/examples/payments
-> ejemplo de stub HTTP para una dependencia externa de pagos

src/test/java/com/franciscotrabucco/practice/examples/order
-> ejemplo unitario para mocks con Mockito y polling con Awaitility
```

## Ruta demo para entrevista

1. Abrir `UsersApiTest`
   - Mostrar happy path, negative cases, schema validation y deserialization.
2. Abrir `UsersApiClient`
   - Explicar que el client encapsula detalles HTTP.
3. Abrir `RequestSpecs`
   - Mostrar config comun, bearer token y logging filter.
4. Abrir `AuthTokenProvider` y `ApiClientFactory`
   - Explicar login por API, token cache y clients autenticados.
5. Abrir `CreateUserRequestBuilder` y `CreateUserRequests`
   - Explicar Builder vs Factory para test data.
6. Abrir `ApiLoggingFilter` y `logback-test.xml`
   - Explicar logging profesional, timing y niveles.
7. Abrir `user-response-schema.json`
   - Explicar contract validation vs business assertions.
8. Abrir `PaymentsStubTest`
   - Explicar stub: respuestas HTTP predefinidas.
9. Abrir `OrderServiceTest`
   - Explicar mock con Mockito, `when`, `verify`, `never` y polling con Awaitility.

## Proximos desafios

- Agregar ejemplos de database testing a nivel teorico o con Testcontainers.
- Agregar ejemplos de code review para snippets de API tests.
- Preparar una explicacion compacta de framework design.
