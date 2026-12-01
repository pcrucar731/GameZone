package GameZone.GameZone.controller;

import GameZone.GameZone.model.Rol;
import GameZone.GameZone.model.Usuario;
import GameZone.GameZone.security.JwtUtil;
import GameZone.GameZone.service.UsuarioService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AutenticacionUsuarioController {

    private final UsuarioService usuarioService;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    @Value("${tienda.admins}")
    private String adminEmailsString;

    public AutenticacionUsuarioController(UsuarioService usuarioService, JwtUtil jwtUtil, PasswordEncoder passwordEncoder) {
        this.usuarioService = usuarioService;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credenciales) {
        String email = credenciales.get("email");
        String password = credenciales.get("password");

        if (email == null || password == null) {
            return ResponseEntity.badRequest().body(Map.of("error", "Email y password obligatorios"));
        }

        // Buscar usuario o crearlo si es su primer acceso
        Usuario usuario = usuarioService.buscarPorEmail(email);
        if (usuario == null) {
            // Verificar si el correo está en la lista de administradores del application.properties
            boolean esAdminConfig = Arrays.asList(adminEmailsString.split(","))
                    .stream()
                    .map(String::trim)
                    .anyMatch(adminEmail -> adminEmail.equalsIgnoreCase(email));

            Rol rolAsignado = esAdminConfig ? Rol.ADMIN : Rol.CLIENTE;

            usuario = new Usuario(
                    System.currentTimeMillis(),
                    "uid-" + email.hashCode(),
                    email,
                    passwordEncoder.encode(password),
                    esAdminConfig ? "Administrador" : "Cliente Nuevo",
                    "Dirección por defecto",
                    rolAsignado,
                    LocalDateTime.now()
            );
            usuarioService.guardar(usuario);
        }

        // Generar el token JWT
        String token = jwtUtil.generarToken(usuario.getEmail(), usuario.getRol().name());

        return ResponseEntity.ok(Map.of(
                "token", token,
                "email", usuario.getEmail(),
                "rol", usuario.getRol().name()
        ));
    }
}