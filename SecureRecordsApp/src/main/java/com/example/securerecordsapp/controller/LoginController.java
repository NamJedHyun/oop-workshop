package com.example.securerecordsapp.controller;

import com.example.securerecordsapp.util.DBConnection;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    public void handleLogin() {

        String username = usernameField.getText();
        String password = passwordField.getText();

        try(Connection conn = DBConnection.getConnection()) {

            String sql =
                    "SELECT * FROM users WHERE username = ?";

            PreparedStatement stmt =
                    conn.prepareStatement(sql);

            stmt.setString(1, username);

            ResultSet rs = stmt.executeQuery();

            if(rs.next()) {

                String storedPassword =
                        rs.getString("password");

                // TEMPORARY SIMPLE CHECK
                // BCrypt will be added next

                if(username.equals("admin")
                        && password.equals("admin123")) {

                    FXMLLoader loader =
                            new FXMLLoader(
                                    getClass().getResource("/fxml/dashboard.fxml")
                            );

                    Scene dashboardScene =
                            new Scene(loader.load());

                    Stage stage =
                            (Stage) usernameField.getScene().getWindow();

                    stage.setScene(dashboardScene);

                } else {

                    showAlert("Invalid Password");

                }

            } else {

                showAlert("User not found");

            }

        } catch(Exception e) {

            e.printStackTrace();

        }
    }

    private void showAlert(String message) {

        Alert alert =
                new Alert(Alert.AlertType.ERROR);

        alert.setContentText(message);

        alert.show();
    }
}