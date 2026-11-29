package GameZone.GameZone.dto;

import GameZone.GameZone.model.Rol;
import GameZone.GameZone.model.Usuario;

import java.time.LocalDateTime;

// DTO que representa un usuario en las respuestas de la API.
// Sirve para no devolver la entidad Usuario directamente y así
// evitar exponer datos internos como la contraseña.
public class UsuarioDto {

    private Long id;
    private String email;
    private String nombre;
    private String direccionEnvio;
    private Rol rol;
    private LocalDateTime fechaAlta;

    public UsuarioDto() {
    }

    // Constructor que copia los datos de la entidad Usuario al DTO.
    public UsuarioDto(Usuario usuario) {
        this.id = usuario.getId();
        this.email = usuario.getEmail();
        this.nombre = usuario.getNombre();
        this.direccionEnvio = usuario.getDireccionEnvio();
        this.rol = usuario.getRol();
        this.fechaAlta = usuario.getFechaAlta();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccionEnvio() {
        return direccionEnvio;
    }

    public void setDireccionEnvio(String direccionEnvio) {
        this.direccionEnvio = direccionEnvio;
    }

    public Rol getRol() {
        return rol;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }

    public LocalDateTime getFechaAlta() {
        return fechaAlta;
    }

    public void setFechaAlta(LocalDateTime fechaAlta) {
        this.fechaAlta = fechaAlta;
    }
}