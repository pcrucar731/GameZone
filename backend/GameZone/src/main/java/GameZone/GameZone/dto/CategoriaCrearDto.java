package GameZone.GameZone.dto;

public class CategoriaCrearDto {

    private String nombre;
    private String descripcion;

    public CategoriaCrearDto() {
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}
