package GameZone.GameZone.service;

import GameZone.GameZone.model.Genero;
import GameZone.GameZone.model.VideoJuego;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

// Bean de Spring de la capa de servicio. Es singleton, así que las listas se mantienen entre peticiones.
@Service
public class VideoJuegoService {

    // Los géneros son responsabilidad de GeneroService; aquí solo se consultan.
    private final GeneroService generoService;

    // Almacenamiento en memoria en lugar de base de datos (se pierde al reiniciar)
    private List<VideoJuego> videojuegos = new ArrayList<>();

    public VideoJuegoService(GeneroService generoService) {
        this.generoService = generoService;
        cargarDatosEjemplo();
    }

    // Carga videojuegos de prueba. Los géneros se piden a GeneroService, que es su dueño,
    // para que haya una única fuente de verdad.
    private void cargarDatosEjemplo() {
        Genero g1 = generoService.buscarPorId(1L);
        Genero g2 = generoService.buscarPorId(2L);
        Genero g3 = generoService.buscarPorId(3L);

        // Videojuegos de género RPG. Incluyen casos con distinto stock y destacado
        // para poder probar los filtros (por ejemplo, Elden Ring tiene stock 0).
        videojuegos.add(new VideoJuego(1L, "ZEL-BOTw-01", "The Legend of Zelda: Breath of the Wild", "Aventura épica en mundo abierto.", new BigDecimal("59.99"), 10, "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTDMHAphgJ1WqFE7ecJJr1WBInW1U3spDT3sBfJlYX45A&s=10", true, true, LocalDateTime.now().minusDays(15), g1, "SWITCH", "Nintendo"));
        videojuegos.add(new VideoJuego(2L, "W-3-WILD", "The Witcher 3: Wild Hunt", "Rol de fantasía oscura.", new BigDecimal("39.99"), 6, "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcR5R5a-YKwLnPi6dvRLTrJtzdIP86nCWFyV8g5FsPgsWw&s=10", true, true, LocalDateTime.now().minusDays(20), g1, "PC", "CD Projekt Red"));
        videojuegos.add(new VideoJuego(3L, "ELD-RING-03", "Elden Ring", "Acción RPG desafiante.", new BigDecimal("49.99"), 0, "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSirwsHzzCShA3Be6M9sLeqTawjqFof-XEMa79bc6y-VA&s=10", true, false, LocalDateTime.now().minusDays(5), g1, "PS5", "FromSoftware"));
        videojuegos.add(new VideoJuego(4L, "CYBER-2077", "Cyberpunk 2077", "RPG futurista en Night City.", new BigDecimal("29.99"), 12, "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRv3Xvaa2zKGTtDv5wYvejj9QXW5HYnCqqacHcrymN2Uw&s=10", true, true, LocalDateTime.now().minusDays(10), g1, "PC", "CD Projekt Red"));

        // Videojuegos de Acción
        videojuegos.add(new VideoJuego(5L, "GOD-RAGN-01", "God of War Ragnarök", "Acción mitológica nórdica.", new BigDecimal("69.99"), 4, "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSGc3lHeDHj4sAJx0H8ExjgYis9h53NDmtw4ewcSQDFYA&s=10", true, true, LocalDateTime.now().minusDays(25), g2, "PS5", "Santa Monica Studio"));
        videojuegos.add(new VideoJuego(6L, "HALO-INFIN", "Halo Infinite", "Shooter de acción espacial.", new BigDecimal("35.00"), 0, "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTgZWr-v27h_gFRmwgb1RusQjU1Sz_LPW29tfkfr07aZA&s=10", true, false, LocalDateTime.now().minusDays(30), g2, "XBOX", "343 Industries"));
        videojuegos.add(new VideoJuego(7L, "DOOM-ETERN", "Doom Eternal", "Acción frenética contra demonios.", new BigDecimal("19.99"), 15, "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSXvVbeyrPQcuO_-wMbOiWpto5vExiG7l_cGI-5qeSgZQ&s=10", true, false, LocalDateTime.now().minusDays(8), g2, "PC", "id Software"));
        videojuegos.add(new VideoJuego(8L, "HADES-GAME", "Hades", "Roguelike de acción rápida.", new BigDecimal("24.99"), 20, "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcT05gs-pcrIWl0io1uECqwewNXj6hM_zAK7mJsG9ucbXw&s=10", true, true, LocalDateTime.now().minusDays(12), g2, "SWITCH", "Supergiant Games"));

        // Videojuegos de Estrategia
        videojuegos.add(new VideoJuego(9L, "CIVIL-VI-01", "Civilization VI", "Estrategia por turnos global.", new BigDecimal("29.99"), 8, "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRXu7OoGz_Ez3H3L6eUeLMUhtJGAyRKJt-TreO_dDCYsQ&s=10", true, false, LocalDateTime.now().minusDays(18), g3, "PC", "Firaxis Games"));
        videojuegos.add(new VideoJuego(10L, "AGE-EMP-IV", "Age of Empires IV", "Estrategia en tiempo real medieval.", new BigDecimal("49.99"), 5, "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRqvK3w6zxPkELzCbzweL--g13Cc102hJ8SwMW7GTKrhA&s=10", true, true, LocalDateTime.now().minusDays(22), g3, "PC", "Relic Entertainment"));
        videojuegos.add(new VideoJuego(11L, "CITIES-SKYL", "Cities: Skylines", "Simulador de construcción de ciudades.", new BigDecimal("27.50"), 14, "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQUXAwG1mBDfgkC2c3bkHo9awHF-bBxfNvUVVQawA5yCw&s=10", true, false, LocalDateTime.now().minusDays(3), g3, "PC", "Colossal Order"));

        // Videojuego inactivo (activo = false): sirve para comprobar que los listados públicos lo ocultan
        videojuegos.add(new VideoJuego(12L, "OLD-GAME-99", "Videojuego Descartado Clásico", "Antiguo título retirado del catálogo.", new BigDecimal("9.99"), 0, "https://shared.fastly.steamstatic.com/store_item_assets/steam/apps/292030/header.jpg", false, false, LocalDateTime.now().minusDays(120), g1, "PC", "Desarrolladora Clásica"));
    }

    // Devuelve todos los videojuegos, también los inactivos (pensado para el panel de administración)
    public List<VideoJuego> listarTodosAdmin() {
        return videojuegos;
    }

    // Solo los videojuegos activos y marcados como destacados (para la portada)
    public List<VideoJuego> listarDestacados() {
        List<VideoJuego> resultado = new ArrayList<>();
        for (VideoJuego v : videojuegos) {
            if (v.isActivo() && v.isDestacado()) {
                resultado.add(v);
            }
        }
        return resultado;
    }

    // Búsqueda por id con equals() porque Long es objeto. Devuelve null si no existe.
    public VideoJuego buscarPorId(Long id) {
        for (VideoJuego v : videojuegos) {
            if (v.getId().equals(id)) {
                return v;
            }
        }
        return null;
    }

    // El SKU es el código único del producto; se compara ignorando mayúsculas/minúsculas
    public VideoJuego buscarPorSku(String sku) {
        for (VideoJuego v : videojuegos) {
            if (v.getSku().equalsIgnoreCase(sku)) {
                return v;
            }
        }
        return null;
    }

    // Videojuegos activos de un género. Se comprueba que el género no sea null
    // para evitar un NullPointerException al llamar a getId().
    public List<VideoJuego> buscarPorGeneroId(Long generoId) {
        List<VideoJuego> resultado = new ArrayList<>();
        for (VideoJuego v : videojuegos) {
            if (v.isActivo() && v.getGenero() != null && v.getGenero().getId().equals(generoId)) {
                resultado.add(v);
            }
        }
        return resultado;
    }

    // Indica si algún videojuego (también los retirados) pertenece al género.
    // Los retirados cuentan porque siguen referenciando el género.
    public boolean existenVideojuegosDeGenero(Long generoId) {
        for (VideoJuego v : videojuegos) {
            if (v.getGenero() != null && v.getGenero().getId().equals(generoId)) {
                return true;
            }
        }
        return false;
    }

    // Videojuegos activos con stock igual o inferior al umbral (útil para avisos de reposición)
    public List<VideoJuego> listarStockBajo(int umbral) {
        List<VideoJuego> resultado = new ArrayList<>();
        for (VideoJuego v : videojuegos) {
            if (v.isActivo() && v.getStock() <= umbral) {
                resultado.add(v);
            }
        }
        return resultado;
    }

    // Filtrado combinado del catálogo. Todos los parámetros son opcionales: si vienen
    // a null (o vacíos) ese filtro se ignora. Cada filtro descarta con "continue" los
    // que no cumplen, así solo se añaden los que pasan todas las condiciones.
    public List<VideoJuego> listarFiltrados(Long categoriaId, String q, BigDecimal precioMin, BigDecimal precioMax,
                                            Boolean soloDisponibles, String orden, String direccion, String plataforma) {
        List<VideoJuego> resultado = new ArrayList<>();

        for (VideoJuego v : videojuegos) {
            // Los juegos inactivos nunca aparecen en el catálogo público
            if (!v.isActivo()) {
                continue;
            }

            // Filtro por género
            if (categoriaId != null) {
                if (v.getGenero() == null || !v.getGenero().getId().equals(categoriaId)) {
                    continue;
                }
            }

            // Búsqueda de texto: coincide si aparece en el nombre o en la descripción,
            if (q != null && !q.isEmpty()) {
                String nombreLower = v.getNombre().toLowerCase();
                String descLower = v.getDescripcion().toLowerCase();
                String queryLower = q.toLowerCase();
                if (!nombreLower.contains(queryLower) && !descLower.contains(queryLower)) {
                    continue;
                }
            }

            // Rango de precios. Se usa compareTo() porque BigDecimal no se compara con < o >
            // (y así se evitan errores de precisión de double).
            if (precioMin != null) {
                if (v.getPrecio().compareTo(precioMin) < 0) {
                    continue;
                }
            }

            if (precioMax != null) {
                if (v.getPrecio().compareTo(precioMax) > 0) {
                    continue;
                }
            }

            // Si se pide solo disponibles, se descartan los que no tienen stock
            if (soloDisponibles != null && soloDisponibles) {
                if (v.getStock() <= 0) {
                    continue;
                }
            }

            // Filtro por plataforma, ignorando mayúsculas/minúsculas
            if (plataforma != null && !plataforma.isEmpty()) {
                if (!v.getPlataforma().equalsIgnoreCase(plataforma)) {
                    continue;
                }
            }

            resultado.add(v);
        }

        return resultado;
    }
}