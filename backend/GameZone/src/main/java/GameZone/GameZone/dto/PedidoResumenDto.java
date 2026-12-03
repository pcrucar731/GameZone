package GameZone.GameZone.dto;

import GameZone.GameZone.model.EstadoPedido;
import GameZone.GameZone.model.Pedido;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PedidoResumenDto {
    private Long id;
    private String codigo;
    private LocalDateTime fecha;
    private EstadoPedido estado;
    private BigDecimal total;
    private int totalArticulos;

    // Constructor para mostrar un resumen rápido del pedido en los listados generales
    public PedidoResumenDto(Pedido pedido) {
        this.id = pedido.getId();
        this.codigo = pedido.getCodigo();
        this.fecha = pedido.getFecha();
        this.estado = pedido.getEstado();
        this.total = pedido.getTotal();
        this.totalArticulos = pedido.getLineas().stream().mapToInt(l -> l.getCantidad()).sum();
    }

    public Long getId() { return id; }
    public String getCodigo() { return codigo; }
    public LocalDateTime getFecha() { return fecha; }
    public EstadoPedido getEstado() { return estado; }
    public BigDecimal getTotal() { return total; }
    public int getTotalArticulos() { return totalArticulos; }
}