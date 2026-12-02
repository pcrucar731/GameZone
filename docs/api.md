# API REST de GameZone

Las rutas de administración empiezan por `/api/admin` y requieren rol ADMIN.
Todas las rutas requieren token (`Authorization: Bearer <token>`), salvo las de autenticación.

## Categorías (género)

| Método | Ruta | Rol | DTO de entrada | DTO de salida | Respuestas |
|--------|------|-----|----------------|---------------|------------|
| GET | /api/categorias | CLIENTE, ADMIN | - | List<CategoriaDto> | 200, 401 |
| GET | /api/categorias/{id} | CLIENTE, ADMIN | - | CategoriaDto | 200, 401, 404 |
| GET | /api/admin/categorias | ADMIN | - | List<CategoriaDto> | 200, 401, 403 |
| POST | /api/admin/categorias | ADMIN | CategoriaCrearDto | CategoriaDto | 201, 400, 401, 403, 409 |
| PUT | /api/admin/categorias/{id} | ADMIN | CategoriaCrearDto | CategoriaDto | 200, 400, 401, 403, 404, 409 |
| DELETE | /api/admin/categorias/{id} | ADMIN | - | - | 204, 401, 403, 404, 409 |

## Productos (videojuegos)

| Método | Ruta | Rol | DTO de entrada | DTO de salida | Respuestas |
|--------|------|-----|----------------|---------------|------------|
| GET | /api/productos | CLIENTE, ADMIN | ProductoFiltroDto (query) | List<VideoJuegoResumenDto> | 200, 400, 401 |
| GET | /api/productos/destacados | CLIENTE, ADMIN | - | List<VideoJuegoResumenDto> | 200, 401 |
| GET | /api/productos/{id} | CLIENTE, ADMIN | - | VideoJuegoDetalleDto | 200, 401, 404 |
| GET | /api/productos/sku/{sku} | CLIENTE, ADMIN | - | VideoJuegoDetalleDto | 200, 401, 404 |
| GET | /api/categorias/{id}/productos | CLIENTE, ADMIN | - | List<VideoJuegoResumenDto> | 200, 401 |
| GET | /api/admin/productos | ADMIN | - | List<VideoJuegoDetalleDto> | 200, 401, 403 |
| GET | /api/admin/productos/stock-bajo?umbral=5 | ADMIN | - | List<VideoJuegoResumenDto> | 200, 401, 403 |
| DELETE | /api/admin/productos/{id} | ADMIN | - | - | 204, 401, 403, 404 |
| PUT | /api/admin/productos/{id}/stock | ADMIN | StockDto | - | 200, 401, 403, 404, 409 |
| PUT | /api/admin/productos/{id}/reactivar | ADMIN | - | - | 200, 401, 403, 404 |

### Parámetros de `GET /api/productos` (todos opcionales y combinables)

| Parámetro | Ejemplo | Efecto |
|-----------|---------|--------|
| categoriaId | ?categoriaId=2 | Productos de ese género |
| q | ?q=accion | Texto en nombre o descripción, sin distinguir mayúsculas ni tildes |
| precioMin, precioMax | ?precioMin=10&precioMax=60 | Rango de precio (400 si el mínimo supera al máximo) |
| soloDisponibles | ?soloDisponibles=true | Solo productos con stock |
| orden, direccion | ?orden=PRECIO&direccion=DESC | Orden NOMBRE, PRECIO o NOVEDAD; dirección ASC o DESC |
| plataforma | ?plataforma=SWITCH | Filtro por plataforma |

## Carrito

| Método | Ruta | Rol | DTO de entrada | DTO de salida | Respuestas |
|--------|------|-----|----------------|---------------|------------|
| GET | /api/carrito | CLIENTE, ADMIN | - | CarritoDto | 200, 401 |
| POST | /api/carrito/lineas | CLIENTE, ADMIN | AnadirLineaDto | CarritoDto | 200, 400, 401, 404, 409 |
| PUT | /api/carrito/lineas/{productoId} | CLIENTE, ADMIN | CambiarCantidadDto | CarritoDto | 200, 400, 401, 404, 409 |
| DELETE | /api/carrito/lineas/{productoId} | CLIENTE, ADMIN | - | CarritoDto | 200, 401, 404 |
| DELETE | /api/carrito | CLIENTE, ADMIN | - | - | 204, 401 |

## Pedidos

| Método | Ruta | Rol | DTO de entrada | DTO de salida | Respuestas |
|--------|------|-----|----------------|---------------|------------|
| POST | /api/pedidos | CLIENTE, ADMIN | CrearPedidoDto | PedidoDetalleDto | 201, 400, 401, 404, 409 |
| GET | /api/pedidos | CLIENTE, ADMIN | - | List<PedidoResumenDto> | 200, 401 |
| GET | /api/pedidos/{id} | CLIENTE, ADMIN | - | PedidoDetalleDto | 200, 401, 404 |
| PUT | /api/pedidos/{id}/cancelar | CLIENTE, ADMIN | - | - | 204, 401, 404, 409 |
| GET | /api/admin/pedidos | ADMIN | - | List<PedidoResumenDto> | 200, 401, 403 |
| PUT | /api/admin/pedidos/{id}/estado?nuevoEstado=... | ADMIN | - (query: `nuevoEstado` de `EstadoPedido`) | - | 200, 400, 401, 403, 409 |

## Pendiente de añadir (aún no compartido)

* Autenticación (`AutenticacionUsuarioController`)
* Usuarios (`UsuarioController`)
* Productos (`VideoJuegoController`): endpoints adicionales si existen