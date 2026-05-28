package com.example.securerecordsapp.controller;

import com.example.securerecordsapp.model.Record;
import com.example.securerecordsapp.util.DBConnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class RecordsController {

    @FXML
    private TextField nameField;

    @FXML
    private TextField emailField;

    @FXML
    private TableView<Record> recordsTable;

    @FXML
    private TableColumn<Record, Integer> idColumn;

    @FXML
    private TableColumn<Record, String> nameColumn;

    @FXML
    private TableColumn<Record, String> emailColumn;

    private ObservableList<Record> recordsList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        idColumn.setCellValueFactory(
                new PropertyValueFactory<>("id"));

        nameColumn.setCellValueFactory(
                new PropertyValueFactory<>("name"));

        emailColumn.setCellValueFactory(
                new PropertyValueFactory<>("email"));

        loadRecords();
    }

    private void loadRecords() {

        recordsList.clear();

        try(Connection conn = DBConnection.getConnection()) {

            String sql = "SELECT * FROM records";

            PreparedStatement stmt =
                    conn.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();

            while(rs.next()) {

                recordsList.add(
                        new Record(
                                rs.getInt("id"),
                                rs.getString("name"),
                                rs.getString("email")
                        )
                );
            }

            recordsTable.setItems(recordsList);

        } catch(Exception e) {

            e.printStackTrace();
        }
    }

    @FXML
    public void addRecord() {

        String name = nameField.getText();
        String email = emailField.getText();

        if(name.isEmpty() || email.isEmpty()) {

            showAlert("Fill all fields");
            return;
        }

        try(Connection conn = DBConnection.getConnection()) {

            String sql =
                    "INSERT INTO records(name, email) VALUES(?, ?)";

            PreparedStatement stmt =
                    conn.prepareStatement(sql);

            stmt.setString(1, name);
            stmt.setString(2, email);

            stmt.executeUpdate();

            loadRecords();

            nameField.clear();
            emailField.clear();

        } catch(Exception e) {

            e.printStackTrace();
        }
    }

    @FXML
    public void deleteRecord() {

        Record selected =
                recordsTable.getSelectionModel().getSelectedItem();

        if(selected == null) {

            showAlert("Select a record first");
            return;
        }

        try(Connection conn = DBConnection.getConnection()) {

            String sql =
                    "DELETE FROM records WHERE id = ?";

            PreparedStatement stmt =
                    conn.prepareStatement(sql);

            stmt.setInt(1, selected.getId());

            stmt.executeUpdate();

            loadRecords();

        } catch(Exception e) {

            e.printStackTrace();
        }
    }

    @FXML
    public void goBack() {

        try {

            FXMLLoader loader =
                    new FXMLLoader(
                            getClass().getResource("/fxml/dashboard.fxml")
                    );

            Scene scene =
                    new Scene(loader.load());

            Stage stage =
                    (Stage) recordsTable.getScene().getWindow();

            stage.setScene(scene);

        } catch(Exception e) {

            e.printStackTrace();
        }
    }

    private void showAlert(String message) {

        Alert alert =
                new Alert(Alert.AlertType.INFORMATION);

        alert.setContentText(message);

        alert.show();
    }
}