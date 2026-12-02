package GameZone.GameZone.dto;

import java.math.BigDecimal;

public class LineaCarritoDto {

    private Long productoId;
    private String nombre;
    private BigDecimal precioUnitario;
    private int cantidad;
    private BigDecimal subtotal;

    public LineaCarritoDto() {
    }

    public LineaCarritoDto(Long productoId, String nombre, BigDecimal precioUnitario, int cantidad, BigDecimal subtotal) {
        this.productoId = productoId;
        this.nombre = nombre;
        this.precioUnitario = precioUnitario;
        this.cantidad = cantidad;
        this.subtotal = subtotal;
    }

    public Long getProductoId() { return productoId; }
    public void setProductoId(Long productoId) { this.productoId = productoId; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public BigDecimal getPrecioUnitario() { return precioUnitario; }
    public void setPrecioUnitario(BigDecimal precioUnitario) { this.precioUnitario = precioUnitario; }
    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
    public BigDecimal getSubtotal() { return subtotal; }
    public void setSubtotal(BigDecimal subtotal) { this.subtotal = subtotal; }
}