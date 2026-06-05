module com.ucv.lab09 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;

    opens com.ucv.lab09.controller to javafx.fxml;
    opens com.ucv.lab09 to javafx.fxml;

    exports com.ucv.lab09;
    exports com.ucv.lab09.controller;
    exports com.ucv.lab09.model;
    exports com.ucv.lab09.service;

}