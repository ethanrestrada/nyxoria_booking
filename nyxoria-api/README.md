# Nyxoria API — Backend de reservas

Backend de Nyxoria Booking con **Java 25, Spring Boot y GraphQL**. Actualmente expone una consulta paginada de empresas activas y un endpoint para consultar la sesión.

## Arquitectura

Monolito modular con arquitectura hexagonal. Cada módulo de negocio agrupa tres capas:

| Capa             | Responsabilidad                                                                   |
| ---------------- | --------------------------------------------------------------------------------- |
| `domain`         | Modelos y reglas de negocio, independientes de Spring y JPA.                      |
| `application`    | Casos de uso, modelos de entrada y salida, y puertos para sus dependencias.       |
| `infrastructure` | Adaptadores de entrada GraphQL y de salida a PostgreSQL mediante Spring Data JPA. |

## Desarrollo local

Con el **JDK 25**, PostgreSQL y Keycloak en ejecución, crea un archivo `.env` local con formato `CLAVE=valor`. Configura `DB_PASSWORD`, `KEYCLOAK_ISSUER_URI` y `KEYCLOAK_CLIENT_SECRET`. Ajusta `DB_URL` y `DB_USERNAME` si tu base difiere de `localhost:5432/nyxoria` y del usuario `nyxoria`. En Keycloak, configura el cliente confidencial `nyxoria-bff` con la URI de retorno `http://localhost:8080/login/oauth2/code/keycloak`.

Desde `nyxoria-api`, en PowerShell:

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=local"
```

La API escucha en `http://localhost:8080/graphql`. El perfil `local` habilita GraphiQL en `/graphiql`. La guía amplía el ejemplo del módulo `company`. [Guía de arquitectura Java](../docs/Nyxoria_Booking_Guia_Java_Arquitectura_Backend.pdf)
