module com.escola.raiodesol {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.google.gson;

    opens com.escola.raiodesol.controllerfx to javafx.fxml;
    opens com.escola.raiodesol.model to com.google.gson;

    exports com.escola.raiodesol.application;
}
