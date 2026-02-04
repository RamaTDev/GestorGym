package org.rama.gestorusuariosgym.DAO;

import org.rama.gestorusuariosgym.model.Cliente;

import java.util.List;

//acceso a la db
public interface IClienteDAO {
    List<Cliente> listarClientes();
    boolean agregarCliente(Cliente cliente);
    boolean eliminarClientePorID(Cliente cliente);
    boolean modificarCliente(Cliente cliente);
}
