# Pizzeria-WhatsApp

## 1. Descripción del proyecto

**Pizzeria-WhatsApp** es un sistema de gestión de pedidos para una pizzería que busca facilitar la atención al cliente mediante una futura integración con WhatsApp y el uso de inteligencia artificial para interpretar los mensajes recibidos.

El sistema permite gestionar clientes, productos, presentaciones, precios, pedidos, pagos, horarios de atención y estados de preparación. Su objetivo es automatizar parte del proceso de toma de pedidos, reducir errores en el registro y ofrecer una atención más rápida y organizada.

La inteligencia artificial se utiliza como apoyo para interpretar los mensajes de los clientes y reconocer sus solicitudes. Sin embargo, las operaciones importantes, como consultar precios, calcular totales, validar pagos y registrar pedidos, son responsabilidad del backend, que aplica las reglas de negocio y utiliza la información almacenada en la base de datos.

## 2. Tecnologías utilizadas

- **Java 25:** lenguaje de programación.
- **Spring Boot 4.0.8:** desarrollo del backend.
- **Spring Data JPA:** persistencia y acceso a datos.
- **Spring WebMVC:** creación de API REST.
- **Spring Validation:** validación de datos.
- **PostgreSQL:** sistema de gestión de base de datos.
- **Lombok:** reducción de código repetitivo.
- **OpenAI API:** interpretación de mensajes mediante inteligencia artificial.
- **Maven:** gestión de dependencias y construcción del proyecto.

## 3. Funcionalidades implementadas

### Gestión de clientes
- Registrar clientes.
- Consultar clientes registrados.
- Buscar clientes mediante su número telefónico.
- Buscar o registrar clientes según su número telefónico.

### Gestión de productos y presentaciones
- Registrar productos.
- Consultar productos disponibles.
- Filtrar productos activos.
- Registrar presentaciones de productos.
- Asociar precios a las presentaciones.

### Gestión de pedidos
- Crear pedidos.
- Consultar pedidos registrados.
- Agregar productos y presentaciones a un pedido.
- Actualizar cantidades.
- Eliminar productos del pedido.
- Asociar clientes a los pedidos.
- Registrar la ubicación de entrega mediante coordenadas.
- Gestionar los estados del pedido.

### Gestión de pagos
- Registrar pagos en efectivo.
- Validar que el monto recibido cubra el total del pedido.
- Calcular automáticamente el vuelto.
- Recalcular el vuelto cuando se modifica el pedido, siempre que las condiciones del pago lo permitan.

### Gestión de horarios
- Registrar horarios de atención por día de la semana.
- Configurar excepciones para fechas específicas.
- Consultar los horarios de atención.
- Verificar el estado de atención de la pizzería.

### Integración con inteligencia artificial
- Conexión con la API de OpenAI.
- Interpretación estructurada de mensajes mediante respuestas en formato JSON.
- Identificación de productos, presentaciones y cantidades solicitadas.
- Búsqueda de productos y precios en la base de datos desde el backend.

## 4. Arquitectura general

El proyecto utiliza una arquitectura basada en Spring Boot, organizada en controladores, servicios y entidades.

El flujo previsto para la atención automatizada es:

1. El cliente envía un mensaje mediante WhatsApp.
2. El backend recibe y procesa el mensaje.
3. Se identifican las solicitudes sencillas que pueden resolverse sin inteligencia artificial.
4. Cuando es necesario, se envía el mensaje a OpenAI para interpretar la intención del cliente.
5. La inteligencia artificial devuelve información estructurada.
6. El backend valida la información, consulta la base de datos y aplica las reglas de negocio.
7. Se actualiza el pedido cuando corresponde.
8. Se genera una respuesta para el cliente mediante WhatsApp.

**Principio de diseño:** la inteligencia artificial interpreta los mensajes, mientras que el backend mantiene el control de los datos, precios, cálculos, validaciones y operaciones del sistema.

## 5. Funcionalidades y mejoras pendientes

El proyecto cuenta con una base funcional de gestión de pedidos, pero todavía necesita completar varios componentes para alcanzar el objetivo de atención automatizada mediante WhatsApp.

### 5.1. Integración real con WhatsApp
- Implementar la conexión con WhatsApp Business Cloud API.
- Crear el webhook para recibir mensajes.
- Validar los eventos y las notificaciones recibidas.
- Implementar el envío de mensajes desde el sistema.
- Gestionar los identificadores de conversaciones y mensajes.
- Manejar errores, reintentos y mensajes duplicados.

### 5.2. Ampliación de la interpretación con OpenAI
- Ampliar las intenciones reconocidas por el modelo.
- Reconocer saludos y despedidas.
- Consultar el menú, productos, precios y horarios.
- Interpretar pedidos con varios productos.
- Reconocer modificaciones y cancelaciones de pedidos.
- Identificar solicitudes de confirmación.
- Manejar mensajes incompletos o ambiguos.
- Validar que las respuestas cumplan el esquema JSON definido.

### 5.3. Completar el flujo conversacional
- Permitir que un cliente inicie una conversación sin estar previamente registrado.
- Solicitar información faltante, como producto, presentación o cantidad.
- Mantener el contexto de la conversación.
- Permitir agregar varios productos a un mismo pedido.
- Consultar y modificar el pedido pendiente.
- Presentar un resumen antes de confirmar la compra.
- Solicitar confirmación explícita del cliente.
- Informar correctamente el estado del pedido.
- Gestionar cancelaciones y solicitudes fuera del horario de atención.

### 5.4. Completar y validar la gestión de pagos
- Probar los escenarios de pago en efectivo.
- Validar los cálculos de vuelto ante modificaciones del pedido.
- Definir el tratamiento de los demás métodos de pago disponibles.
- Incorporar las validaciones necesarias para evitar registros inconsistentes.

### 5.5. Seguridad y configuración
- Retirar las credenciales sensibles del código fuente.
- Utilizar variables de entorno para la configuración de la base de datos y los servicios externos.
- Revisar la autenticación y autorización de los endpoints administrativos.
- Proteger las credenciales y los tokens de integración.
- Revisar el historial del repositorio para evitar mantener secretos expuestos.

### 5.6. Pruebas y despliegue
- Implementar pruebas unitarias para los servicios principales.
- Implementar pruebas de integración para pedidos, pagos y clientes.
- Probar el flujo completo de conversación.
- Validar la integración con OpenAI.
- Realizar pruebas de extremo a extremo con WhatsApp.
- Configurar el despliegue del backend y la base de datos.
- Configurar variables de entorno en producción.
- Incorporar registros y monitoreo de errores.

## 6. Estado actual del proyecto

| Componente | Estado |
|---|---|
| Backend Spring Boot | Implementado |
| Base de datos PostgreSQL | Configuración implementada |
| Gestión de clientes | Implementada |
| Gestión de productos y presentaciones | Implementada |
| Gestión de pedidos | Implementada |
| Gestión de pagos en efectivo | Implementada en código |
| Gestión de horarios | Implementada |
| API de OpenAI | Integración inicial |
| Interpretación de múltiples intenciones | Pendiente |
| Flujo conversacional completo | Pendiente |
| Integración real con WhatsApp | Webhook y envío implementados; requiere credenciales |
| Seguridad de endpoints | Revisión pendiente |
| Pruebas integrales | Pendientes de validación |
| Despliegue en producción | Pendiente de validación |

## 9. Configuración de credenciales

No debes colocar credenciales dentro de los archivos Java ni del historial de Git.
Copia `.env.example` a `.env` y configura estos valores en tu entorno o plataforma de despliegue:

| Variable | Lugar donde se obtiene | Uso |
|---|---|---|
| `DB_URL` | PostgreSQL local o proveedor de base de datos | URL JDBC |
| `DB_USERNAME` | Usuario de PostgreSQL | Usuario de la base de datos |
| `DB_PASSWORD` | Contraseña del usuario de PostgreSQL | Contraseña de la base de datos |
| `OPENAI_API_KEY` | OpenAI Platform, sección API keys | Interpretación de mensajes |
| `OPENAI_MODEL` | OpenAI Platform, catálogos de modelos | Modelo usado; el valor por defecto es `gpt-4o-mini` |
| `WHATSAPP_ACCESS_TOKEN` | Meta for Developers, WhatsApp > API Setup | Envía mensajes |
| `WHATSAPP_PHONE_NUMBER_ID` | Meta for Developers, WhatsApp > API Setup | Identifica el número remitente |
| `WHATSAPP_VERIFY_TOKEN` | Credencial que tú defines | Verifica el webhook durante la configuración |
| `WHATSAPP_API_VERSION` | Meta Graph API | Versión de API; el valor por defecto es `v22.0` |
| `WHATSAPP_APP_SECRET` | Meta App Dashboard > App Settings > Basic | Valida la firma HMAC de cada webhook |
| `ADMIN_API_KEY` | Clave aleatoria que tú defines | Protege los endpoints administrativos mediante el encabezado `X-API-Key` |

En Windows PowerShell puedes definir las variables para la ejecución actual:

```powershell
$env:DB_URL="jdbc:postgresql://localhost:5432/pizzeria_whatsapp"
$env:DB_USERNAME="postgres"
$env:DB_PASSWORD="tu-clave"
$env:OPENAI_API_KEY="tu-api-key"
$env:WHATSAPP_ACCESS_TOKEN="tu-token"
$env:WHATSAPP_PHONE_NUMBER_ID="tu-phone-number-id"
$env:WHATSAPP_VERIFY_TOKEN="tu-token-de-verificacion"
$env:WHATSAPP_APP_SECRET="tu-app-secret"
$env:ADMIN_API_KEY="una-clave-larga-y-aleatoria"
.\mvnw.cmd spring-boot:run
```

Las propiedades reales están en `src/main/resources/application.properties`; esas propiedades sólo leen variables de entorno y no contienen claves.

### WhatsApp webhook

Configura en Meta for Developers la URL pública del backend:

- Verificación: `https://tu-dominio/api/whatsapp/webhook`
- Suscripción de eventos: mensajes entrantes de WhatsApp
- `hub.verify_token`: debe coincidir exactamente con `WHATSAPP_VERIFY_TOKEN`

El proyecto recibe mensajes de texto en `POST /api/whatsapp/webhook`, busca o crea el cliente por su teléfono y crea o reutiliza su pedido pendiente.

## 7. Próximas etapas de desarrollo

Se propone continuar el desarrollo en el siguiente orden:

1. **Seguridad:** proteger las credenciales y externalizar la configuración.
2. **Validación del backend:** comprobar los procesos de pedidos, pagos y estados.
3. **Inteligencia artificial:** ampliar las intenciones y respuestas estructuradas.
4. **Conversación:** completar el flujo de atención y confirmación de pedidos.
5. **WhatsApp:** implementar la integración mediante WhatsApp Business Cloud API.
6. **Pruebas:** validar el funcionamiento integral del sistema.
7. **Despliegue:** preparar el entorno de producción.

## 8. Objetivo final

Consolidar una plataforma de atención automatizada para una pizzería, capaz de recibir pedidos mediante WhatsApp, interpretar las solicitudes de los clientes, consultar el menú, gestionar pedidos y facilitar el seguimiento de las compras.

El sistema debe mantener la integridad de la información y asegurar que todas las operaciones comerciales sean validadas por el backend, utilizando la inteligencia artificial únicamente como componente de interpretación y asistencia conversacional.