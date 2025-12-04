package com.tiendaCris.proyecto.service;

import com.tiendaCris.proyecto.model.Cliente;
import com.tiendaCris.proyecto.repository.ClienteRepository;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ClienteService {

  private final ClienteRepository clienteRepository;

  @Autowired
  public ClienteService(ClienteRepository clienteRepository) {
    this.clienteRepository = clienteRepository;
  }

  // Listar todos los clientes
  public List<Cliente> listaClientes() {

    List<Cliente> clientes = clienteRepository.findAll();

    return clientes;
  }

  // Buscar cliente por id
  public Cliente buscarClientePorId(Long id) {

    Cliente cliente = clienteRepository.findById(id).orElseThrow(() ->
        new EntityNotFoundException("No se encontro un cliente con la id: " + id));

    return cliente;
  }

  // Crear cliente
  public Cliente crearCliente(String nombre) {

    Cliente cliente = new Cliente();
    cliente.setNombre(nombre);

    clienteRepository.save(cliente);

    return cliente;
  }

  // Actualizar cliente
  public Cliente actualizarCliente(Long id, String nombre) {

    Cliente cliente = clienteRepository.findById(id).orElseThrow(() ->
        new EntityNotFoundException("No se encontro un cliente con la id: " + id));

    cliente.setNombre(nombre);

    clienteRepository.save(cliente);

    return cliente;
  }

  // Eliminar cliente
  public void eliminarCliente(Long id) {

    Cliente cliente = clienteRepository.findById(id).orElseThrow(() ->
        new EntityNotFoundException("No se encontro un cliente con la id: " + id));

    clienteRepository.delete(cliente);
  }
}
