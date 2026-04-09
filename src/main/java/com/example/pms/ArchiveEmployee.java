package com.example.pms;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ArchiveEmployee {

    @FXML private TextField idField;
    @FXML private Label nameLabel;
    @FXML private Label emailLabel;

    // 🔍 Load employee info (for confirmation)
    @FXML
    private void handleLoad() {
        try {
            int id = Integer.parseInt(idField.getText());
            DBConnection db = new DBConnection();

            Connection con = db.getConnection();
            String query = "SELECT name, email, status FROM employee WHERE employee_id=?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, id);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                nameLabel.setText("Name: " + rs.getString("name"));
                emailLabel.setText("Email: " + rs.getString("email"));
                String status = rs.getString("status");
                if ("archived".equalsIgnoreCase(status)) {
                    showAlert("Info", "This employee is already archived.");
                }
            } else {
                showAlert("Error", "Employee not found.");
            }

        } catch (NumberFormatException e) {
            showAlert("Error", "Invalid ID.");
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Error", "Failed to load employee.");
        }
    }

    // 📦 Archive employee (instead of delete)
    @FXML
    private void handleArchive() {
        try {
            int id = Integer.parseInt(idField.getText());

            // Confirmation dialog
            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
            confirm.setTitle("Confirm Archive");
            confirm.setContentText("Are you sure you want to archive this employee?");

            if (confirm.showAndWait().get() != ButtonType.OK) {
                return;
            }

            DBConnection db = new DBConnection();
            Connection con = db.getConnection();
            String query = "UPDATE employee SET status='archived' WHERE employee_id=?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, id);

            int rowsUpdated = pst.executeUpdate();

            if (rowsUpdated > 0) {
                showAlert("Success", "Employee archived successfully!");
                clearFields();
            } else {
                showAlert("Error", "Employee not found.");
            }

        } catch (NumberFormatException e) {
            showAlert("Error", "Invalid ID.");
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Error", "Failed to archive employee.");
        }
    }

    // 🔔 Alert helper
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }

    // 🧹 Clear UI
    private void clearFields() {
        idField.clear();
        nameLabel.setText("Name: ");
        emailLabel.setText("Email: ");
    }
}
