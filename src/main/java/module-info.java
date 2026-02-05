module org.rama.gestorusuariosgym {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires java.sql;

    opens org.rama.gestorusuariosgym.controller to javafx.fxml;
    opens org.rama.gestorusuariosgym.model to javafx.base;
    exports org.rama.gestorusuariosgym;
}