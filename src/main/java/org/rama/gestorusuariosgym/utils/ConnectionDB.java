package org.rama.gestorusuariosgym.utils;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionDB {

    public static Connection getConnection(){

        Connection connection = null;

        String db = "clientesgym.db";
        String path = "jdbc:sqlite:"+System.getProperty("user.dir")+"/db/"+db;


        try {
            Class.forName("org.sqlite.JDBC");
            connection = DriverManager.getConnection(path);
        } catch (Exception e) {
            System.out.println("Error al conectar: "+e.getMessage());
        }

        return connection;
    }
}
