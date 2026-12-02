package GameZone.GameZone.controller;

import GameZone.GameZone.dto.AnadirLineaDto;
import GameZone.GameZone.dto.CambiarCantidadDto;
import GameZone.GameZone.dto.CarritoDto;
import GameZone.GameZone.service.CarritoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class CarritoController {

    private final CarritoService carritoService;

    public CarritoController(CarritoService carritoService) {
        this.carritoService = carritoService;
    }

    @GetMapping("/api/carrito")
    public ResponseEntity<CarritoDto> ver() {
        return ResponseEntity.ok(carritoService.obtener());
    }

    @PostMapping("/api/carrito/lineas")
    public ResponseEntity<CarritoDto> anadir(@RequestBody AnadirLineaDto dto) {
        return ResponseEntity.ok(carritoService.anadirLinea(dto));
    }

    @PutMapping("/api/carrito/lineas/{productoId}")
    public ResponseEntity<CarritoDto> cambiarCantidad(@PathVariable Long productoId,
                                                      @RequestBody CambiarCantidadDto dto) {
        return ResponseEntity.ok(carritoService.cambiarCantidad(productoId, dto));
    }

    @DeleteMapping("/api/carrito/lineas/{productoId}")
    public ResponseEntity<CarritoDto> quitar(@PathVariable Long productoId) {
        return ResponseEntity.ok(carritoService.quitarLinea(productoId));
    }

    @DeleteMapping("/api/carrito")
    public ResponseEntity<Void> vaciar() {
        carritoService.vaciar();
        return ResponseEntity.noContent().build();
    }
}