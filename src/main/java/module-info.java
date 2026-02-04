module org.rama.gestorusuariosgym {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires java.sql;

    opens org.rama.gestorusuariosgym to javafx.fxml;
    exports org.rama.gestorusuariosgym;
}