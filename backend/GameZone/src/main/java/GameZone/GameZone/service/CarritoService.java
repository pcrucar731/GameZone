package GameZone.GameZone.service;

import GameZone.GameZone.dto.AnadirLineaDto;
import GameZone.GameZone.dto.CambiarCantidadDto;
import GameZone.GameZone.dto.CarritoDto;
import GameZone.GameZone.dto.LineaCarritoDto;
import GameZone.GameZone.exception.ConflictoException;
import GameZone.GameZone.exception.CredencialesInvalidasException;
import GameZone.GameZone.exception.PeticionInvalidaException;
import GameZone.GameZone.exception.RecursoNoEncontradoException;
import GameZone.GameZone.model.Carrito;
import GameZone.GameZone.model.LineaCarrito;
import GameZone.GameZone.model.Usuario;
import GameZone.GameZone.model.VideoJuego;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class CarritoService {

    // Un carrito por usuario (clave: id del usuario), en memoria
    private final Map<Long, Carrito> carritos = new HashMap<>();
    private long contadorLineas = 1;

    private final VideoJuegoService videoJuegoService;
    private final UsuarioActualService usuarioActualService;
    private final BigDecimal costeEnvio;
    private final BigDecimal envioGratisDesde;
    private final int maxUnidadesPorProducto;

    public CarritoService(VideoJuegoService videoJuegoService,
                          UsuarioActualService usuarioActualService,
                          @Value("${tienda.envio.coste}") BigDecimal costeEnvio,
                          @Value("${tienda.envio.gratis-desde}") BigDecimal envioGratisDesde,
                          @Value("${tienda.carrito.max-unidades-por-producto}") int maxUnidadesPorProducto) {
        this.videoJuegoService = videoJuegoService;
        this.usuarioActualService = usuarioActualService;
        this.costeEnvio = costeEnvio;
        this.envioGratisDesde = envioGratisDesde;
        this.maxUnidadesPorProducto = maxUnidadesPorProducto;
    }

    // ---- Operaciones del controlador (devuelven DTO) ----

    public CarritoDto obtener() {
        return aDto(carritoActual());
    }

    public CarritoDto anadirLinea(AnadirLineaDto dto) {
        if (dto.getProductoId() == null) {
            throw new PeticionInvalidaException("Hay que indicar el producto");
        }
        validarCantidad(dto.getCantidad());

        VideoJuego juego = videoJuegoService.buscarPorId(dto.getProductoId());
        if (!juego.isActivo()) {
            throw new ConflictoException("El producto " + juego.getNombre() + " ya no está disponible");
        }

        Carrito carrito = carritoActual();
        LineaCarrito existente = buscarLinea(carrito, juego.getId());
        int nuevaCantidad = dto.getCantidad() + (existente != null ? existente.getCantidad() : 0);
        validarLimites(juego, nuevaCantidad);

        if (existente != null) {
            existente.setCantidad(nuevaCantidad);
        } else {
            carrito.getLineas().add(new LineaCarrito(contadorLineas++, juego, nuevaCantidad, juego.getPrecio()));
        }
        return aDto(carrito);
    }

    public CarritoDto cambiarCantidad(Long productoId, CambiarCantidadDto dto) {
        validarCantidad(dto.getCantidad());

        Carrito carrito = carritoActual();
        LineaCarrito linea = buscarLinea(carrito, productoId);
        if (linea == null) {
            throw new RecursoNoEncontradoException("El producto no está en el carrito");
        }
        validarLimites(linea.getVideojuego(), dto.getCantidad());
        linea.setCantidad(dto.getCantidad());
        return aDto(carrito);
    }

    public CarritoDto quitarLinea(Long productoId) {
        Carrito carrito = carritoActual();
        LineaCarrito linea = buscarLinea(carrito, productoId);
        if (linea == null) {
            throw new RecursoNoEncontradoException("El producto no está en el carrito");
        }
        carrito.getLineas().remove(linea);
        return aDto(carrito);
    }

    public void vaciar() {
        carritoActual().getLineas().clear();
    }

    // ---- Para PedidoService (Fran): trabajar con el modelo ----

    public Carrito obtenerCarritoActual() {
        return carritoActual();
    }

    public BigDecimal calcularGastosEnvio(BigDecimal subtotal) {
        if (subtotal.signum() == 0 || subtotal.compareTo(envioGratisDesde) >= 0) {
            return BigDecimal.ZERO;
        }
        return costeEnvio;
    }

    // Avisos de productos retirados o sin stock suficiente (si hay alguno, no se puede confirmar)
    public List<String> calcularAvisos(Carrito carrito) {
        List<String> avisos = new ArrayList<>();
        for (LineaCarrito l : carrito.getLineas()) {
            VideoJuego v = l.getVideojuego();
            if (!v.isActivo()) {
                avisos.add("El producto " + v.getNombre() + " ya no está disponible");
            } else if (v.getStock() < l.getCantidad()) {
                avisos.add("Solo quedan " + v.getStock() + " unidades de " + v.getNombre());
            }
        }
        return avisos;
    }

    // ---- Auxiliares ----

    private Carrito carritoActual() {
        Usuario usuario = usuarioActualService.getUsuarioActual();
        if (usuario == null) {
            throw new CredencialesInvalidasException("Usuario no identificado");
        }
        return carritos.computeIfAbsent(usuario.getId(), id -> new Carrito(usuario));
    }

    private LineaCarrito buscarLinea(Carrito carrito, Long productoId) {
        for (LineaCarrito l : carrito.getLineas()) {
            if (l.getVideojuego().getId().equals(productoId)) {
                return l;
            }
        }
        return null;
    }

    private void validarCantidad(Integer cantidad) {
        if (cantidad == null || cantidad < 1) {
            throw new PeticionInvalidaException("La cantidad mínima es 1");
        }
    }

    private void validarLimites(VideoJuego juego, int cantidad) {
        if (cantidad > juego.getStock()) {
            throw new ConflictoException("No hay stock suficiente de " + juego.getNombre()
                    + " (quedan " + juego.getStock() + ")");
        }
        if (cantidad > maxUnidadesPorProducto) {
            throw new ConflictoException("No se pueden pedir más de " + maxUnidadesPorProducto
                    + " unidades de un mismo producto");
        }
    }

    private CarritoDto aDto(Carrito carrito) {
        List<LineaCarritoDto> lineas = new ArrayList<>();
        BigDecimal subtotal = BigDecimal.ZERO;
        int articulos = 0;

        for (LineaCarrito l : carrito.getLineas()) {
            VideoJuego v = l.getVideojuego();
            // Se usa el precio actual del producto, no el congelado en la línea
            BigDecimal subtotalLinea = v.getPrecio().multiply(BigDecimal.valueOf(l.getCantidad()));
            lineas.add(new LineaCarritoDto(v.getId(), v.getNombre(), v.getPrecio(), l.getCantidad(), subtotalLinea));
            subtotal = subtotal.add(subtotalLinea);
            articulos += l.getCantidad();
        }

        BigDecimal envio = calcularGastosEnvio(subtotal);
        BigDecimal falta = BigDecimal.ZERO;
        if (subtotal.signum() > 0 && subtotal.compareTo(envioGratisDesde) < 0) {
            falta = envioGratisDesde.subtract(subtotal);
        }

        CarritoDto dto = new CarritoDto();
        dto.setLineas(lineas);
        dto.setNumeroArticulos(articulos);
        dto.setSubtotal(subtotal);
        dto.setGastosEnvio(envio);
        dto.setTotal(subtotal.add(envio));
        dto.setFaltaParaEnvioGratis(falta);
        dto.setAvisos(calcularAvisos(carrito));
        return dto;
    }
}