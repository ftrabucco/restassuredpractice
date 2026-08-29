# Toptal REST Assured Practice

Mini proyecto para practicar entrevistas live coding de Java + REST Assured.

La suite levanta una API local fake durante los tests. Esto permite practicar sin depender de una API externa.

## Como correr

```bash
mvn test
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
