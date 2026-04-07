module org.tcna.inyeccion.appjava {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.tcna.inyeccion.appjava to javafx.fxml;
    exports org.tcna.inyeccion.appjava;
}