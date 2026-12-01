package GameZone.GameZone.dto;

import GameZone.GameZone.model.LineaPedido;
import java.math.BigDecimal;

public class LineaDetalleDto {
    private Long videoJuegoId;
    private String nombreVideoJuego;
    private int cantidad;
    private BigDecimal precioUnitario;
    private BigDecimal subtotal;

    // Constructor que mapea la línea del modelo al DTO utilizando el objeto videojuego y sus atributos
    public LineaDetalleDto(LineaPedido linea) {
        this.videoJuegoId = linea.getVideojuego() != null ? linea.getVideojuego().getId() : null;
        this.nombreVideoJuego = linea.getNombreProducto();
        this.cantidad = linea.getCantidad();
        this.precioUnitario = linea.getPrecioUnitario();
        this.subtotal = linea.getSubtotal();
    }

    public Long getVideoJuegoId() { return videoJuegoId; }
    public String getNombreVideoJuego() { return nombreVideoJuego; }
    public int getCantidad() { return cantidad; }
    public BigDecimal getPrecioUnitario() { return precioUnitario; }
    public BigDecimal getSubtotal() { return subtotal; }
}