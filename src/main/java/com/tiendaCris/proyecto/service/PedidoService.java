package com.tiendaCris.proyecto.service;

import com.tiendaCris.proyecto.dto.PedidoCreacionDTO;
import com.tiendaCris.proyecto.dto.PedidoRespuestaDTO;
import com.tiendaCris.proyecto.mapper.PedidoMapper;
import com.tiendaCris.proyecto.model.Cliente;
import com.tiendaCris.proyecto.model.DetallePedido;
import com.tiendaCris.proyecto.model.Pedido;
import com.tiendaCris.proyecto.model.Producto;
import com.tiendaCris.proyecto.repository.ClienteRepository;
import com.tiendaCris.proyecto.repository.PedidoRepository;
import jakarta.persistence.EntityNotFoundException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PedidoService {

  private final PedidoRepository pedidoRepository;
  private final ClienteRepository clienteRepository;
  private final ProductoService productoService;
  private final PedidoMapper pedidoMapper;

  @Autowired
  public PedidoService(
      PedidoRepository pedidoRepository,
      ClienteRepository clienteRepository,
      ProductoService productoService,
      PedidoMapper pedidoMapper
  ) {
    this.pedidoRepository = pedidoRepository;
    this.clienteRepository = clienteRepository;
    this.productoService = productoService;
    this.pedidoMapper = pedidoMapper;
  }

  // Listar todos los pedidos
  public List<Pedido> listarPedidos() {

    List<Pedido> pedidos = pedidoRepository.findAll();

    return pedidos;
  }

  // Buscar pedido por id
  public PedidoRespuestaDTO buscarPedidoPorId(Long id) {

    Pedido pedido = pedidoRepository.findById(id).orElseThrow(() ->
        new EntityNotFoundException("No se encontró un pedido con la id: " + id));

    return pedidoMapper.pedidoToRespuestaDto(pedido);
  }

  // Crear pedido
  @Transactional
  public PedidoRespuestaDTO crearPedido(PedidoCreacionDTO pedidoDto) {

    Pedido nuevoPedido = pedidoMapper.creacionDtoToPedido(pedidoDto);

    Cliente cliente = clienteRepository.findById(nuevoPedido.getCliente().getId()).orElseThrow(() ->
        new EntityNotFoundException("No se encontró un cliente con la id: " + nuevoPedido.getCliente().getId()));

    nuevoPedido.setCliente(cliente);
    nuevoPedido.setFecha(LocalDateTime.now());

    BigDecimal precioTotal = BigDecimal.ZERO;

    for (DetallePedido detalle : nuevoPedido.getDetalles()) {

      Long idProducto = detalle.getProducto().getId();
      int stockPedido = detalle.getCantidad();

      Producto producto = productoService.validarYReservar(idProducto, stockPedido);

      detalle.setPedido(nuevoPedido);
      detalle.setProducto(producto);
      detalle.setPrecio(producto.getPrecio());

      BigDecimal precio = detalle.getPrecio().multiply(BigDecimal.valueOf(stockPedido));
      precioTotal = precioTotal.add(precio);
    }

    nuevoPedido.setTotal(precioTotal);

    nuevoPedido.setActivo(Boolean.TRUE);

    Pedido guardado = pedidoRepository.save(nuevoPedido);

    return pedidoMapper.pedidoToRespuestaDto(guardado);
  }

  // Cancelar pedido
  @Transactional
  public Pedido cancelarPedido(Long id) {

    Pedido pedido = pedidoRepository.findById(id).orElseThrow(() ->
        new EntityNotFoundException("No se encontró un pedido con la id: " + id));

    for (DetallePedido detalle : pedido.getDetalles()) {

      productoService.recuperarStock(
          detalle.getProducto().getId(),
          detalle.getCantidad()
      );
    }

    pedido.setActivo(Boolean.FALSE);

    Pedido guardado = pedidoRepository.save(pedido);

    return guardado;
  }
}
