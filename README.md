# Microservicio mensajeria

Envío de SMS. Arquitectura hexagonal: cambiar de proveedor es crear otra clase que implemente `ISmsSenderPort`.

## Ejecutar
`mvn spring-boot:run` (puerto 8083). No usa base de datos.

## Proveedores (variable `SMS_PROVIDER`)
- `log` (por defecto): imprime el SMS en la consola.
- `twilio`: envía SMS reales. Requiere `TWILIO_ACCOUNT_SID`, `TWILIO_AUTH_TOKEN` y `TWILIO_FROM`.

## Endpoint
| Método | Ruta | Acceso |
|---|---|---|
| POST | /api/v1/messages | Cualquier usuario autenticado (JWT) |

Body: `{ "phone": "+573001112233", "message": "texto" }`
