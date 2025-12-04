package com.tiendaCris.proyecto.dto;

import java.util.Set;

public record PedidoCreacionDTO (
    Long idCliente,
    Set<ProductoPedidoDTO> productos
) {}
