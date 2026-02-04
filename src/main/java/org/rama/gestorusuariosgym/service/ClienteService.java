package org.rama.gestorusuariosgym.service;

import org.rama.gestorusuariosgym.DAO.ClienteDAO;
import org.rama.gestorusuariosgym.DAO.IClienteDAO;
import org.rama.gestorusuariosgym.model.Cliente;

import java.time.LocalDate;

public class ClienteService implements  IClienteService{

    private final IClienteDAO clienteDAO = new ClienteDAO();

    @Override
    public void agregarCliente(Cliente cliente) {
        cliente.setFechaInicio(LocalDate.now());
        clienteDAO.insert(cliente);
    }
}
