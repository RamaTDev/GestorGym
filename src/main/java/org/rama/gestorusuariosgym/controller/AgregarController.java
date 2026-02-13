package org.rama.gestorusuariosgym.controller;


import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import org.rama.gestorusuariosgym.model.Cliente;
import org.rama.gestorusuariosgym.utils.Config;

import java.util.Arrays;


public class AgregarController extends BaseController {

    @FXML
    private ChoiceBox<Integer> choiceBox;

    public void initialize(){
        this.choiceBox.getItems().addAll(Config.getCuotas()[0],Config.getCuotas()[1]);
    }


    private Cliente getClienteCampos(){
        String nombre = this.nombreField.getText();
        String dni = this.dniField.getText();
        String contacto = this.contactoField.getText();
        int cuota = choiceBox.getValue();
        System.out.println(cuota);
        return new Cliente(nombre,dni,contacto,cuota);
    }

    public void handlerAgregar(){
        Cliente cliente = getClienteCampos();
        this.clienteService.agregarCliente(cliente);
        System.out.println("Agregado...");
    }

}
