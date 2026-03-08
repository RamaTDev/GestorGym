package org.rama.gestorusuariosgym.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.Label;
import org.rama.gestorusuariosgym.utils.Alert;
import org.rama.gestorusuariosgym.utils.Config;
import org.rama.gestorusuariosgym.utils.SceneManager;

import java.io.IOException;

public class InfoController extends BaseController{

    @FXML
    private Label precioCuota;
    @FXML
    private Label fechaIngreso;
    @FXML
    private Label fechaVencimiento;
    @FXML
    private Label estado;
    @FXML
    private Button renovarButton;

    public void onClienteSet(){
        cargarCampos();
    }

    private void cargarCampos(){
        this.nombreField.setText(this.cliente.getNombre());
        this.dniField.setText(this.cliente.getDni());
        this.contactoField.setText(this.cliente.getContacto());
        actualizarCampos();
        this.renovarButton.setDisable(this.cliente.getEstado().equals("Activo"));
    }

    private void actualizarCampos(){
        this.precioCuota.setText(String.valueOf(this.cliente.getCuota()));
        this.fechaIngreso.setText(this.cliente.getFechaIngreso().toString());
        this.fechaVencimiento.setText(this.cliente.getVencimiento().toString());
        this.estado.setText(this.cliente.getEstado());
    }

    public void handlerRenovar(){
        ChoiceDialog<Integer> dialog = new ChoiceDialog<>(this.cliente.getCuota());
        dialog.getItems().addAll(Config.getCuotas());
        dialog.setTitle("Renovar");
        dialog.setHeaderText("Selecciona una cuota:");
        dialog.showAndWait().ifPresent(opcion -> {
            this.cliente.setCuota(opcion);
            this.clienteService.renovarCliente(this.cliente);
            actualizarCampos();
        });
        Alert.information("Informacion","Cliente renovado con exito.");

    }
}
