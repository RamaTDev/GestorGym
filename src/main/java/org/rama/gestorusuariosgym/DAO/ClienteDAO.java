package org.rama.gestorusuariosgym.DAO;

import org.rama.gestorusuariosgym.model.Cliente;
import org.rama.gestorusuariosgym.utils.ConnectionDB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO implements IClienteDAO{
    @Override
    public List<Cliente> listarClientes() {
        List<Cliente> clientes = new ArrayList<>();

        PreparedStatement ps;
        ResultSet rs;
        String sql = "SELECT * FROM clientes";
        Connection con = ConnectionDB.getConnection();

        try {
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while(rs.next()){
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                String dni = rs.getString("dni");
                String contacto = rs.getString("contacto");
                String fechaIngreso = rs.getString("fechaIngreso");
                double cuota = rs.getDouble("cuota");
                Cliente cliente = new Cliente(id,nombre,dni,contacto,fechaIngreso,cuota);
                clientes.add(cliente);
            }

        } catch (Exception e) {
            System.out.println("Error al listar: "+e.getMessage());
        }finally {
            try {
                con.close();
            } catch (Exception e) {
                System.out.println("error al cerrar la base de datos: "+e.getMessage());
            }
        }

        return  clientes;
    }

    @Override
    public boolean agregarCliente(Cliente cliente) {
        PreparedStatement ps;
        String sql = "INSERT INTO clientes(nombre,dni,contacto,cuota,fechaIngreso) "+"VALUES(?,?,?,?,?)";
        Connection con = ConnectionDB.getConnection();
        boolean res = false;
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1,cliente.getNombre());
            ps.setString(2,cliente.getDni());
            ps.setString(3,cliente.getContacto());
            ps.setDouble(4,cliente.getCuota());
            ps.setString(5,cliente.getFecha());
            res=ps.execute();
        } catch (Exception e) {
            System.out.println("Error al agregar: "+e.getMessage());
        }finally {
            try {
                con.close();
            } catch (Exception e) {
                System.out.println("error al cerrar la base de datos: "+e.getMessage());
            }
        }
        return res;
    }

    @Override
    public boolean eliminarClientePorID(Cliente cliente) {
        return false;
    }

    @Override
    public boolean modificarCliente(Cliente cliente) {
        return false;
    }
}
