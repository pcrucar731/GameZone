package GameZone.GameZone.service;

import GameZone.GameZone.dto.AuthRespuestaDto;
import GameZone.GameZone.dto.LoginDto;
import GameZone.GameZone.dto.RegistroDto;
import GameZone.GameZone.exception.ConflictoException;
import GameZone.GameZone.exception.CredencialesInvalidasException;
import GameZone.GameZone.exception.PeticionInvalidaException;
import GameZone.GameZone.model.Rol;
import GameZone.GameZone.model.Usuario;
import GameZone.GameZone.security.JwtUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.UUID;

@Service
public class AutenticacionService {

    private final UsuarioService usuarioService;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;
    private final String adminEmails;

    public AutenticacionService(UsuarioService usuarioService, JwtUtil jwtUtil,
                                PasswordEncoder passwordEncoder,
                                @Value("${tienda.admins}") String adminEmails) {
        this.usuarioService = usuarioService;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
        this.adminEmails = adminEmails;
    }

    // Crea el usuario (CLIENTE, o ADMIN si su correo está en tienda.admins) y devuelve su token
    public AuthRespuestaDto registrar(RegistroDto dto) {
        if (dto.getEmail() == null || dto.getEmail().isBlank()
                || dto.getPassword() == null || dto.getPassword().isBlank()) {
            throw new PeticionInvalidaException("El email y la contraseña son obligatorios");
        }
        if (dto.getPassword().length() < 6) {
            throw new PeticionInvalidaException("La contraseña debe tener al menos 6 caracteres");
        }
        if (usuarioService.buscarPorEmail(dto.getEmail()) != null) {
            throw new ConflictoException("Ya existe un usuario con el email " + dto.getEmail());
        }

        Rol rol = esAdminConfigurado(dto.getEmail()) ? Rol.ADMIN : Rol.CLIENTE;
        String nombre = (dto.getNombre() == null || dto.getNombre().isBlank()) ? "Usuario" : dto.getNombre();
        String direccion = (dto.getDireccionEnvio() == null) ? "" : dto.getDireccionEnvio();

        Usuario usuario = new Usuario(
                siguienteId(),
                "uid-" + UUID.randomUUID(),
                dto.getEmail().trim(),
                passwordEncoder.encode(dto.getPassword()),
                nombre,
                direccion,
                rol,
                LocalDateTime.now());
        usuarioService.guardar(usuario);

        return respuesta(usuario);
    }

    // Comprueba la contraseña. Email desconocido o contraseña mala: mismo 401 (no revela cuál falla)
    public AuthRespuestaDto login(LoginDto dto) {
        if (dto.getEmail() == null || dto.getPassword() == null) {
            throw new PeticionInvalidaException("El email y la contraseña son obligatorios");
        }
        Usuario usuario = usuarioService.buscarPorEmail(dto.getEmail());
        if (usuario == null || !passwordEncoder.matches(dto.getPassword(), usuario.getPasswordHash())) {
            throw new CredencialesInvalidasException("Email o contraseña incorrectos");
        }
        return respuesta(usuario);
    }

    private AuthRespuestaDto respuesta(Usuario u) {
        String token = jwtUtil.generarToken(u.getEmail(), u.getRol().name());
        return new AuthRespuestaDto(token, u.getEmail(), u.getRol().name());
    }

    private boolean esAdminConfigurado(String email) {
        return Arrays.stream(adminEmails.split(","))
                .map(String::trim)
                .anyMatch(a -> a.equalsIgnoreCase(email.trim()));
    }

    private long siguienteId() {
        return usuarioService.listarTodos().stream()
                .mapToLong(Usuario::getId)
                .max()
                .orElse(0L) + 1;
    }
}