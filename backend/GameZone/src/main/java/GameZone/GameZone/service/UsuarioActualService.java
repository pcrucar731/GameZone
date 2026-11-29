package GameZone.GameZone.service;

import GameZone.GameZone.model.Rol;
import GameZone.GameZone.model.Usuario;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.RequestScope;

// @Service registra la clase como bean de Spring para poder inyectarla en otras clases.
// @RequestScope hace que se cree una instancia nueva por cada petición HTTP, así el
// usuario actual de una petición no se mezcla con el de otra.
@Service
@RequestScope
public class UsuarioActualService {

    // Inyección de dependencias: se declara final para que no cambie una vez asignado
    private final UsuarioService usuarioService;

    // Usuario para las pruebas iniciales sin usar tokens
    // Es un valor fijo temporal; más adelante se sustituiría por el uid sacado del token
    private String uidActual = "client-uid-456";

    // Inyección por constructor: Spring pasa automáticamente el UsuarioService.
    // Es la forma recomendada porque deja claras las dependencias y facilita los tests.
    public UsuarioActualService(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // Permite cambiar el uid del usuario actual, por ejemplo desde un filtro o interceptor
    public void setUidActual(String uidActual) {
        this.uidActual = uidActual;
    }

    // Devuelve el usuario asociado al uid actual.
    public Usuario getUsuarioActual() {
        Usuario u = usuarioService.buscarPorUid(uidActual);
        if (u == null) {
            // Si no existe, devuelve el primero
            return usuarioService.listarTodos().get(0);
        }
        return u;
    }

    // Comprueba si el usuario actual tiene rol de administrador.
    // Se comprueba null antes de leer el rol para evitar un NullPointerException.
    public boolean esAdmin() {
        Usuario actual = getUsuarioActual();
        return actual != null && actual.getRol() == Rol.ADMIN;
    }
}