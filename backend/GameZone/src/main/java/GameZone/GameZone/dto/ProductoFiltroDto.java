package GameZone.GameZone.dto;

import GameZone.GameZone.model.Direccion;
import GameZone.GameZone.model.OrdenProducto;

import java.math.BigDecimal;

public class ProductoFiltroDto {

    private Long categoriaId;
    private String q;
    private BigDecimal precioMin;
    private BigDecimal precioMax;
    private Boolean soloDisponibles;
    private OrdenProducto orden;
    private Direccion direccion;
    private String plataforma;

    public ProductoFiltroDto() {
    }

    public Long getCategoriaId() { return categoriaId; }
    public void setCategoriaId(Long categoriaId) { this.categoriaId = categoriaId; }
    public String getQ() { return q; }
    public void setQ(String q) { this.q = q; }
    public BigDecimal getPrecioMin() { return precioMin; }
    public void setPrecioMin(BigDecimal precioMin) { this.precioMin = precioMin; }
    public BigDecimal getPrecioMax() { return precioMax; }
    public void setPrecioMax(BigDecimal precioMax) { this.precioMax = precioMax; }
    public Boolean getSoloDisponibles() { return soloDisponibles; }
    public void setSoloDisponibles(Boolean soloDisponibles) { this.soloDisponibles = soloDisponibles; }
    public OrdenProducto getOrden() { return orden; }
    public void setOrden(OrdenProducto orden) { this.orden = orden; }
    public Direccion getDireccion() { return direccion; }
    public void setDireccion(Direccion direccion) { this.direccion = direccion; }
    public String getPlataforma() { return plataforma; }
    public void setPlataforma(String plataforma) { this.plataforma = plataforma; }
}