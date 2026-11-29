package GameZone.GameZone.controller;

import GameZone.GameZone.dto.StockDto;
import GameZone.GameZone.dto.VideoJuegoDetalleDto;
import GameZone.GameZone.dto.VideoJuegoResumenDto;
import GameZone.GameZone.model.VideoJuego;
import GameZone.GameZone.service.VideoJuegoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

// Controlador REST: atiende las peticiones y devuelve JSON.
@RestController
public class VideoJuegoController {

    private final VideoJuegoService videoJuegoService;

    // Spring injecta el servicio aquí al crear el controlador.
    public VideoJuegoController(VideoJuegoService videoJuegoService) {
        this.videoJuegoService = videoJuegoService;
    }

    // Lista productos con filtros opcionales (categoría, texto, precio...).
    @GetMapping("/api/productos")
    public ResponseEntity<List<VideoJuegoResumenDto>> listarProductos(
            // Todos los filtros son opcionales; si no llegan valen null.
            @RequestParam(required = false) Long categoriaId,
            @RequestParam(required = false) String q,
            @RequestParam(required = false) BigDecimal precioMin,
            @RequestParam(required = false) BigDecimal precioMax,
            @RequestParam(required = false) Boolean soloDisponibles,
            @RequestParam(required = false) String orden,
            @RequestParam(required = false) String direccion,
            @RequestParam(required = false) String plataforma) {

        // Si el precio mínimo es mayor que el máximo, error 400.
        if (precioMin != null && precioMax != null && precioMin.compareTo(precioMax) > 0) {
            return ResponseEntity.badRequest().build();
        }

        // El servicio hace el filtrado; el controlador solo prepara la respuesta.
        List<VideoJuego> listaOriginal = videoJuegoService.listarFiltrados(
                categoriaId, q, precioMin, precioMax, soloDisponibles, orden, direccion, plataforma);

        // Pasamos de entidad a DTO para no devolver el modelo tal cual.
        List<VideoJuegoResumenDto> listaDto = new ArrayList<>();
        for (VideoJuego v : listaOriginal) {
            VideoJuegoResumenDto dto = new VideoJuegoResumenDto(v);
            listaDto.add(dto);
        }

        return ResponseEntity.ok(listaDto);
    }

    // Productos destacados de la portada.
    @GetMapping("/api/productos/destacados")
    public ResponseEntity<List<VideoJuegoResumenDto>> listarDestacados() {
        List<VideoJuego> listaOriginal = videoJuegoService.listarDestacados();
        List<VideoJuegoResumenDto> listaDto = new ArrayList<>();
        for (VideoJuego v : listaOriginal) {
            listaDto.add(new VideoJuegoResumenDto(v));
        }
        return ResponseEntity.ok(listaDto);
    }

    // Busca un producto por su id (el {id} viene de la URL).
    @GetMapping("/api/productos/{id}")
    public ResponseEntity<VideoJuegoDetalleDto> obtenerPorId(@PathVariable Long id) {
        VideoJuego v = videoJuegoService.buscarPorId(id);
        // 404 si no existe o está dado de baja.
        if (v == null || !v.isActivo()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        VideoJuegoDetalleDto dto = new VideoJuegoDetalleDto(v);
        return ResponseEntity.ok(dto);
    }

    // Lo mismo pero buscando por SKU (código único del producto).
    @GetMapping("/api/productos/sku/{sku}")
    public ResponseEntity<VideoJuegoDetalleDto> obtenerPorSku(@PathVariable String sku) {
        VideoJuego v = videoJuegoService.buscarPorSku(sku);
        if (v == null || !v.isActivo()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        VideoJuegoDetalleDto dto = new VideoJuegoDetalleDto(v);
        return ResponseEntity.ok(dto);
    }

    // Productos de una categoría concreta.
    @GetMapping("/api/categorias/{id}/productos")
    public ResponseEntity<List<VideoJuegoResumenDto>> listarPorCategoria(@PathVariable Long id) {
        List<VideoJuego> listaOriginal = videoJuegoService.buscarPorGeneroId(id);
        List<VideoJuegoResumenDto> listaDto = new ArrayList<>();
        for (VideoJuego v : listaOriginal) {
            listaDto.add(new VideoJuegoResumenDto(v));
        }
        return ResponseEntity.ok(listaDto);
    }

    // Listado completo para administradores (con más detalle).
    @GetMapping("/api/admin/productos")
    public ResponseEntity<List<VideoJuegoDetalleDto>> listarTodosAdmin() {
        List<VideoJuego> listaOriginal = videoJuegoService.listarTodosAdmin();
        List<VideoJuegoDetalleDto> listaDto = new ArrayList<>();
        for (VideoJuego v : listaOriginal) {
            listaDto.add(new VideoJuegoDetalleDto(v));
        }
        return ResponseEntity.ok(listaDto);
    }

    // Productos con poco stock; el umbral por defecto es 5.
    @GetMapping("/api/admin/productos/stock-bajo")
    public ResponseEntity<List<VideoJuegoResumenDto>> stockBajo(@RequestParam(defaultValue = "5") int umbral) {
        List<VideoJuego> listaOriginal = videoJuegoService.listarStockBajo(umbral);
        List<VideoJuegoResumenDto> listaDto = new ArrayList<>();
        for (VideoJuego v : listaOriginal) {
            listaDto.add(new VideoJuegoResumenDto(v));
        }
        return ResponseEntity.ok(listaDto);
    }

    // No borra el producto de verdad, solo lo marca como inactivo
    // para no perder el histórico de pedidos.
    @DeleteMapping("/api/admin/productos/{id}")
    public ResponseEntity<Void> retirarProducto(@PathVariable Long id) {
        VideoJuego v = videoJuegoService.buscarPorId(id);
        if (v == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        v.setActivo(false);
        return ResponseEntity.noContent().build();
    }

    // Suma o resta stock. El JSON del body se convierte en StockDto.
    @PutMapping("/api/admin/productos/{id}/stock")
    public ResponseEntity<Void> modificarStock(@PathVariable Long id, @RequestBody StockDto stockDto) {
        VideoJuego v = videoJuegoService.buscarPorId(id);
        if (v == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        // Si al restar el stock queda por debajo de 0, error 409.
        int nuevoStock = v.getStock() + stockDto.getCantidad();
        if (nuevoStock < 0) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        v.setStock(nuevoStock);
        return ResponseEntity.ok().build();
    }

    // Vuelve a activar un producto que se había retirado.
    @PutMapping("/api/admin/productos/{id}/reactivar")
    public ResponseEntity<Void> reactivarProducto(@PathVariable Long id) {
        VideoJuego v = videoJuegoService.buscarPorId(id);
        if (v == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        v.setActivo(true);
        return ResponseEntity.ok().build();
    }
}