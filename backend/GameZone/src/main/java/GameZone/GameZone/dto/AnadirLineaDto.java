package GameZone.GameZone.dto;

public class AnadirLineaDto {

    private Long productoId;
    private Integer cantidad;

    public AnadirLineaDto() {
    }

    public Long getProductoId() { return productoId; }
    public void setProductoId(Long productoId) { this.productoId = productoId; }
    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
}