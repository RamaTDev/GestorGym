package org.rama.gestorusuariosgym.controller;


import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import org.rama.gestorusuariosgym.model.Cliente;
import org.rama.gestorusuariosgym.utils.Config;

import java.util.Arrays;


public class AgregarController extends BaseController {

    @FXML
    private ChoiceBox<Integer> choiceBox;

    @FXML
    private Button agregarButton;

    public void initialize(){
        this.choiceBox.getItems().addAll(Config.getCuotas());
        bindButton();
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
    private void bindButton(){
        agregarButton.disableProperty().bind(nombreField.textProperty().isEmpty().
                or(dniField.textProperty().isEmpty().
                        or(contactoField.textProperty().isEmpty().
                                or(choiceBox.valueProperty().isNull()))));
    }

}
