package org.rama.gestorusuariosgym.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import org.rama.gestorusuariosgym.model.Cliente;
import org.rama.gestorusuariosgym.service.ClienteService;
import org.rama.gestorusuariosgym.service.IClienteService;
import org.rama.gestorusuariosgym.utils.Alert;
import org.rama.gestorusuariosgym.utils.SceneManager;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class MainController implements Initializable {

    @FXML
    private TableView<Cliente> tabla;
    @FXML
    private TableColumn<Cliente,String> colDni;
    @FXML
    private TableColumn<Cliente,String> colNombre;
    @FXML
    private TableColumn<Cliente,String> colEstado;
    @FXML
    private TableColumn<Cliente,String> colVencimiento;

    private final ObservableList<Cliente> clientes = FXCollections.observableArrayList();
    private final IClienteService clienteService = new ClienteService();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        configTable();
    }

    private void configTable(){
        colDni.setCellValueFactory(new PropertyValueFactory<>("dni"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colEstado.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getEstado())
        );
        colVencimiento.setCellValueFactory(new PropertyValueFactory<>("vencimiento"));
        clientes.addAll(clienteService.obtenerClientes());
        tabla.setItems(clientes);
        clienteService.obtenerClientes().forEach(System.out::println);
    }

    private  void listarTabla(){
        clientes.setAll(clienteService.obtenerClientes());
    }

    public void showAgregar(){
        try {
            SceneManager.setFxmlLoader("form.fxml");
            FormController formController = SceneManager.getController();
            formController.setAccion(1);
            SceneManager.switchSceneModality("Agregar");
            listarTabla();
        } catch (IOException e) {
            System.out.println("Error al cargar la scena: "+e.getMessage());
        }
    }

    public void showModificar(){
        try {
            Cliente clienteSelec = tabla.getSelectionModel().getSelectedItem();
            if(clienteSelec !=null){
                SceneManager.setFxmlLoader("form.fxml");
                FormController formController = SceneManager.getController();
                formController.setClienteSeleccionado(clienteSelec);
                formController.setAccion(2);

                SceneManager.switchSceneModality("Modificar");
            }else{
                String mensaje = "Error: Debes seleccionar algun cliente.";
                Alert.error("Error",mensaje);
            }
        } catch (IOException e) {
            System.out.println("Error al cargar la scena: "+e.getMessage());
        }
    }

    public void handlerEliminar(){
        Cliente cliente = tabla.getSelectionModel().getSelectedItem();
        if(cliente!=null){
            String mensaje = "Estas seguro de eliminar a: "+cliente.getNombre();
            boolean res = Alert.confirmation("Eliminar Cliente",mensaje);
            if(res){
                clienteService.eliminarCliente(cliente);
                listarTabla();
            }
        }else
            Alert.error("Error","Ningun cliente seleccionado.");


    }


}
