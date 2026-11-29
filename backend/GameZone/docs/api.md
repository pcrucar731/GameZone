# API REST de GameZone

Las rutas de administración empiezan por `/api/admin` y requieren rol ADMIN.

## Categorías (género)

| Método | Ruta | Rol | DTO de entrada | DTO de salida | Respuestas |
|--------|------|-----|----------------|---------------|------------|
| GET | /api/categorias | Público | - | List<CategoriaDto> | 200 |
| GET | /api/categorias/{id} | Público | - | CategoriaDto | 200, 404 |
| GET | /api/admin/categorias | ADMIN | - | List<CategoriaDto> | 200 |
| POST | /api/admin/categorias | ADMIN | CategoriaCrearDto | CategoriaDto | 201, 400, 409 |
| PUT | /api/admin/categorias/{id} | ADMIN | CategoriaCrearDto | CategoriaDto | 200, 400, 404, 409 |
| DELETE | /api/admin/categorias/{id} | ADMIN | - | - | 204, 404, 409 |