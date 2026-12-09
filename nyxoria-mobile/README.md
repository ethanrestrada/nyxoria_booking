# Nyxoria Mobile — Aplicación móvil de reservas

Aplicación de Nyxoria Booking con **Flutter y Dart**, pensada para que los clientes consulten empresas, sedes y servicios y gestionen sus citas. Actualmente incluye la estructura base y la pantalla inicial de Flutter. La integración con GraphQL está pendiente.

## Arquitectura

La arquitectura acordada es **MVVM por funcionalidad**. Dentro de cada funcionalidad, `presentation/` agrupa pantallas, widgets y ViewModels. El ViewModel gestiona el estado de la pantalla y solicita datos al repositorio. En `data/`, los repositorios entregan modelos de la aplicación y los servicios se encargan de la comunicación con la API.

| Carpeta en `lib` | Responsabilidad |
| --- | --- |
| `app/` | Composición de la aplicación, navegación y tema. |
| `core/` | Configuración, autenticación y red compartidas. |
| `shared/` | Widgets y utilidades reutilizables. |
| `features/` | Funcionalidades como empresas, disponibilidad y reservas. |

## Desarrollo local

Con el SDK de Flutter y Chrome instalados, ejecuta desde `nyxoria-mobile`:

```bash
flutter pub get
flutter run -d chrome
```

El servidor de desarrollo usa `http://localhost:5000`, según `web_dev_config.yaml`. Usa `flutter analyze` para revisar el código y `flutter test` para ejecutar las pruebas. [Guía de arquitectura Flutter](../docs/Nyxoria_Flutter_Guia_Arquitectura.md)
