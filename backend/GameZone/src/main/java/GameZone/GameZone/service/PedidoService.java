package GameZone.GameZone.service;

import GameZone.GameZone.dto.CrearLineaPedidoDto;
import GameZone.GameZone.dto.CrearPedidoDto;
import GameZone.GameZone.exception.ConflictoException;
import GameZone.GameZone.exception.RecursoNoEncontradoException;
import GameZone.GameZone.model.EstadoPedido;
import GameZone.GameZone.model.LineaPedido;
import GameZone.GameZone.model.Pedido;
import GameZone.GameZone.model.Usuario;
import GameZone.GameZone.model.VideoJuego;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class PedidoService {

    private final List<Pedido> pedidos = new ArrayList<>();
    private final VideoJuegoService videoJuegoService;
    private final UsuarioActualService usuarioActualService;
    private long contadorId = 1;

    public PedidoService(VideoJuegoService videoJuegoService, UsuarioActualService usuarioActualService) {
        this.videoJuegoService = videoJuegoService;
        this.usuarioActualService = usuarioActualService;
    }

    // Devuelve todos los pedidos de la plataforma (uso exclusivo del Administrador)
    public List<Pedido> listarTodosAdmin() {
        return pedidos;
    }

    // Filtra y devuelve únicamente los pedidos realizados por un usuario específico a partir de su UID
    public List<Pedido> listarPorUsuario(String uid) {
        List<Pedido> resultado = new ArrayList<>();
        for (Pedido p : pedidos) {
            if (p.getUsuario() != null && p.getUsuario().getUid().equals(uid)) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    // Busca un pedido por su identificador único o lanza excepción si no se encuentra
    public Pedido buscarPorId(Long id) {
        for (Pedido p : pedidos) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        throw new RecursoNoEncontradoException("El pedido con ID " + id + " no existe.");
    }

    // Lógica para procesar la creación de un pedido validando existencias, stock y descontándolo del catálogo
    public Pedido crearPedido(CrearPedidoDto dto) {
        Usuario usuarioActual = usuarioActualService.getUsuarioActual();

        Pedido nuevoPedido = new Pedido(
                contadorId++,
                "PED-" + System.currentTimeMillis(),
                usuarioActual,
                dto.getDireccionEnvio() != null ? dto.getDireccionEnvio() : usuarioActual.getDireccionEnvio(),
                new BigDecimal("4.99")
        );

        for (CrearLineaPedidoDto lineaDto : dto.getLineas()) {
            VideoJuego juego = videoJuegoService.buscarPorId(lineaDto.getVideoJuegoId());
            if (juego == null || !juego.isActivo()) {
                throw new RecursoNoEncontradoException("El videojuego no existe o no está disponible.");
            }
            if (juego.getStock() < lineaDto.getCantidad()) {
                throw new ConflictoException("Stock insuficiente para el juego: " + juego.getNombre());
            }

            // Descontamos las unidades compradas del stock del videojuego
            juego.setStock(juego.getStock() - lineaDto.getCantidad());

            // Creamos la línea utilizando el constructor del modelo que recibe el objeto y la cantidad
            LineaPedido linea = new LineaPedido(juego, lineaDto.getCantidad());
            nuevoPedido.getLineas().add(linea);
        }

        nuevoPedido.calcularTotales();
        pedidos.add(nuevoPedido);
        return nuevoPedido;
    }

    // Cancela un pedido en curso y devuelve las unidades sustraídas de vuelta al stock de los videojuegos
    public void cancelarPedido(Long id) {
        Pedido pedido = buscarPorId(id);

        if (pedido.getEstado() == EstadoPedido.PENDIENTE || pedido.getEstado() == EstadoPedido.PAGADO) {
            pedido.setEstado(EstadoPedido.CANCELADO);
            for (LineaPedido linea : pedido.getLineas()) {
                if (linea.getVideojuego() != null) {
                    VideoJuego juego = videoJuegoService.buscarPorId(linea.getVideojuego().getId());
                    if (juego != null) {
                        juego.setStock(juego.getStock() + linea.getCantidad());
                    }
                }
            }
        } else {
            throw new ConflictoException("No se puede cancelar un pedido en estado: " + pedido.getEstado());
        }
    }

    // Avanza o modifica el estado del ciclo de vida del pedido validando las reglas de transición permitidas
    public void cambiarEstado(Long id, EstadoPedido nuevoEstado) {
        Pedido pedido = buscarPorId(id);

        if (pedido.getEstado().puedeCambiarA(nuevoEstado)) {
            pedido.setEstado(nuevoEstado);
        } else {
            throw new ConflictoException("Transición de estado no permitida de " + pedido.getEstado() + " a " + nuevoEstado);
        }
    }
}