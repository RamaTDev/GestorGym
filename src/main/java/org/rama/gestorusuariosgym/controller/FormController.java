package org.rama.gestorusuariosgym.controller;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import org.rama.gestorusuariosgym.model.Cliente;
import org.rama.gestorusuariosgym.service.ClienteService;
import org.rama.gestorusuariosgym.service.IClienteService;

import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class FormController implements Initializable {


    @FXML
    private TextField campoNombre;
    @FXML
    private TextField campoDni;
    @FXML
    private TextField campoContacto;


    @FXML
    private Label nombreForm;
    @FXML
    private Label fechaIngreso;
    @FXML
    private Label fechaActual;

    @FXML
    private HBox ingresoWrapper;
    @FXML
    private HBox estadoWrapper;

    @FXML
    private Button botonAccion;

    @FXML
    private ChoiceBox<String> choicebox;


    private  final IClienteService clienteService = new ClienteService();
    private int accion; // 1-agregar,2-modificar, 3-Solo vista;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        choicebox.getItems().addAll("Cuota Mensual: Precio","Cuota 3 dias: Precio");
        bindBoton();
        getFechaActual();
    }


    //Manejar Agregar-Modificar-SoloVista

    //se selecciona una accion y se cambia la vista
    public void setAccion(int numerAction){
        this.accion = numerAction;
        switch (accion){
            case 1: {
                setAgregar();
                break;
            }
            case 2:{
                setModificar();
                break;
            }
            case 3: {
                setSoloVista();
                break;
            }
        }

    }

    private void setModificar(){
        nombreForm.setText("Modificar Cliente");
        botonAccion.setText("Modificar");
    }

    private void setAgregar(){
        nombreForm.setText("Agregar Cliente");
        botonAccion.setText("Agregar");
        //ocultar
        estadoWrapper.setVisible(false);
        estadoWrapper.setManaged(false);
        ingresoWrapper.setVisible(false);
        ingresoWrapper.setManaged(false);

    }

    private void setSoloVista(){
        nombreForm.setText("Informacion Cliente");
        //ocultar solo el boton
        botonAccion.setVisible(false);
        botonAccion.setManaged(false);

    }

    // Accion
    public void handlerAccion(){
        switch (accion){
            case 1: {
                handlerAgregar();
                break;
            }
            case 2:{
                handlerModificar();
                break;
            }
        }
    }


    //metodos

    private void handlerAgregar(){
       String nombre = campoNombre.getText();
       String dni = campoDni.getText();
       String contacto = campoContacto.getText();
       Cliente cliente = new Cliente(nombre,dni,contacto,fechaActual.getText(),20000);
       clienteService.agregarCliente(cliente);
       //falta ver como solucionar el tema de la cuota para agregar
    }

    private void handlerModificar(){

    }


    private void getFechaActual(){
        LocalDate fechaNow = LocalDate.now();
        this.fechaActual.setText(fechaNow.toString());
    }

    //bind boton
    private void bindBoton(){
        botonAccion.disableProperty().bind(campoNombre.textProperty().isEmpty().
                or(campoContacto.textProperty().isEmpty().
                        or(campoDni.textProperty().isEmpty().
                                or(choicebox.valueProperty().isNull()))));


    }

}
