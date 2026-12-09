# Nyxoria Web — Aplicación web de reservas

Aplicación web de Nyxoria Booking con **Angular 22, TypeScript y SCSS**. Está pensada para el descubrimiento público de empresas y servicios, las reservas de clientes y la gestión por parte del personal. Actualmente cuenta con el proyecto base y la estructura de carpetas. Las rutas y la conexión con GraphQL están pendientes.

## Arquitectura

El código se organiza por funcionalidad y usa componentes standalone y Angular Router.

| Carpeta en `src/app` | Responsabilidad |
| --- | --- |
| `features/` | Pantallas, componentes, modelos y acceso a datos de cada funcionalidad. |
| `layouts/` | Estructuras de navegación del sitio público y del portal autenticado. |
| `core/` | Configuración y servicios comunes, como sesión y cliente GraphQL. |
| `shared/` | Componentes de interfaz y utilidades de uso general. |

`app.routes.ts` es el punto de entrada para conectar las rutas de cada funcionalidad. La integración prevista usa la sesión del backend mediante cookies.

## Desarrollo local

Con Node.js compatible con el Angular CLI del proyecto y npm, ejecuta desde `nyxoria-web`:

```bash
npm ci
npm start
```

Abre `http://localhost:4200`. Usa `npm test` para ejecutar las pruebas y `npm run build` para compilar. [Guía de estructura Angular](../docs/Nyxoria_Frontend_Guia_Estructura.md)
