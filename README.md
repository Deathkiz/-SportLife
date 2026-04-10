# SportLife

## Javier Mauricio Romero Deaquiz

---
## Parte Teorica


1. Identifique las funcionalidades que se piden para el sistema de SportLife y
   listelas en una matriz de trazabilidad que le permita entender cuáles son
   las más prioritarias, cuáles son las que bloquean a otras o son derivadas
   de otras funcionalidades.

### **Matriz de Trazabilidad**

| ID  | Funcionalidad | Prioridad | Depende de | Bloquea |
|-----|--------------|-----------|-----------|--|
| F1  |Registro de usuario| Alta      | --        | F2,F3,F4,F5,F6 |
| F2  |Login| Alta      | F1        | F3,F4,F5,F6 |
| F3  |Listar productos| Alta      | F2        | F3,F4,F5,F6|
| F4  |Ver detalle de producto| Alta      | F3        |F5|
| F5  |Agregar producto al carrito| Alta      | F2,F4     |F6,F7|
| F6  |Ver resumen del carrito| Alta      | F5        | 	F-07 |
| F7  |Procesar pago| Alta      | F6        | 	F-08, F-09 |
| F8  |Pago aprobado (actualizar stock + orden PAID)| Media     | F7        | F3,F4,F5,F6 |
| F9  |Pago rechazado (orden REJECTED + reintentar)| Media     | F7        | F3,F4,F5,F6 |
| F10 |Filtrar productos por categoría / nombre| Baja      | F3        | F-08, F-09 |
| F11 |Gestión de productos (CRUD admin)| Baja      | F2       | F-03, F-04 |


2. Para cada una de las funcionalidades previamente identificadas
   mencione:
   a. Que tipo de verbo HTTP Maneja
   b. Establezca si es una funcionalidad idempotente o no
   c. Cuál es la razón técnica de su decisión.
   d. Mencione sus datos de entrada y de salida (Establezca de qué tipo
   es cada propiedad y si es obligatorio o no)
   e. De un ejemplo de cómo se vería la entrada y la salida.
   f. Establezca qué validaciones de input y el negocio debe tener en
   cuenta.
   g. Establezca los códigos HTTP y mensaje para Happy Path y Flujo de
   Error
   Validaciones: email único en BD, password con al menos 1 mayúscula + 1 número, name no vacío.
   Códigos HTTP:

F1-POST
No es idempotente
201 Created — Usuario creado exitosamente
400 Bad Request — Campos faltantes o mal formato
409 Conflict — Email ya registrado
F2 POST
No es idempotente
Códigos: 200 OK | 401 Unauthorized (credenciales inválidas) | 400 Bad Request

F3-GET
Si es idempotente
200 OK | 401 Unauthorized | 204 No Content (sin resultados)

F4-GET
Si es idempotente
200 OK | 404 Not Found | 401 Unauthorized

F5-POST
No es idempotente
200 OK | 400 Bad Request (cantidad inválida) | 409 Conflict (sin stock) | 404 Not Found (producto no existe)

F6-GET
Si es idempotente
200 OK | 404 Not Found (carrito vacío/inexistente) | 401 Unauthorized

F7-POST
No es idempontente
201 Created (PAID) | 402 Payment Required (REJECTED) | 400 Bad Request | 409 Conflict (sin stock)

F8-F9 POST
No son idempotentes
201 Created | 400 Bad Request (orden no en estado REJECTED) | 404 Not Found


3. Genere el diagrama de componentes general del sistema SportLife
![Captura](/docs/uml/Diagrama de componentes.png)
4. Genere el diagrama de componentes específicos del sistema SportLife

![Captura](/docs/uml/DCE.png)
5. Genere el diagrama de clases de los modelos - Implemente patrones de
   
6. Genere el diagrama de Base de Datos:
   a. Un modelo Relacional (Bases de datos)
   b. Un modelo No relacional (Embebido)

7. ¿Que tipo de seguridad se debería implementar en la aplicación de
   SportLife y que ventajas a nivel de seguridad le ofrece?
   Se implementa JWT (JSON Web Tokens) con Spring Security.

   El usuario se autentica y recibe un token firmado con clave secreta (HS256 o RS256)
   Cada request protegido incluye el header: Authorization: Bearer <token>
   Ventajas: stateless (no requiere sesión en servidor), escalable horizontalmente, expiración configurable, payload con información del rol 
   Complementar con HTTPS/TLS para cifrado en tránsito y BCrypt para contraseñas en reposo


8. ¿Cuáles Roles identifica en el caso de estudio, y en qué funcionalidades
   debería tener permisos?

Los roles que se identifican son User y Admin, el admin tiene todos los permisos mientras que el usuario
solo puede ver el listado, detalles de productos, carrito de compras, checkout y ver sus ordenes de compra
9. ¿Cómo se implementa TLS/SSL en una API Rest y qué ventajas ofrece
   para la aplicación?

   Se implementa configurando el application.properties
   En producción (Azure/Render), el TLS lo gestiona el balanceador de carga.
   Ventajas: cifrado en tránsito (nadie puede interceptar el token JWT), integridad de datos, autenticidad del servidor, requerido por PCI-DSS para pagos.
10. ¿Por qué es importante usar CORS en una API Rest?

CORS (Cross-Origin Resource Sharing) es fundamental porque el cliente web (React en localhost:3000) hace peticiones a la API en un dominio diferente (api.sportlife.com). Sin CORS configurado, el browser bloquea esas peticiones.

11. Diseñe las pantallas necesarias en figma para el flujo de comprar un
    producto de la aplicación SportLife.



---

## Parte practica
