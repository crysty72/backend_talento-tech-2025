package com.tiendaCris.proyecto.mapper;

import com.tiendaCris.proyecto.dto.PedidoCreacionDTO;
import com.tiendaCris.proyecto.dto.PedidoRespuestaDTO;
import com.tiendaCris.proyecto.dto.ProductoPedidoDTO;
import com.tiendaCris.proyecto.dto.ProductoPedidoRespuestaDTO;
import com.tiendaCris.proyecto.model.Cliente;
import com.tiendaCris.proyecto.model.DetallePedido;
import com.tiendaCris.proyecto.model.Pedido;
import com.tiendaCris.proyecto.model.Producto;
import java.util.HashSet;
import java.util.Set;
import org.springframework.stereotype.Component;

@Component
public class PedidoMapper {

  // CreacionDto a clase Pedido
  public Pedido creacionDtoToPedido(PedidoCreacionDTO creacionDto) {

    // Creo el Pedido que se va a devolver
    Pedido pedido = new Pedido();

    // Creamos cliente, lo cargamos y lo agregamos
    Cliente cliente = new Cliente();
    cliente.setId(creacionDto.idCliente());

    pedido.setCliente(cliente);

    // Creamos una lista de detalles
    Set<DetallePedido> detalles = new HashSet<>();

    // Cargamos la lista y vamos agregando valores
    for (ProductoPedidoDTO productoDto : creacionDto.productos()) {

      DetallePedido detalle = new DetallePedido();

      detalle.setCantidad(productoDto.cantidad());

      detalle.setPedido(pedido);

      Producto producto = new Producto();
      producto.setId(productoDto.idProducto());

      detalle.setProducto(producto);

      detalles.add(detalle);
    }

    pedido.setDetalles(detalles);

    return pedido;
  }

  // clase Pedido a RespuestaDTO
  public PedidoRespuestaDTO pedidoToRespuestaDto(Pedido pedido) {

    Set<ProductoPedidoRespuestaDTO> productosDto = new HashSet<>();

    for (DetallePedido detalle : pedido.getDetalles()) {

      ProductoPedidoRespuestaDTO productoPedidoDto = new ProductoPedidoRespuestaDTO(
          detalle.getProducto().getId(),
          detalle.getProducto().getNombre(),
          detalle.getProducto().getPrecio()
      );

      productosDto.add(productoPedidoDto);
    }

    PedidoRespuestaDTO respuestaDto = new PedidoRespuestaDTO(
        pedido.getId(),
        pedido.getCliente().getId(),
        pedido.getCliente().getNombre(),
        pedido.getFecha(),
        productosDto,
        pedido.getTotal(),
        pedido.getActivo()
    );

    return respuestaDto;
  }
}
