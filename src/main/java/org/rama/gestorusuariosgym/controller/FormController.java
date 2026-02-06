package org.rama.gestorusuariosgym.controller;

import javafx.application.Platform;
import javafx.event.ActionEvent;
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
    private TextField estado;


    @FXML
    private Label nombreForm;

    @FXML
    private Label fechaActual;
    @FXML
    private Label fehcaIngreso;

    @FXML
    private HBox ingresoWrapper;
    @FXML
    private HBox estadoWrapper;

    @FXML
    private Button botonAccion;

    @FXML
    private ChoiceBox<String> choicebox;

    private Cliente clienteSeleccionado;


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
        campoNombre.setText(clienteSeleccionado.getNombre());
        campoDni.setText(clienteSeleccionado.getDni());
        campoContacto.setText(clienteSeleccionado.getContacto());
        fehcaIngreso.setText(clienteSeleccionado.getFechaIngreso().toString());
        campoDni.setDisable(true);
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
        fehcaIngreso.setText(clienteSeleccionado.getFechaIngreso().toString());
        estado.setText(clienteSeleccionado.getEstado());
        //ocultar solo el boton
        botonAccion.setVisible(false);
        botonAccion.setManaged(false);

    }

    public void setClienteSeleccionado(Cliente clienteSeleccionado) {
        this.clienteSeleccionado = clienteSeleccionado;
    }

    private Cliente clienteCampos(){
        String nombre = campoNombre.getText();
        String dni = campoDni.getText();
        String contacto = campoContacto.getText();
        Cliente cliente = new Cliente(nombre,dni,contacto,20000);
        return cliente;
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
        Cliente cliente = clienteCampos();
        clienteService.agregarCliente(cliente);
       //falta ver como solucionar el tema de la cuota para agregar
    }


    private void handlerModificar(){

        System.out.println(clienteCampos());

    }


    private void getFechaActual(){
        LocalDate fechaNow = LocalDate.now();
        this.fechaActual.setText(fechaNow.toString());
    }

    //bind boton
    private void bindBoton(){
        botonAccion.disableProperty().bind(campoNombre.textProperty().isEmpty().
                        or(campoDni.textProperty().isEmpty().
                                or(choicebox.valueProperty().isNull())));


    }

}
