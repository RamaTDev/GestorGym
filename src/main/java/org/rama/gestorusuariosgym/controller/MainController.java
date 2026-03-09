package org.rama.gestorusuariosgym.controller;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import org.rama.gestorusuariosgym.model.Cliente;
import org.rama.gestorusuariosgym.service.ClienteService;
import org.rama.gestorusuariosgym.service.IClienteService;
import org.rama.gestorusuariosgym.utils.Alert;
import org.rama.gestorusuariosgym.utils.Config;
import org.rama.gestorusuariosgym.utils.SceneManager;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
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
    @FXML
    private ImageView img;

    @FXML
    private TextField nombreGym;
    @FXML
    private TextField nombrePropietario;
    @FXML
    private TextField cutaTodosLosDias;
    @FXML
    private TextField cuota3Dias;

    @FXML
    private Label gym;
    @FXML
    private Label propietario;
    @FXML
    private Label imgpath;
    @FXML
    private Button guardarCambios;

    private final ObservableList<Cliente> clientes = FXCollections.observableArrayList();
    private final IClienteService clienteService = new ClienteService();
    private final FilteredList<Cliente> filteredList = new FilteredList<>(clientes);
    private final SortedList<Cliente> sortedList = new SortedList<>(filteredList);
    private final List<String> configList = Config.getConfig();
    private final List<Integer> cuotaslist = Config.getCuotas();


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        configTable();
        setConfig();
        cargarCamposConfigTab();
        bindButton();
        setShowInformacion();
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
        listarTabla();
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

    public void handlerSeleccionar(ActionEvent e){
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Cargar una imagen");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter(
                        "Imágenes", "*.png", "*.jpg", "*.jpeg"
                )
        );
        fileChooser.setInitialDirectory(
                new File(System.getProperty("user.home"))
        );

        Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
        File file = fileChooser.showOpenDialog(stage);
        if(file!=null){
            // String path = file.toURI().toString();
             String path = file.getAbsolutePath();
             configList.set(0,path);
             //mostrar parte de la ruta en el selector
             imgpath.setText(path.substring(path.lastIndexOf("/")+1));
        }
    }

    public void getCamposConfigTab(){;
        String nombreGym = this.nombreGym.getText();
        String propietario = this.nombrePropietario.getText();
        String cuotaTodosLosDias = this.cutaTodosLosDias.getText();
        String cuota3dias = this.cuota3Dias.getText();
        configList.set(1,nombreGym);
        configList.set(2,propietario);
        cuotaslist.set(0,Integer.parseInt(cuotaTodosLosDias));
        cuotaslist.set(1,Integer.parseInt(cuota3dias));
    }

    private void cargarCamposConfigTab(){
        //cargar solo el nombre
        imgpath.setText(configList.getFirst().substring(configList.getFirst().lastIndexOf("/")+1));
        nombreGym.setText(configList.get(1));
        nombrePropietario.setText(configList.get(2));
        cutaTodosLosDias.setText(cuotaslist.getFirst().toString());
        cuota3Dias.setText(cuotaslist.getLast().toString());
    }

   private void setConfig(){

        File file = new File(configList.get(0));
        System.out.printf("el archivo: "+file+" Existe: " +file.exists());
        //validar si la imagen existe
        if(file.exists()){
            String path = file.toURI().toString();
            this.img.setImage(new Image(path));

        }else{
            //poner la imagen de prueba
            String path = getClass().getResource("/img/imgprueba.jpg").toExternalForm();
            System.out.println(path);
            this.img.setImage(new Image(path));
            configList.set(0,path);
        }

        this.gym.setText(configList.get(1));
        this.propietario.setText(configList.get(2));
        cuota1.setText("$"+cuotaslist.getFirst());
        cuota2.setText("$"+cuotaslist.getLast());
   }

    public void handlerGuardadrConfig(){
        getCamposConfigTab();
        Config.escribirConfig(configList);
        Config.escribirCuotas(cuotaslist);
        setConfig();
        Alert.confirmation("Informacion","Se guardaron los cambios.");
    }

    private void bindButton(){
        System.out.println(nombreGym.getText());
        System.out.println(propietario.getText());
        System.out.println(cuota3Dias.getText());
        System.out.println(cutaTodosLosDias.getText());
        System.out.println(imgpath.getText());
        System.out.println(configList.getFirst().substring(configList.getFirst().lastIndexOf("/")+1));


        //validaciones
        BooleanBinding camposVacios =
                nombreGym.textProperty().isEmpty()
                        .or(nombrePropietario.textProperty().isEmpty())
                        .or(cutaTodosLosDias.textProperty().isEmpty())
                        .or(cuota3Dias.textProperty().isEmpty());

        BooleanBinding sinCambios =
                nombreGym.textProperty().isEqualTo(configList.get(1))
                        .and(nombrePropietario.textProperty().isEqualTo(configList.getLast()))
                        .and(cutaTodosLosDias.textProperty().isEqualTo(cuotaslist.getFirst().toString()))
                        .and(cuota3Dias.textProperty().isEqualTo(cuotaslist.getLast().toString()))
                        .and(imgpath.textProperty().isEqualTo(configList.getFirst().substring(configList.getFirst().lastIndexOf("/")+1)));

        guardarCambios.disableProperty().bind(
                camposVacios.or(sinCambios)
        );

    }

}
