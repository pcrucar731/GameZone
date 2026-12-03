# GameZone API — Documentación de Endpoints

- **URL base:** `http://localhost:8081`
- **Autenticación:** Cabecera `Authorization: Bearer <tu_token>` en rutas protegidas.
- **Permisos de administración:** Las rutas `/api/admin/**` requieren rol `ADMIN`.

---

## Autenticación (`AutenticacionUsuarioController`)

| Método | Ruta | Auth / Rol | Body / Parámetros | Respuesta |
| :--- | :--- | :--- | :--- | :--- |
| `POST` | `/api/auth/registro` | Público | JSON (`RegistroDto`: `email`, `password`, etc.) | `201 Created` (`AuthRespuestaDto`) |
| `POST` | `/api/auth/login` | Público | JSON (`LoginDto`: `email`, `password`) | `200 OK` (`AuthRespuestaDto`) |

---

## Carrito (`CarritoController`)

| Método | Ruta | Auth / Rol | Body / Parámetros | Respuesta |
| :--- | :--- | :--- | :--- | :--- |
| `GET` | `/api/carrito` | Bearer | — | `200 OK` (`CarritoDto`) |
| `POST` | `/api/carrito/lineas` | Bearer | JSON (`AnadirLineaDto`) | `200 OK` (`CarritoDto`) |
| `PUT` | `/api/carrito/lineas/{productoId}` | Bearer | Path: `productoId`; JSON (`CambiarCantidadDto`) | `200 OK` (`CarritoDto`) |
| `DELETE` | `/api/carrito/lineas/{productoId}` | Bearer | Path: `productoId` | `200 OK` (`CarritoDto`) |
| `DELETE` | `/api/carrito` | Bearer | — | `204 No Content` |

---

## Géneros / Categorías (`GeneroController`)

| Método | Ruta | Auth / Rol | Body / Parámetros | Respuesta |
| :--- | :--- | :--- | :--- | :--- |
| `GET` | `/api/categorias` | Bearer / Público | — | `200 OK` (`List<CategoriaDto>`) |
| `GET` | `/api/categorias/{id}` | Bearer / Público | Path: `id` | `200 OK` (`CategoriaDto`) |
| `GET` | `/api/admin/categorias` | Bearer (`ADMIN`) | — | `200 OK` (`List<CategoriaDto>`) |
| `POST` | `/api/admin/categorias` | Bearer (`ADMIN`) | JSON (`CategoriaCrearDto`: `nombre`, `descripcion`) | `201 Created` (`CategoriaDto`) / `409 Conflict` si ya existe |
| `PUT` | `/api/admin/categorias/{id}` | Bearer (`ADMIN`) | Path: `id`; JSON (`CategoriaCrearDto`: `nombre`, `descripcion`) | `200 OK` (`CategoriaDto`) |
| `DELETE` | `/api/admin/categorias/{id}` | Bearer (`ADMIN`) | Path: `id` | `204 No Content` / `409 Conflict` si tiene videojuegos |

---

## Pedidos (`PedidoController`)

| Método | Ruta | Auth / Rol | Body / Parámetros | Respuesta |
| :--- | :--- | :--- | :--- | :--- |
| `POST` | `/api/pedidos` | Bearer | JSON (`CrearPedidoDto`: `direccionEnvio`, `lineas` con `videoJuegoId` y `cantidad`) | `201 Created` (`PedidoDetalleDto`) |
| `GET` | `/api/pedidos` | Bearer | — | `200 OK` (`List<PedidoResumenDto>`) |
| `GET` | `/api/pedidos/{id}` | Bearer | Path: `id` | `200 OK` (`PedidoDetalleDto`) |
| `PUT` | `/api/pedidos/{id}/cancelar` | Bearer | Path: `id` | `204 No Content` |
| `GET` | `/api/admin/pedidos` | Bearer (`ADMIN`) | — | `200 OK` (`List<PedidoResumenDto>`) / `403` si no es admin |
| `PUT` | `/api/admin/pedidos/{id}/estado` | Bearer (`ADMIN`) | Path: `id`; Query: `nuevoEstado` (`EstadoPedido`) | `200 OK` / `403` si no es admin |

---

## Ejemplos de Body (`raw → JSON`)

### Crear categoría (`POST /api/admin/categorias`)
```json
{
  "nombre": "Deportes",
  "descripcion": "Juegos deportivos y de carreras"
}