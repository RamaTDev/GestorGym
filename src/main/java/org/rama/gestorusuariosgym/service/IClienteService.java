package org.rama.gestorusuariosgym.service;

import org.rama.gestorusuariosgym.model.Cliente;

import java.util.List;

public interface IClienteService {

    void agregarCliente(Cliente cliente);
    List<Cliente> obtenerClientes();
    void eliminarCliente(Cliente cliente);
    void actualizarCliente(Cliente cliente);
    void renovarCliente(Cliente cliente);
}
