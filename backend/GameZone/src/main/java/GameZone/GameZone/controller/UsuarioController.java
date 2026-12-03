package GameZone.GameZone.controller;

import GameZone.GameZone.model.Rol;
import GameZone.GameZone.model.Usuario;
import GameZone.GameZone.service.UsuarioActualService;
import GameZone.GameZone.service.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class UsuarioController {

    private final UsuarioService usuarioService;
    private final UsuarioActualService usuarioActualService;

    public UsuarioController(UsuarioService usuarioService, UsuarioActualService usuarioActualService) {
        this.usuarioService = usuarioService;
        this.usuarioActualService = usuarioActualService;
    }

    // Obtener los datos del usuario autenticado actualmente y su rol
    @GetMapping("/usuarios/me")
    public ResponseEntity<Usuario> obtenerPerfilMe() {
        Usuario usuarioActual = usuarioActualService.getUsuarioActual();
        if (usuarioActual == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        return ResponseEntity.ok(usuarioActual);
    }

    // Modificar el nombre y la dirección de envío del usuario autenticado
    @PutMapping("/usuarios/me")
    public ResponseEntity<Usuario> actualizarPerfilMe(@RequestBody Map<String, String> datosActualizacion) {
        Usuario usuarioActual = usuarioActualService.getUsuarioActual();
        if (usuarioActual == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        String nuevoNombre = datosActualizacion.get("nombre");
        String nuevaDireccion = datosActualizacion.get("direccionEnvio");

        Usuario actualizado = usuarioService.actualizarDatosPersonales(usuarioActual.getId(), nuevoNombre, nuevaDireccion);
        if (actualizado == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(actualizado);
    }

    // Listar todos los usuarios de la plataforma (Exclusivo para administradores)
    @GetMapping("/admin/usuarios")
    public ResponseEntity<List<Usuario>> listarUsuariosAdmin() {
        if (!usuarioActualService.esAdmin()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        List<Usuario> usuarios = usuarioService.listarTodos();
        return ResponseEntity.ok(usuarios);
    }

    // Cambiar el rol de un usuario específico por su ID (Exclusivo para administradores)
    @PutMapping("/admin/usuarios/{id}/rol")
    public ResponseEntity<Usuario> cambiarRolAdmin(@PathVariable Long id, @RequestParam Rol nuevoRol) {
        if (!usuarioActualService.esAdmin()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        Usuario usuarioModificado = usuarioService.cambiarRol(id, nuevoRol);
        if (usuarioModificado == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(usuarioModificado);
    }
}