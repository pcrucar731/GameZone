package GameZone.GameZone.dto;

// DTO con los datos que el usuario puede editar de su perfil.
// Solo incluye nombre y dirección, así no puede cambiar campos
// sensibles como el rol o el email desde aquí.
public class UsuarioActualizarDto {

    private String nombre;
    private String direccionEnvio;

    // Constructor vacío necesario para que Spring convierta el JSON en este objeto.
    public UsuarioActualizarDto() {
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
}