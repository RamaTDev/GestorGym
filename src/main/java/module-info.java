module org.rama.gestorusuariosgym {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;

    opens org.rama.gestorusuariosgym to javafx.fxml;
    exports org.rama.gestorusuariosgym;
}