package GameZone.GameZone.dto;

// DTO para recibir la cantidad de stock que se quiere sumar o restar.
// El constructor vacío permite que Spring convierta el JSON en este objeto.
public class StockDto {
    private int cantidad;

    public StockDto() {
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}