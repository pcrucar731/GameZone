package GameZone.GameZone.controller;

import GameZone.GameZone.dto.RolActualizarDto;
import GameZone.GameZone.dto.UsuarioActualizarDto;
import GameZone.GameZone.dto.UsuarioDto;
import GameZone.GameZone.model.Usuario;
import GameZone.GameZone.service.UsuarioActualService;
import GameZone.GameZone.service.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

// Controlador REST para usuarios: perfil propio y zona de administración.
@RestController
public class UsuarioController {

    private final UsuarioService usuarioService;
    // Nos dice qué usuario ha iniciado sesión en cada petición.
    private final UsuarioActualService usuarioActualService;

    // Spring injecta los dos servicios al crear el controlador.
    public UsuarioController(UsuarioService usuarioService, UsuarioActualService usuarioActualService) {
        this.usuarioService = usuarioService;
        this.usuarioActualService = usuarioActualService;
    }

    // Devuelve el perfil del usuario que ha iniciado sesión.
    @GetMapping("/api/usuarios/me")
    public ResponseEntity<UsuarioDto> obtenerMiPerfil() {
        // Si no hay sesión, error 401.
        Usuario actual = usuarioActualService.getUsuarioActual();
        if (actual == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        return ResponseEntity.ok(new UsuarioDto(actual));
    }

    // El usuario logged puede editar su propio perfil.
    @PutMapping("/api/usuarios/me")
    public ResponseEntity<UsuarioDto> actualizarMiPerfil(@RequestBody UsuarioActualizarDto dto) {
        Usuario actual = usuarioActualService.getUsuarioActual();
        if (actual == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        // El servicio hace los cambios; aquí solo comprobamos la sesión.
        Usuario actualizado = usuarioService.actualizarPerfil(actual.getUid(), dto);
        return ResponseEntity.ok(new UsuarioDto(actualizado));
    }

    // Lista todos los usuarios, solo para administradores.
    @GetMapping("/api/admin/usuarios")
    public ResponseEntity<List<UsuarioDto>> listarUsuariosAdmin() {
        // Si no es admin, error 403 (prohibido).
        if (!usuarioActualService.esAdmin()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        // Pasamos de entidad a DTO para no devolver el modelo tal cual.
        List<Usuario> listaOriginal = usuarioService.listarTodos();
        List<UsuarioDto> listaDto = new ArrayList<>();
        for (Usuario u : listaOriginal) {
            listaDto.add(new UsuarioDto(u));
        }
        return ResponseEntity.ok(listaDto);
    }

    // Cambia el rol de un usuario (por ejemplo, hacerlo admin).
    @PutMapping("/api/admin/usuarios/{id}/rol")
    public ResponseEntity<Void> cambiarRolUsuario(@PathVariable Long id, @RequestBody RolActualizarDto dto) {
        if (!usuarioActualService.esAdmin()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        // Si el usuario no existe, error 404.
        Usuario u = usuarioService.cambiarRol(id, dto.getRol());
        if (u == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok().build();
    }
}