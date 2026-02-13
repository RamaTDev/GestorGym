package org.rama.gestorusuariosgym.DAO;

import org.rama.gestorusuariosgym.model.Cliente;

import java.util.List;

//acceso a la db
public interface IClienteDAO {
    List<Cliente> list();
    boolean insert(Cliente cliente);
    boolean delete(Cliente cliente);
    boolean update(Cliente cliente);
    boolean renew(Cliente cliente);
}
