package GameZone.GameZone.service;

import GameZone.GameZone.model.Rol;
import GameZone.GameZone.model.Usuario;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class UsuarioService {

    // Almacenamiento en memoria para mantener los datos entre peticiones
    private final List<Usuario> usuarios = new ArrayList<>();

    public UsuarioService() {
        cargarDatosEjemplo();
    }

    // Inicializa usuarios de prueba (Admin y Cliente)
    private void cargarDatosEjemplo() {
        usuarios.add(new Usuario(1L, "admin-uid-123", "admin@tienda.com", "hash123", "Administrador", "Calle Principal 1", Rol.ADMIN, LocalDateTime.now().minusDays(30)));
        usuarios.add(new Usuario(2L, "client-uid-456", "cliente@tienda.com", "hash456", "Cliente Pruebas", "Avenida de Madrid 23", Rol.CLIENTE, LocalDateTime.now().minusDays(10)));
    }

    public List<Usuario> listarTodos() {
        return usuarios;
    }

    public Usuario buscarPorId(Long id) {
        if (id == null) return null;
        for (Usuario u : usuarios) {
            if (u.getId() != null && u.getId().equals(id)) {
                return u;
            }
        }
        return null;
    }

    public Usuario buscarPorUid(String uid) {
        if (uid == null) return null;
        for (Usuario u : usuarios) {
            if (u.getUid() != null && u.getUid().equals(uid)) {
                return u;
            }
        }
        return null;
    }

    // metodo para buscar al usuario durante el login
    public Usuario buscarPorEmail(String email) {
        if (email == null) return null;
        for (Usuario u : usuarios) {
            if (u.getEmail() != null && u.getEmail().equalsIgnoreCase(email)) {
                return u;
            }
        }
        return null;
    }

    // guarda nuevo usuario
    public Usuario guardar(Usuario usuario) {
        if (usuario != null) {
            usuarios.add(usuario);
        }
        return usuario;
    }

    // Actualiza nombre y la direccion
    public Usuario actualizarDatosPersonales(Long id, String nuevoNombre, String nuevaDireccion) {
        Usuario usuario = buscarPorId(id);
        if (usuario != null) {
            if (nuevoNombre != null && !nuevoNombre.isBlank()) {
                usuario.setNombre(nuevoNombre);
            }
            if (nuevaDireccion != null && !nuevaDireccion.isBlank()) {
                usuario.setDireccionEnvio(nuevaDireccion);
            }
        }
        return usuario;
    }

    // Cambia el rol de un usuario de forma segura
    public Usuario cambiarRol(Long id, Rol nuevoRol) {
        Usuario usuario = buscarPorId(id);
        if (usuario != null && nuevoRol != null) {
            usuario.setRol(nuevoRol);
        }
        return usuario;
    }
}