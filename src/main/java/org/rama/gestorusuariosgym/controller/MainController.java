package org.rama.gestorusuariosgym.controller;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.rama.gestorusuariosgym.model.Cliente;
import org.rama.gestorusuariosgym.service.ClienteService;
import org.rama.gestorusuariosgym.service.IClienteService;
import org.rama.gestorusuariosgym.utils.Alert;
import org.rama.gestorusuariosgym.utils.Config;
import org.rama.gestorusuariosgym.utils.SceneManager;
import java.io.IOException;
import java.net.URL;
import java.util.List;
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

    @FXML
    private Label cuota1;
    @FXML
    private Label cuota2;
    @FXML
    private Label cantidadClientes;
    @FXML
    private Label activos;
    @FXML
    private TextField buscado;

    @FXML
    private ToggleGroup grupo;
    @FXML
    private ToggleButton toggleActivos;
    @FXML
    private ToggleButton toggleInactivos;


    private final ObservableList<Cliente> clientes = FXCollections.observableArrayList();
    private final IClienteService clienteService = new ClienteService();
    private final FilteredList<Cliente> filteredList = new FilteredList<>(clientes);
    private final SortedList<Cliente> sortedList = new SortedList<>(filteredList);

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        configTable();
        setShowInformacion();
        cargarCuotas();
        actualizarCantidad();
        searchAndFilters();

    }

    private void searchAndFilters(){
        sortedList.comparatorProperty().bind(tabla.comparatorProperty());
        //agregamos listener al grupo tooggle y al textfield de la searchbar
        grupo.selectedToggleProperty().addListener(
                (obs,oldToggle,newTooggle)-> aplicarFiltros()
        );
        buscado.textProperty().addListener(
                (obs,oldtxt,newtxt) -> aplicarFiltros());
    }

    private void aplicarFiltros(){
        Toggle toggleSelected = grupo.getSelectedToggle();
        String texto = buscado.getText();


        filteredList.setPredicate( cliente -> {

            //Filtro por estado

            //asumimos que se muestran todos los clientes
            boolean estadoValido = true;

            //ver que toggle fue presionado
            if (toggleSelected == toggleActivos) {
                estadoValido = cliente.getEstado().equals("Activo");
            }
            else if (toggleSelected == toggleInactivos) {
                estadoValido = cliente.getEstado().equals("Inactivo");
            }

            //Filtro por texto
            boolean textoValido = texto.isEmpty() //si el texto esta vacio o busca por nombre o dni
                    || cliente.getNombre().toLowerCase().contains(texto)
                    || cliente.getDni().contains(texto);

            //decide si el cliente pasa el filtro
            return estadoValido && textoValido;
        });

        //actualizamos la tabla
        this.tabla.setItems(sortedList);
    }

    private void actualizarCantidad(){
        this.cantidadClientes.setText(clientes.size()+"");
        int cant = clientes.stream().filter(cliente -> cliente.getEstado().equals("Activo")).toList().size();
        activos.setText(cant+"");
    }

    private void cargarCuotas(){
        List<Integer> cuotas = Config.getCuotas();
        cuota1.setText("$"+cuotas.getFirst());
        cuota2.setText("$"+cuotas.getLast());
    }

    private void setShowInformacion(){
        tabla.setOnMouseClicked(e -> {
            Cliente cliente = tabla.getSelectionModel().getSelectedItem();
            if (cliente != null) {
                if(e.getClickCount() == 2){
                    try {
                        SceneManager.setFxmlLoader("informacion.fxml");
                        InfoController infoController = SceneManager.getController();
                        infoController.setCliente(cliente);
                        SceneManager.switchSceneModality("Informacion");
                    } catch (IOException ex) {
                        System.out.println("Error al cargar la vista informacion: "+ex.getMessage());
                    }
                }
            }
        });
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
    }

    private  void listarTabla(){
        clientes.setAll(clienteService.obtenerClientes());
        actualizarCantidad();
    }

    public void showAgregar(){
        try {
            SceneManager.setFxmlLoader("agregar.fxml");
            SceneManager.switchSceneModality("Agregar");
            listarTabla();
        } catch (IOException e) {
            System.out.println("Error al cargar la scena: "+e.getMessage());
        }

    }

    public void showModificar(){
        try {
            Cliente clienteSelecionado = tabla.getSelectionModel().getSelectedItem();
            if(clienteSelecionado!=null){
                SceneManager.setFxmlLoader("modificar.fxml");
                ModificarController modificarController = SceneManager.getController();
                modificarController.setCliente(clienteSelecionado);
                SceneManager.switchSceneModality("Modificar");
                listarTabla();
            }else{
                Alert.error("Error","Debes seleccion un cliente.");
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
