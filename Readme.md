

## 🧱 Estructura General del Proyecto
```
drakkar-app/
├── src/
│   ├── main/
│   │   ├── java/com/drakkar/
│   │   │   ├── config/           # Configuraciones de seguridad, Swagger, etc.
│   │   │   ├── controller/       # Controladores REST o MVC
│   │   │   ├── dto/              # DTOs para entrada/salida
│   │   │   ├── entity/           # Entidades JPA
│   │   │   ├── mapper/           # MapStruct mappers
│   │   │   ├── repository/       # Repositorios JPA
│   │   │   ├── service/          # Lógica de negocio
│   │   │   └── DrakkarApplication.java
│   │   └── resources/
│   │       ├── static/           # Archivos estáticos (si usas Thymeleaf)
│   │       ├── templates/        # Vistas Thymeleaf
│   │       └── application.yml   # Configuración
├── pom.xml
└── README.md
```
## 🔐 Autenticación y Roles

* Spring Security con JWT o sesiones.
* Roles: ROLE_USER, ROLE_ADMIN.
* Registro/Login con validación.
* Protección de endpoints según rol.

## 🍔 Gestión del Menú

* Entidad Producto con campos: id, nombre, descripcion, precio, imagenUrl, categoria.
* CRUD para admins.
* Categorías: HAMBURGUESA, PAPAS, BEBIDA, COMBO.

## 🛒 Sistema de Pedidos

* Entidades: Pedido, DetallePedido, ProductoPersonalizado.
* Carrito de compras (sesión o persistente).
* Personalización: ingredientes, tamaño, extras.
* Confirmación de pedido.

## 🚚 Opciones de Entrega

* Campos en Pedido: tipo (RETIRO, DOMICILIO), dirección, horario.
* Validación de horarios disponibles.

## 🧑‍💼 Panel de Administración

* Vista en tiempo real de pedidos.
* Cambiar estado: CONFIRMADO, EN_PREPARACIÓN, LISTO, ENTREGADO.
* WebSocket opcional para actualizaciones en vivo.

## 📜 Historial de Pedidos

* Relación Usuario → Pedido.
* Endpoint para listar y repetir pedidos.

🎁 Promociones y Descuentos

* Entidad Cupon: código, tipo (PORCENTAJE, FIJO), condiciones.
* Aplicación automática en combos o por código.

## 🔔 Notificaciones
* Estado del pedido visible para el cliente.
* Opcional: WebSocket o polling para actualizaciones.

## 🧪 Extras Técnicos

* Swagger: documentación automática (springdoc-openapi).
* Lombok: para getters/setters.
* MapStruct: para convertir entre Entity y DTO.
* Base de datos: MySQL o PostgreSQL.
* Frontend: Thymeleaf o API REST para React/Vue.