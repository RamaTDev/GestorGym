package org.rama.gestorusuariosgym.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import org.rama.gestorusuariosgym.model.Cliente;
import org.rama.gestorusuariosgym.service.ClienteService;
import org.rama.gestorusuariosgym.service.IClienteService;

public abstract class BaseController {

    protected  IClienteService clienteService = new ClienteService();

    protected  Cliente cliente;

    @FXML
    protected TextField nombreField;
    @FXML
    protected TextField dniField;
    @FXML
    protected TextField contactoField;


    protected void setCliente(Cliente cliente){
        if(cliente != null){
            this.cliente = cliente;
            onClienteSet();
        }

        else System.out.println("Error: Cliente nulo.");
    }

    protected void onClienteSet() {}


}
