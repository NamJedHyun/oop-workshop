package com.example.securerecordsapp.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class DashboardController {

    @FXML
    public void openRecords() {

        try {

            FXMLLoader loader =
                    new FXMLLoader(
                            getClass().getResource("/fxml/records.fxml")
                    );

            Scene scene =
                    new Scene(loader.load());

            Stage stage =
                    (Stage) javafx.stage.Window.getWindows().get(0);

            stage.setScene(scene);

        } catch(Exception e) {

            e.printStackTrace();
        }
    }

    @FXML
    public void logout() {

        try {

            FXMLLoader loader =
                    new FXMLLoader(
                            getClass().getResource("/fxml/login.fxml")
                    );

            Scene scene =
                    new Scene(loader.load());

            Stage stage =
                    (Stage) javafx.stage.Window.getWindows().get(0);

            stage.setScene(scene);

        } catch(Exception e) {

            e.printStackTrace();
        }
    }
}