package com.tiendaCris.proyecto.service;

import com.tiendaCris.proyecto.model.Producto;
import com.tiendaCris.proyecto.repository.ProductoRepository;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductoService {

  private final ProductoRepository productoRepository;

  @Autowired
  public ProductoService(ProductoRepository productoRepository) {
    this.productoRepository = productoRepository;
  }

  // Listar todos los productos
  public List<Producto> listarProductos() {

    List<Producto> productos = productoRepository.findAll();

    return productos;
  }

  // Buscar producto por id
  public Producto buscarProductoPorId(Long id) {

    Producto producto = productoRepository.findById(id).orElseThrow(() ->
        new EntityNotFoundException("No se encontró un producto con la id: " + id));

    return producto;
  }

  // Crear producto
  public Producto crearProducto(Producto nuevoProducto) {

    Producto creado = productoRepository.save(nuevoProducto);

    return creado;
  }

  // Actualizar producto
  public Producto actualizarProducto(Long id, Producto nuevosDatos) {

    Producto producto = productoRepository.findById(id).orElseThrow(() ->
        new EntityNotFoundException("No se encontró un producto con la id: " + id));

    producto.setNombre(nuevosDatos.getNombre());
    producto.setPrecio(nuevosDatos.getPrecio());
    producto.setStock(nuevosDatos.getStock());

    Producto guardado = productoRepository.save(producto);

    return guardado;
  }

  // Borrar producto
  public void eliminarProducto(Long id) {

    Producto producto = productoRepository.findById(id).orElseThrow(() ->
        new EntityNotFoundException("No se encontró un producto con la id: " + id));

    productoRepository.delete(producto);
//    productoRepository.deleteById(id);
  }

  // Validar y Reserver stock
  @Transactional(propagation = Propagation.MANDATORY)
  public Producto validarYReservar(Long idProducto, int stockPedido) {

    // Verificar que exista el producto
    Producto producto = productoRepository.findById(idProducto).orElseThrow(() ->
        new EntityNotFoundException("No se encontró un producto con la id: " + idProducto));

    // Verificar que haya stock suficiente
    if (producto.getStock() < stockPedido) {
      throw new RuntimeException("Stock insuficiente para el producto: " + producto.getNombre());
    }

    producto.setStock(producto.getStock() - stockPedido);

    Producto guardado = productoRepository.save(producto);

    return guardado;
  }

  // Cancelar pedido, obtener stock
  @Transactional(propagation = Propagation.MANDATORY)
  public Producto recuperarStock(Long id, int stockCantidad) {

    Producto producto = productoRepository.findById(id).orElseThrow(() ->
        new EntityNotFoundException("No se encontró un producto con la id: " + id));

    producto.setStock(producto.getStock() + stockCantidad);

    return productoRepository.save(producto);
  }
}
