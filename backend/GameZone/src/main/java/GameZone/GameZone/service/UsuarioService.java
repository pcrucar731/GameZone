package GameZone.GameZone.service;

import GameZone.GameZone.dto.UsuarioActualizarDto;
import GameZone.GameZone.model.Rol;
import GameZone.GameZone.model.Usuario;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

// Bean de Spring de la capa de servicio. Es singleton, así la lista se mantiene entre peticiones.
@Service
public class UsuarioService {

    // Almacenamiento en memoria en lugar de base de datos
    private List<Usuario> usuarios = new ArrayList<>();

    public UsuarioService() {
        cargarDatosEjemplo();
    }

    // Crea un admin y un cliente de prueba para probar los permisos por rol
    private void cargarDatosEjemplo() {
        // Usuario Admin de prueba
        usuarios.add(new Usuario(1L, "admin-uid-123", "admin@tienda.com", "hash123", "Administrador", "Calle Principal 1", Rol.ADMIN, LocalDateTime.now().minusDays(30)));
        // Usuario Cliente de prueba
        usuarios.add(new Usuario(2L, "client-uid-456", "cliente@tienda.com", "hash456", "Cliente Pruebas", "Avenida de América 23", Rol.CLIENTE, LocalDateTime.now().minusDays(10)));
    }

    public List<Usuario> listarTodos() {
        return usuarios;
    }

    // Busca por id con equals() porque Long es objeto. Devuelve null si no existe.
    public Usuario buscarPorId(Long id) {
        for (Usuario u : usuarios) {
            if (u.getId().equals(id)) {
                return u;
            }
        }
        return null;
    }

    // Busca por uid (identificador de autenticación); se comprueba null para evitar NullPointerException.
    public Usuario buscarPorUid(String uid) {
        for (Usuario u : usuarios) {
            if (u.getUid() != null && u.getUid().equals(uid)) {
                return u;
            }
        }
        return null;
    }

    // Actualiza solo nombre y dirección mediante un DTO, y únicamente los campos informados.
    public Usuario actualizarPerfil(String uid, UsuarioActualizarDto dto) {
        Usuario usuario = buscarPorUid(uid);
        if (usuario != null) {
            if (dto.getNombre() != null) {
                usuario.setNombre(dto.getNombre());
            }
            if (dto.getDireccionEnvio() != null) {
                usuario.setDireccionEnvio(dto.getDireccionEnvio());
            }
        }
        return usuario;
    }

    // Operación sensible, separada del perfil: debería hacerla solo un administrador.
    public Usuario cambiarRol(Long id, Rol nuevoRol) {
        Usuario usuario = buscarPorId(id);
        if (usuario != null) {
            usuario.setRol(nuevoRol);
        }
        return usuario;
    }
}