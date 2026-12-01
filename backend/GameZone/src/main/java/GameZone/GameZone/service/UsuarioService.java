package GameZone.GameZone.service;

import GameZone.GameZone.exception.RecursoNoEncontradoException;
import GameZone.GameZone.model.Rol;
import GameZone.GameZone.model.Usuario;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class UsuarioService {

    // Almacenamiento en memoria para mantener los datos entre peticiones
    private final List<Usuario> usuarios = new ArrayList<>();
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
        cargarDatosEjemplo();
    }

    // Usuarios de prueba. Las contraseñas se guardan cifradas con BCrypt:
    //   admin@tienda.com   / Admin123
    //   cliente@tienda.com / Cliente123
    private void cargarDatosEjemplo() {
        usuarios.add(new Usuario(1L, "admin-uid-123", "admin@tienda.com", passwordEncoder.encode("Admin123"), "Administrador", "Calle Principal 1", Rol.ADMIN, LocalDateTime.now().minusDays(30)));
        usuarios.add(new Usuario(2L, "client-uid-456", "cliente@tienda.com", passwordEncoder.encode("Cliente123"), "Cliente Pruebas", "Avenida de Madrid 23", Rol.CLIENTE, LocalDateTime.now().minusDays(10)));
    }

    public List<Usuario> listarTodos() {
        return usuarios;
    }

    // Lanza 404 si no existe
    public Usuario buscarPorId(Long id) {
        for (Usuario u : usuarios) {
            if (u.getId() != null && u.getId().equals(id)) {
                return u;
            }
        }
        throw new RecursoNoEncontradoException("No existe el usuario con id " + id);
    }

    // Devuelve null si no existe (se usa para saber si algo está libre)
    public Usuario buscarPorUid(String uid) {
        if (uid == null) return null;
        for (Usuario u : usuarios) {
            if (u.getUid() != null && u.getUid().equals(uid)) {
                return u;
            }
        }
        return null;
    }

    // Devuelve null si no existe: lo necesitan el registro (409 si ya existe) y el login
    public Usuario buscarPorEmail(String email) {
        if (email == null) return null;
        for (Usuario u : usuarios) {
            if (u.getEmail() != null && u.getEmail().equalsIgnoreCase(email)) {
                return u;
            }
        }
        return null;
    }

    // Guarda un nuevo usuario
    public Usuario guardar(Usuario usuario) {
        if (usuario != null) {
            usuarios.add(usuario);
        }
        return usuario;
    }

    // Actualiza nombre y dirección (404 si el usuario no existe)
    public Usuario actualizarDatosPersonales(Long id, String nuevoNombre, String nuevaDireccion) {
        Usuario usuario = buscarPorId(id);
        if (nuevoNombre != null && !nuevoNombre.isBlank()) {
            usuario.setNombre(nuevoNombre);
        }
        if (nuevaDireccion != null && !nuevaDireccion.isBlank()) {
            usuario.setDireccionEnvio(nuevaDireccion);
        }
        return usuario;
    }

    // Cambia el rol de un usuario (404 si no existe)
    public Usuario cambiarRol(Long id, Rol nuevoRol) {
        Usuario usuario = buscarPorId(id);
        if (nuevoRol != null) {
            usuario.setRol(nuevoRol);
        }
        return usuario;
    }
}