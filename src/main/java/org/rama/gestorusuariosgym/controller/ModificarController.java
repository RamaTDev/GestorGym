package org.rama.gestorusuariosgym.controller;

import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;

public class ModificarController extends BaseController {

    @FXML
    private ChoiceBox<Integer> choiceBox;


    public void onClienteSet(){
        cargarCampos();
    }

    private void cargarCampos(){
        this.nombreField.setText(this.cliente.getNombre());
        this.dniField.setText(this.cliente.getDni());
        this.contactoField.setText(this.cliente.getContacto());
        this.choiceBox.setValue(cliente.getCuota());
    }


    public void handlerModificar(){
        String nombre = this.nombreField.getText();
        String contacto = this.contactoField.getText();
        this.cliente.setNombre(nombre);
        this.cliente.setContacto(contacto);
        this.clienteService.actualizarCliente(cliente);
    }


}
