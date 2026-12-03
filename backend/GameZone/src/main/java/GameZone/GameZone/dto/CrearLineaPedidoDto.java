package GameZone.GameZone.dto;

// DTO para recibir los datos de cada artículo al crear un pedido desde el cliente.
public class CrearLineaPedidoDto {
    private Long videoJuegoId;
    private int cantidad;

    public Long getVideoJuegoId() {
        return videoJuegoId;
    }

    public void setVideoJuegoId(Long videoJuegoId) {
        this.videoJuegoId = videoJuegoId;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}