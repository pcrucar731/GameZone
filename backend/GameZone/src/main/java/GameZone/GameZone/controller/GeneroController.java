package GameZone.GameZone.controller;

import GameZone.GameZone.dto.CategoriaCrearDto;
import GameZone.GameZone.dto.CategoriaDto;
import GameZone.GameZone.exception.ConflictoException;
import GameZone.GameZone.service.GeneroService;
import GameZone.GameZone.service.VideoJuegoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class GeneroController {

    private final GeneroService generoService;
    private final VideoJuegoService videoJuegoService;

    public GeneroController(GeneroService generoService, VideoJuegoService videoJuegoService) {
        this.generoService = generoService;
        this.videoJuegoService = videoJuegoService;
    }

    @GetMapping("/api/categorias")
    public ResponseEntity<List<CategoriaDto>> listar() {
        return ResponseEntity.ok(generoService.listar());
    }

    @GetMapping("/api/categorias/{id}")
    public ResponseEntity<CategoriaDto> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(generoService.obtener(id));
    }

    @GetMapping("/api/admin/categorias")
    public ResponseEntity<List<CategoriaDto>> listarAdmin() {
        return ResponseEntity.ok(generoService.listar());
    }

    @PostMapping("/api/admin/categorias")
    public ResponseEntity<CategoriaDto> crear(@RequestBody CategoriaCrearDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(generoService.crear(dto));
    }

    @PutMapping("/api/admin/categorias/{id}")
    public ResponseEntity<CategoriaDto> modificar(@PathVariable Long id, @RequestBody CategoriaCrearDto dto) {
        return ResponseEntity.ok(generoService.modificar(id, dto));
    }

    @DeleteMapping("/api/admin/categorias/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        generoService.buscarPorId(id); // 404 si no existe
        if (videoJuegoService.existenVideojuegosDeGenero(id)) {
            throw new ConflictoException("No se puede eliminar un género que tiene videojuegos");
        }
        generoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}