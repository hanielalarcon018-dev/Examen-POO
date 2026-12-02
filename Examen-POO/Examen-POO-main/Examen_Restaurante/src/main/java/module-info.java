module duoc.cl.examen_restaurante {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires java.sql;
    requires mysql.connector.j;
    opens duoc.cl.examen_restaurante to javafx.fxml;
    opens duoc.cl.examen_restaurante.controller to javafx.fxml;
    exports duoc.cl.examen_restaurante;
}