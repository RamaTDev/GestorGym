package org.rama.gestorusuariosgym.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import org.rama.gestorusuariosgym.model.Cliente;
import org.rama.gestorusuariosgym.service.ClienteService;
import org.rama.gestorusuariosgym.service.IClienteService;
import org.rama.gestorusuariosgym.utils.SceneManager;

import java.io.IOException;

public class MainController {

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

    private void configTable(){
        colDni.setCellValueFactory(new PropertyValueFactory<>("dni"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colVencimiento.setCellValueFactory(new PropertyValueFactory<>("vencimiento"));
        clientes.addAll(clienteService.obtenerClientes());
        tabla.setItems(clientes);
    }

    private  void listarTareas(){
        clientes.setAll(clienteService.obtenerClientes());
    }

    public void showAgregar(){
        try {
            SceneManager.setFxmlLoader("form.fxml");
            FormController formController = SceneManager.getController();
            formController.setAccion(1);
            SceneManager.switchSceneModality("Agregar");
        } catch (IOException e) {
            System.out.println("Error al cargar la scena: "+e.getMessage());
        }
    }

    public void showModificar(){
        try {
            SceneManager.setFxmlLoader("form.fxml");
            FormController formController = SceneManager.getController();
            formController.setAccion(2);
            SceneManager.switchSceneModality("Modificar");
        } catch (IOException e) {
            System.out.println("Error al cargar la scena: "+e.getMessage());
        }
    }

}
