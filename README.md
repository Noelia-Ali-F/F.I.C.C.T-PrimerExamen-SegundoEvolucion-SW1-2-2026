# ArqNova

Plataforma universitaria de modelado UML colaborativo. Integra editor web, asistente IA, interoperabilidad XMI con Enterprise Architect, generación de software y una aplicación Android para consultar proyectos y actividades.

## Cómo se utiliza ArqNova

Un usuario inicia sesión, crea un proyecto y construye su diagrama en el editor. Puede trabajar manualmente, pedir cambios por texto o voz, reconocer una fotografía o importar un XMI. Al compartir el proyecto, sus integrantes colaboran sobre el modelo y consultan una conversación IA común. Desde ese modelo se generan proyectos de software y recursos de prueba. La app Android permite consultar el UML guardado y la actividad del equipo.

## Primer examen · 14 casos de uso

Los identificadores de esta tabla corresponden al primer examen. La segunda entrega tiene su propia numeración.

| CU | Funcionalidad | Qué permite hacer |
|---|---|---|
| CU1 | Gestionar acceso de usuarios | Registro, inicio/cierre de sesión, autenticación por token y administración de usuarios. El acceso a los proyectos se controla según la identidad y los permisos. |
| CU2 | Gestionar proyectos de modelado | Crear, consultar, abrir, modificar y eliminar proyectos. Conservar el nombre, descripción y modelo UML para continuar el trabajo posteriormente. |
| CU3 | Colaboración en tiempo real | Compartir una sesión mediante invitación, identificar participantes y distribuir eventos de edición mediante WebSocket/STOMP. |
| CU4 | Diseñar diagramas de clases | Crear, editar, mover y eliminar clases, atributos, métodos y relaciones. Configurar tipos, multiplicidades, visibilidad y propiedades UML disponibles en el editor. |
| CU5 | Concurrencia y bloqueo | Mostrar bloqueos de elementos y controlar ediciones simultáneas para coordinar el trabajo de los colaboradores. |
| CU6 | Editar mediante IA | Interpretar instrucciones explícitas por texto y voz para operar sobre clases, atributos, métodos y relaciones. La voz del editor web se convierte en texto mediante la captura disponible en el navegador. |
| CU7 | Actividades colaborativas | Registrar acciones asociadas al usuario, fecha y elementos afectados para consultar la trazabilidad de la edición. |
| CU8 | Generar desde imagen | Cargar una fotografía o utilizar la cámara, analizar clases/miembros/relaciones y convertir el resultado reconocido en un modelo editable. Incluye advertencias para revisar información incierta. |
| CU9 | Interoperar con Enterprise Architect | Importar/exportar XMI/XML para trasladar clases, atributos, operaciones, relaciones, multiplicidades y datos de disposición compatibles. Incluye tratamiento de clases de asociación. |
| CU10 | Generar backend Spring Boot | Descargar un proyecto Java con entidades, repositorios, servicios, controladores CRUD, configuración PostgreSQL y recursos adicionales según el modelo. Incluye tratamiento de operaciones, visibilidad y clases abstractas. |
| CU11 | Generar recursos Postman | Obtener solicitudes HTTP y ejemplos JSON para probar las operaciones del backend generado. |
| CU12 | Generar frontend Flutter | Obtener una estructura Flutter con modelos, comunicación HTTP y pantallas para consumir el backend generado. Su conexión se configura para el entorno donde se ejecutará. |
| CU13 | Agente IA local móvil | El módulo `local_assistant` contiene integración para interpretar consultas/comandos y operar sobre un backend generado. Requiere un motor/modelo local configurado y disponible en el dispositivo. |
| CU14 | Operación offline y sincronización | El módulo móvil contempla almacenamiento SQLite, detección de conectividad y operaciones pendientes para sincronizar con el backend. Su ejecución depende del sistema y la conexión configurados. |

Los recursos generados requieren configurar la conexión de base de datos, la URL del backend y las dependencias de ejecución. El agente local necesita sus archivos y motor compatibles. El repositorio contiene código y guías para estos módulos.

## Segundo examen · 11 casos de uso

Amplía el trabajo colaborativo con una IA compartida y el acceso móvil al proyecto existente.

| CU | Funcionalidad | Qué aporta al proyecto |
|---|---|---|
| CU1 | Interacción grupal con IA | Conversación visible por proyecto, identificación del solicitante y modos para consultar, asesorar, revisar, mediar o modelar. Las solicitudes conservan su identidad y estado. |
| CU2 | Contexto individual y grupal | Combinar el UML vigente con antecedentes de la conversación y actividades disponibles. Recuperar referencias pertinentes dentro de límites de contexto y atribuir autores cuando existe evidencia. |
| CU3 | Continuidad entre sesiones | Historial persistente, consulta paginada, reconciliación al reconectar y seguimiento de estados `PENDING`, `COMPLETED` y `FAILED`. Recuperación de trabajos pendientes con reservas y comprobantes de edición. |
| CU4 | Modelar mediante IA compartida | Interpretar una instrucción explícita, resolver elementos del UML, validar permisos/bloqueos/restricciones y aplicar operaciones con control de versión. |
| CU5 | Consultar y recibir asesoramiento | Explicaciones UML/POO, ejemplos, propuestas y comparación de alternativas con contexto del proyecto. El modo consultivo mantiene la edición reservada a Modelado. |
| CU6 | Revisar el diagrama | Analizar el modelo o elementos solicitados, presentar observaciones fundamentadas y recomendaciones, conservar la referencia a la versión revisada y advertir sobre cambios concurrentes. |
| CU7 | Gestionar cambios de IA | Registrar solicitante y origen IA, operaciones y elementos cuando constan. Comprobantes por solicitud, bitácora transaccional, control de concurrencia y sincronización del modelo. |
| CU8 | Persistencia NoSQL de IA | Guardar conversación y memoria por proyecto en DynamoDB. PostgreSQL conserva usuarios, proyectos, UML, membresías, actividades y comprobantes SQL. |
| CU9 | Consultar UML desde Android | Autenticarse con la cuenta del sistema, listar proyectos autorizados, abrir el UML persistido, ampliar/desplazar el lienzo y consultar sus elementos. Visor de solo lectura con limpieza ante pérdida de acceso. |
| CU10 | Consultar actividades desde Android | Recuperar la bitácora real con paginación y actualización, mostrando autor, fecha, acción y elemento si están registrados. Los cambios IA pueden incluir ejecutor, proveedor y vínculo con la conversación por `requestId`. |
| CU11 | Recibir notificaciones push | Registrar el dispositivo con FCM, recibir avisos de actualizaciones y abrir el proyecto con comprobación de acceso. Requiere credenciales Firebase, permisos Android y un dispositivo compatible. |

### Acciones de la IA grupal

| Acción | Uso |
|---|---|
| Consulta | Preguntar cómo funciona un elemento o pedir una explicación sobre el modelo vigente. |
| Asesoramiento | Plantear un caso de estudio y pedir propuestas de diseño, ejemplos o ventajas/desventajas. |
| Revisión | Solicitar análisis del diagrama completo o de una clase/relación específica. |
| Mediación | Comparar propuestas de participantes y explicar consecuencias para apoyar una decisión del equipo. |
| Modelado | Solicitar cambios UML concretos con autorización de edición. |

Las preguntas y respuestas se comparten con los integrantes autorizados del proyecto. El backend comprueba permisos e intención de edición y utiliza el UML vigente como referencia. Las propuestas y las decisiones registradas se distinguen en el contexto disponible.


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
