# ArqNova

Plataforma universitaria de modelado UML colaborativo. Integra editor web, asistente IA, interoperabilidad XMI con Enterprise Architect, generación de software y una aplicación Android para consultar proyectos y actividades.

## Funcionalidades

| Entrega | Alcance del código |
|---|---|
| Primer examen · CU1–CU7 | Acceso y usuarios, proyectos, colaboración en tiempo real, editor UML, bloqueos de edición, comandos IA por texto/voz y bitácora colaborativa. |
| Primer examen · CU8–CU12 | Reconocimiento de diagramas desde imágenes, importación/exportación XMI, generación de backend Spring Boot para PostgreSQL, recursos Postman y frontend Flutter. |
| Primer examen · CU13–CU14 | Recursos del sistema Flutter generado para agente local, operación offline y sincronización. Su ejecución requiere la configuración del proyecto generado. |
| Segundo examen · CU1–CU3 | Chat IA compartido por proyecto, identidad del solicitante, contexto individual/grupal, memoria persistente y recuperación de solicitudes. |
| Segundo examen · CU4–CU7 | Modelado autorizado, asesoramiento, revisión y trazabilidad de cambios realizados mediante IA. |
| Segundo examen · CU8 | Conversaciones y memoria IA en DynamoDB, con persistencia principal en PostgreSQL. |
| Segundo examen · CU9–CU11 | App Android propia de ArqNova con visor de proyectos UML, historial de actividades y configuración de notificaciones FCM. La entrega push depende de permisos y configuración del dispositivo/proveedor. |

La tabla describe capacidades del código. Los informes de pruebas enlazados documentan el alcance verificado y sus pendientes.

## Editor UML e inteligencia artificial

- Clases concretas/abstractas, atributos, operaciones, visibilidad, identificadores y relaciones con multiplicidades.
- Asociación, agregación, composición, especialización/generalización (herencia), dependencia y clases de asociación.
- Clases con esquinas rectas en el lienzo, cualquiera sea su origen manual, imagen o XMI.
- Modos del chat grupal `Consulta`, `Asesoramiento`, `Revisión`, `Mediación` y `Modelado`. Las modificaciones requieren una instrucción explícita y autorización.
- Validación de referencias, versiones, permisos y bloqueos antes de aplicar operaciones. Registro de actividad y sincronización mediante STOMP.
- Backend generado con operaciones UML, visibilidad y clases abstractas. La opción de usar `String` para atributos sin tipo debe seleccionarse al generar.

Ejemplos para **Asistente IA → Editar diagrama → Texto**, enviados uno por uno con las clases correspondientes ya creadas:

```text
Crea una clase llamada Pago
Agrega a la clase Cliente un atributo privado llamado correo de tipo String
Crea una asociación entre Cliente y Venta. Coloca 1 en el extremo de Cliente y 1..* en el extremo de Venta
En la asociación existente entre Cliente y Venta, cambia únicamente la multiplicidad del extremo Cliente de 1 a 0..1. Conserva 1..* en el extremo Venta
```

Los cambios de multiplicidad comprueban el valor previo y el extremo indicado. La cobertura UML es parcial respecto de UML 2.5.1. Las interfaces, realizaciones y asociaciones n-arias tienen limitaciones. La interpretación de fotografías requiere revisar el modelo reconocido.

## Arquitectura y tecnologías

| Área | Implementación |
|---|---|
| Backend | Java 17, Spring Boot, Maven, JPA/Flyway y puertos/adaptadores dentro de las cuatro capas `modelo`, `servicios`, `controladores` y `repositorios`. |
| Web | Angular 21, TypeScript, HTTP y WebSocket/STOMP. Dominio y aplicación separados de adaptadores y presentación. |
| Datos | PostgreSQL para usuarios, proyectos, UML, membresías y actividades. DynamoDB para conversaciones y memoria IA. |
| IA | Adaptadores configurables de Gemini, Groq y OpenAI. El proveedor efectivo depende del entorno y del pipeline. |
| Android | Flutter, FVM y FCM. `mobile/arqnova-mobile` contiene la app propia y se desarrolla/compila localmente. |
| Despliegue | Web y backend en AWS EC2, Docker Compose, gateway y volúmenes persistentes. |

## Repositorio

```text
backend/software-parcial-backend-main/   Backend y generadores
frontend/arqnova-frontend/               Editor Angular
mobile/arqnova-mobile/                   App propia de ArqNova
deploy/                                 Plantillas de infraestructura
scripts/                                Herramientas operativas
docs/                                   Guías, requisitos y pruebas
```

El Flutter generado desde un diagrama es un producto del generador y tiene su propia configuración de backend, agente local y sincronización.

## Configuración y comprobaciones

Usa `.env.example` y `.env.aws.example` como referencia. Las claves de proveedores se configuran fuera del repositorio. El chat compartido requiere `AI_CONVERSATIONS_ENABLED`, la tabla `AI_MEMORY_TABLE` y permisos AWS. Consulta las guías de despliegue antes de activar módulos.

| Módulo | Comandos desde su directorio |
|---|---|
| Backend | `./mvnw test` · `./mvnw -DskipTests package` |
| Web | `npm ci --legacy-peer-deps` · `npm test -- --watch=false` · `npm run build -- --configuration production` |
| Android local | `fvm flutter pub get` · `fvm flutter analyze` · `fvm flutter test` · `fvm flutter build apk --release` |

En Windows utiliza `mvnw.cmd`. Los comandos de pruebas necesitan las dependencias y herramientas de cada módulo. Para reproducir un entorno con contenedores, revisa `docker-compose.yml` y los overrides correspondientes. En el flujo habitual del proyecto, la web se trabaja en AWS y Android en local.

## Recuperar el proyecto en local

Requiere Git, Docker Engine y Docker Compose v2. Clona este repositorio, copia `.env.example` a `.env` y conserva una copia privada de tu configuración y respaldos.

| Acceso de desarrollo | Valor |
|---|---|
| Web | `http://localhost:8081` |
| PostgreSQL desde el equipo | `localhost:5432` · base `arqnova` · usuario `arqnova` |
| Contraseña PostgreSQL de ejemplo | `change_me`, configurable mediante `DB_PASSWORD` en `.env` |
| Administrador de prueba, tras ejecutar el seed | Usuario `admin` · contraseña `admin` |

En `.env`, configura `AUTH_TOKEN_SECRET` con un valor propio de al menos 32 caracteres. Para una instalación local básica:

```bash
docker compose build backend frontend
docker compose up -d postgres
docker compose run --rm --no-deps -e SPRING_PROFILES_ACTIVE=prod,seed -e FORCE_SEED=true backend
# Al ver "Seed mínimo de ArqNova finalizado", pulsa Ctrl+C.
docker compose up -d backend frontend
```

**Ejecuta el seed únicamente sobre una base local nueva. Borra los usuarios y departamentos existentes.** El inicio habitual posterior utiliza `docker compose up -d postgres backend frontend`. Para conservar usuarios y proyectos antiguos, restaura un respaldo de PostgreSQL y utiliza sus cuentas existentes.

Las credenciales anteriores son de desarrollo. Las claves personales de Gemini/Groq/OpenAI, AWS y Firebase se introducen en el `.env` privado o en los archivos indicados por las guías. Debes obtener claves vigentes y elegir modelos disponibles al reinstalar. La memoria del segundo examen dispone de un entorno DynamoDB local en [la guía local](docs/puesta-en-marcha-local-segundo-examen.md). Los datos de AWS requieren sus propios respaldos para restaurarse años después.

## Documentación

| Tema | Referencia |
|---|---|
| Guía extensa anterior | [Guía del proyecto](docs/guia-proyecto.md) |
| Segundo examen | [Alcance, API y persistencia](docs/segundo-examen.md) |
| Arquitectura | [Puertos, adaptadores y cuatro capas](docs/arquitectura-hexagonal.md) |
| Primer examen | [Matriz de cumplimiento](docs/MATRIZ_CUMPLIMIENTO_EXAMEN.md) · [Tutoriales](docs/tutoriales/README.md) |
| Proveedores IA | [Configuración y pipeline](backend/software-parcial-backend-main/AI_PROVIDERS.md) |
| AWS | [Despliegue del segundo examen](docs/despliegue-segundo-examen-aws.md) · [Push](docs/notificaciones-push-aws.md) |
| Android | [Puesta en marcha local](docs/puesta-en-marcha-local-segundo-examen.md) · [Descarga del APK](docs/descarga-apk-login.md) |
| Evidencias previas | [Pruebas web](docs/pruebas-web-aws-2026-11-02.md) · [Pruebas móviles](docs/pruebas-movil-android-2026-11-02.md) |

Los documentos detallados pueden describir etapas anteriores. Para conocer el estado de una instalación, contrasta la configuración, los servicios activos y las pruebas de esa entrega.
