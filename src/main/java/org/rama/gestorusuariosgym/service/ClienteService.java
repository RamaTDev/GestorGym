package org.rama.gestorusuariosgym.service;

import org.rama.gestorusuariosgym.DAO.ClienteDAO;
import org.rama.gestorusuariosgym.DAO.IClienteDAO;
import org.rama.gestorusuariosgym.model.Cliente;

import java.time.LocalDate;
import java.util.List;

public class ClienteService implements  IClienteService{

    private final IClienteDAO clienteDAO = new ClienteDAO();

    private void setFechas(Cliente cliente){
        cliente.setFechaIngreso(LocalDate.now());
        cliente.setVencimiento(cliente.getFechaIngreso().plusDays(30));
    }

    @Override
    public void agregarCliente(Cliente cliente) {
        setFechas(cliente);
        clienteDAO.insert(cliente);
    }

    public List<Cliente> obtenerClientes(){
        return clienteDAO.list();
    }

    @Override
    public void eliminarCliente(Cliente cliente) {
        clienteDAO.delete(cliente);
    }

    @Override
    public void actualizarCliente(Cliente cliente) {
        clienteDAO.update(cliente);
    }

    @Override
    public void renovarCliente(Cliente cliente) {
        setFechas(cliente);
        actualizarCliente(cliente);
    }
}
