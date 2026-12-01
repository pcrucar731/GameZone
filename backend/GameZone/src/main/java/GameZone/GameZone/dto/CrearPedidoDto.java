package GameZone.GameZone.dto;

import java.util.List;

// DTO principal de entrada para la creación de un pedido con su dirección y listado de líneas.
public class CrearPedidoDto {
    private String direccionEnvio;
    private List<CrearLineaPedidoDto> lineas;

    public String getDireccionEnvio() {
        return direccionEnvio;
    }

    public void setDireccionEnvio(String direccionEnvio) {
        this.direccionEnvio = direccionEnvio;
    }

    public List<CrearLineaPedidoDto> getLineas() {
        return lineas;
    }

    public void setLineas(List<CrearLineaPedidoDto> lineas) {
        this.lineas = lineas;
    }
}