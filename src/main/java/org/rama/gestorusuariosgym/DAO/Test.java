package org.rama.gestorusuariosgym.DAO;

import org.rama.gestorusuariosgym.model.Cliente;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Test {
    public static void main(String[] args) {

        IClienteDAO clienteDAO = new ClienteDAO();

        List<Cliente> clientes = new ArrayList<>();

        clientes = clienteDAO.listarClientes();
        clientes.forEach(System.out::println);


    }
}
