package com.tiendaCris.proyecto.controller;

import com.tiendaCris.proyecto.dto.PedidoCreacionDTO;
import com.tiendaCris.proyecto.dto.PedidoRespuestaDTO;
import com.tiendaCris.proyecto.model.Pedido;
import com.tiendaCris.proyecto.service.PedidoService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

  private final PedidoService pedidoService;

  @Autowired
  public PedidoController(PedidoService pedidoService) {
    this.pedidoService = pedidoService;
  }

  // Listar todos los pedidos
  // GET /pedidos
  @GetMapping
  public ResponseEntity<List<Pedido>> listarPedidos() {

    List<Pedido> pedidos = pedidoService.listarPedidos();

    return ResponseEntity
        .status(HttpStatus.OK)
        .body(pedidos);
  }

  // Buscar pedido por id
  // GET /pedidos/{id}
  @GetMapping("/{id}")
  public ResponseEntity<PedidoRespuestaDTO> buscarPedidoPorId(@PathVariable Long id) {

    PedidoRespuestaDTO pedido = pedidoService.buscarPedidoPorId(id);

    return ResponseEntity
        .status(HttpStatus.OK)
        .body(pedido);
  }

  // Crear pedido
  // POST /pedidos
  @PostMapping
  public ResponseEntity<PedidoRespuestaDTO> crearPedido(@RequestBody PedidoCreacionDTO pedidoDto) {

    PedidoRespuestaDTO pedido = pedidoService.crearPedido(pedidoDto);

    return ResponseEntity
        .status(HttpStatus.CREATED)
        .body(pedido);
  }

  // Cancelar pedido
  // PUT /pedidos/cancelar/{id}
  @PutMapping("/cancelar/{id}")
  public ResponseEntity<Pedido> cancelarPedido(@PathVariable Long id) {

    Pedido pedido = pedidoService.cancelarPedido(id);

    return ResponseEntity
        .status(HttpStatus.OK)
        .body(pedido);
  }
}
