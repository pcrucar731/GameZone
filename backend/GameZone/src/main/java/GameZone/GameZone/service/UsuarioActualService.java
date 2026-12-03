package GameZone.GameZone.service;

import GameZone.GameZone.model.Rol;
import GameZone.GameZone.model.Usuario;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioActualService {

    private final UsuarioService usuarioService;

    public UsuarioActualService(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // Obtiene el usuario autenticado actual a partir del token verificado
    public Usuario getUsuarioActual() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated() || "anonymousUser".equals(authentication.getPrincipal())) {
            return null;
        }

        String email = authentication.getName();
        return usuarioService.buscarPorEmail(email);
    }

    // Comprueba si el usuario actual tiene rol ADMIN
    public boolean esAdmin() {
        Usuario usuario = getUsuarioActual();
        return usuario != null && usuario.getRol() == Rol.ADMIN;
    }
}