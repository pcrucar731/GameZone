package GameZone.GameZone.dto;

import GameZone.GameZone.model.EstadoPedido;
import GameZone.GameZone.model.Pedido;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public class PedidoDetalleDto {
    private Long id;
    private String codigo;
    private LocalDateTime fecha;
    private EstadoPedido estado;
    private String direccionEnvio;
    private BigDecimal subtotal;
    private BigDecimal gastosEnvio;
    private BigDecimal total;
    private List<LineaDetalleDto> lineas;

    // Constructor que mapea toda la información del pedido y convierte sus líneas a DTOs de detalle
    public PedidoDetalleDto(Pedido pedido) {
        this.id = pedido.getId();
        this.codigo = pedido.getCodigo();
        this.fecha = pedido.getFecha();
        this.estado = pedido.getEstado();
        this.direccionEnvio = pedido.getDireccionEnvio();
        this.subtotal = pedido.getSubtotal();
        this.gastosEnvio = pedido.getGastosEnvio();
        this.total = pedido.getTotal();
        this.lineas = pedido.getLineas().stream()
                .map(LineaDetalleDto::new)
                .collect(Collectors.toList());
    }

    public Long getId() { return id; }
    public String getCodigo() { return codigo; }
    public LocalDateTime getFecha() { return fecha; }
    public EstadoPedido getEstado() { return estado; }
    public String getDireccionEnvio() { return direccionEnvio; }
    public BigDecimal getSubtotal() { return subtotal; }
    public BigDecimal getGastosEnvio() { return gastosEnvio; }
    public BigDecimal getTotal() { return total; }
    public List<LineaDetalleDto> getLineas() { return lineas; }
}