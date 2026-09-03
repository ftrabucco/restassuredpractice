# Toptal REST Assured Practice

Mini proyecto para practicar entrevistas live coding de Java + REST Assured.

La suite levanta una API local fake durante los tests. Esto permite practicar sin depender de una API externa.

## Como correr

```bash
mvn test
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

## Primer desafio

1. Corre los tests actuales.
2. Lee `UsersApiTest`.
3. Explica en voz alta:
   - que endpoint se esta probando
   - que se valida en la respuesta
   - que casos faltarian cubrir
   - que parte refactorizarias si esto creciera

## Proximos desafios

- Agregar un test negativo para `GET /users/{id}` con un usuario inexistente.
- Agregar un test `POST /users` para crear un usuario valido.
- Agregar un test `POST /users` con email invalido.
- Extraer la logica HTTP a un `UsersClient`.
- Agregar modelos `UserRequest` y `UserResponse`.
- Agregar config centralizada para `baseUrl`.
