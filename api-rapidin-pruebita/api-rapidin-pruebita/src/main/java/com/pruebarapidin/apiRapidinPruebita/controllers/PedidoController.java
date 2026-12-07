package com.pruebarapidin.apiRapidinPruebita.controllers;

import com.pruebarapidin.apiRapidinPruebita.models.Pedido;
import com.pruebarapidin.apiRapidinPruebita.services.IPedidoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final IPedidoService pedidoService;

    public PedidoController(IPedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @GetMapping
    public ResponseEntity<?> obtenerPedidos() {
        List<Pedido> pedidos = pedidoService.obtenerPedidos();
        if (pedidos.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No se encontraron pedidos");
        }
        return ResponseEntity.ok(pedidos);
    }

    @PostMapping("/crearPedido")
    public ResponseEntity<?> crearPedido(@RequestBody Pedido pedido) {
        Pedido pedidoCreado = pedidoService.crearPedido(pedido);
        if (pedidoCreado == null) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("No se pudo crear el pedido");
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(pedidoCreado);
    }

    @PutMapping("/modificar/{id}")
    public ResponseEntity<?> modificarPorId(@PathVariable Integer id, @RequestBody Pedido pedido) {
        Pedido pedidoModificado = pedidoService.modificarPorId(pedido, id);
        if (pedidoModificado == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No se pudo actualizar el pedido");
        }
        return ResponseEntity.ok("Se actualizó el pedido " + id);
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Integer id) {
        Boolean seElimino = pedidoService.eliminar(id);
        if (seElimino) {
            return ResponseEntity.status(HttpStatus.OK).body("El pedido " + id + " se eliminó");
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("El pedido " + id + " no se encontró");
    }
}