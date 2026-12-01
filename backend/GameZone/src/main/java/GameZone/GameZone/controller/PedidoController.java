package GameZone.GameZone.controller;

import GameZone.GameZone.dto.CrearPedidoDto;
import GameZone.GameZone.dto.PedidoDetalleDto;
import GameZone.GameZone.dto.PedidoResumenDto;
import GameZone.GameZone.model.EstadoPedido;
import GameZone.GameZone.model.Pedido;
import GameZone.GameZone.service.PedidoService;
import GameZone.GameZone.service.UsuarioActualService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class PedidoController {

    private final PedidoService pedidoService;
    private final UsuarioActualService usuarioActualService;

    public PedidoController(PedidoService pedidoService, UsuarioActualService usuarioActualService) {
        this.pedidoService = pedidoService;
        this.usuarioActualService = usuarioActualService;
    }

    // Endpoint para registrar un nuevo pedido por parte del cliente autenticado
    @PostMapping("/api/pedidos")
    public ResponseEntity<PedidoDetalleDto> crearPedido(@RequestBody CrearPedidoDto dto) {
        Pedido pedido = pedidoService.crearPedido(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(new PedidoDetalleDto(pedido));
    }

    // Endpoint para consultar el listado de pedidos del usuario que ha iniciado sesión
    @GetMapping("/api/pedidos")
    public ResponseEntity<List<PedidoResumenDto>> listarMisPedidos() {
        String uid = usuarioActualService.getUsuarioActual().getUid();
        List<Pedido> listaOriginal = pedidoService.listarPorUsuario(uid);

        List<PedidoResumenDto> listaDto = new ArrayList<>();
        for (Pedido p : listaOriginal) {
            listaDto.add(new PedidoResumenDto(p));
        }
        return ResponseEntity.ok(listaDto);
    }

    // Endpoint para consultar el detalle completo de un pedido concreto mediante su ID
    @GetMapping("/api/pedidos/{id}")
    public ResponseEntity<PedidoDetalleDto> obtenerPedidoPorId(@PathVariable Long id) {
        Pedido pedido = pedidoService.buscarPorId(id);
        return ResponseEntity.ok(new PedidoDetalleDto(pedido));
    }

    // Endpoint para solicitar la cancelación de un pedido propio
    @PutMapping("/api/pedidos/{id}/cancelar")
    public ResponseEntity<Void> cancelarPedido(@PathVariable Long id) {
        pedidoService.cancelarPedido(id);
        return ResponseEntity.noContent().build();
    }

    // Endpoint exclusivo de administrador para consultar la lista global de todos los pedidos
    @GetMapping("/api/admin/pedidos")
    public ResponseEntity<List<PedidoResumenDto>> listarTodosAdmin() {
        if (!usuarioActualService.esAdmin()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        List<Pedido> listaOriginal = pedidoService.listarTodosAdmin();
        List<PedidoResumenDto> listaDto = new ArrayList<>();
        for (Pedido p : listaOriginal) {
            listaDto.add(new PedidoResumenDto(p));
        }
        return ResponseEntity.ok(listaDto);
    }

    // Endpoint exclusivo de administrador para avanzar o modificar el ciclo de vida de un pedido
    @PutMapping("/api/admin/pedidos/{id}/estado")
    public ResponseEntity<Void> cambiarEstadoAdmin(@PathVariable Long id, @RequestParam EstadoPedido nuevoEstado) {
        if (!usuarioActualService.esAdmin()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        pedidoService.cambiarEstado(id, nuevoEstado);
        return ResponseEntity.ok().build();
    }
}