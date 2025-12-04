package com.tiendaCris.proyecto.dto;

import java.math.BigDecimal;

public record ProductoPedidoRespuestaDTO(
    Long idProducto,
    String nombreProducto,
    BigDecimal precioProducto
) {

}
