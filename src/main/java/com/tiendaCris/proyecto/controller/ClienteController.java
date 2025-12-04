package com.tiendaCris.proyecto.controller;

import com.tiendaCris.proyecto.model.Cliente;
import com.tiendaCris.proyecto.service.ClienteService;
import jakarta.persistence.EntityNotFoundException;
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
@RequestMapping("/clientes")
public class ClienteController {

  private final ClienteService clienteService;

  @Autowired
  public ClienteController(ClienteService clienteService) {
    this.clienteService = clienteService;
  }

  // Listar todos los clientes
  // GET /clientes
  @GetMapping
  public ResponseEntity<List<Cliente>> listarClientes() {

    List<Cliente> clientes = clienteService.listaClientes();

    return ResponseEntity
        .status(HttpStatus.OK)
        .body(clientes);
  }

  // Buscar cliente por id
  // GET /clientes/{id}
  @GetMapping("/{id}")
  public ResponseEntity<?> buscarClientePorId(@PathVariable Long id) {

    try {
      Cliente cliente = clienteService.buscarClientePorId(id);

      return ResponseEntity
          .status(HttpStatus.OK)
          .body(cliente);
    } catch (EntityNotFoundException ex) {

      return ResponseEntity
          .status(HttpStatus.NOT_FOUND)
          .body(ex.getMessage());
    }

  }

  // Crear cliente
  // POST /clientes
  @PostMapping
  public ResponseEntity<Cliente> crearCliente(@RequestBody Cliente request) {

    Cliente cliente = clienteService.crearCliente(request.getNombre());

    return ResponseEntity
        .status(HttpStatus.CREATED)
        .body(cliente);
  }

  // Actualizar cliente
  // PUT /clientes/{id}
  @PutMapping("/{id}")
  public ResponseEntity<Cliente> actualizarCliente(
      @PathVariable Long id, @RequestBody Cliente request) {

    Cliente cliente = clienteService.actualizarCliente(id, request.getNombre());

    return ResponseEntity
        .status(HttpStatus.OK)
        .body(cliente);
  }

  // Eliminar cliente
  // DELETE /clientes/{id}
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> eliminarCliente(@PathVariable Long id) {

    clienteService.eliminarCliente(id);

    return ResponseEntity.noContent().build();
  }
}
