module com.example.securerecordsapp {

    requires javafx.controls;
    requires javafx.fxml;

    requires java.sql;

    requires com.zaxxer.hikari;
    requires io.github.cdimascio.dotenv.java;

    opens com.example.securerecordsapp to javafx.fxml;
    opens com.example.securerecordsapp.controller to javafx.fxml;
    opens com.example.securerecordsapp.model to javafx.base;

    exports com.example.securerecordsapp;
    exports com.example.securerecordsapp.controller;
    exports com.example.securerecordsapp.model;
}