package com.tiendaCris.proyecto.controller;

import com.tiendaCris.proyecto.model.Producto;
import com.tiendaCris.proyecto.service.ProductoService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/productos")
public class ProductoController {

  private final ProductoService productoService;

  @Autowired
  public ProductoController(ProductoService productoService) {
    this.productoService = productoService;
  }

  // Listar todos los productos
  // GET /productos
  @GetMapping
  public ResponseEntity<List<Producto>> listarProductos() {

    List<Producto> productos = productoService.listarProductos();

    return ResponseEntity
        .status(HttpStatus.OK)
        .body(productos);
  }

  // Buscar producto por id
  // GET /productos/{id}
  @GetMapping("/{id}")
  public ResponseEntity<Producto> buscarProductoPorId(@PathVariable Long id) {

    Producto producto = productoService.buscarProductoPorId(id);

    return ResponseEntity
        .status(HttpStatus.OK)
        .body(producto);
  }

  // Crear producto
  // POST /productos
  @PostMapping
  public ResponseEntity<Producto> crearProducto(@RequestBody Producto nuevoProducto) {

    Producto producto = productoService.crearProducto(nuevoProducto);

    return ResponseEntity
        .status(HttpStatus.CREATED)
        .body(producto);
  }

  // Actualizar producto
  // PUT /productos/{id}
  @PutMapping("/{id}")
  public ResponseEntity<Producto> actualizarProducto(
      @PathVariable Long id, @RequestBody Producto nuevosDatos
  ) {

    Producto producto = productoService.actualizarProducto(id, nuevosDatos);

    return ResponseEntity
        .status(HttpStatus.OK)
        .body(producto);
  }

  // Borrar producto
  // DELETE /productos/{id}
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> eliminarProducto(@PathVariable Long id) {

    productoService.eliminarProducto(id);

    return ResponseEntity.noContent().build();
  }
}
