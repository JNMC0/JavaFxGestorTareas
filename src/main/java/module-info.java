module com.example.crudgestion {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;

    opens com.example.crudgestion to javafx.fxml;
    exports com.example.crudgestion;
}