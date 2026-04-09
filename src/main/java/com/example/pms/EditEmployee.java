package com.example.pms;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class EditEmployee {

    @FXML private TextField idField;
    @FXML private TextField nameField;
    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private TextField taxIdField;
    @FXML private TextField bankField;
    @FXML private TextField salaryField;

    // 🔍 LOAD employee data
    @FXML
    private void handleLoad() {
        String idText = idField.getText();

        try {
            DBConnection db = new DBConnection ();
            Connection con = db.getConnection();
            int id = Integer.parseInt(idText);
            String query = "SELECT * FROM employee WHERE employee_id = ?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, id);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                nameField.setText(rs.getString("name"));
                emailField.setText(rs.getString("email"));
                passwordField.setText(rs.getString("password"));
                taxIdField.setText(rs.getString("tax_id"));
                bankField.setText(rs.getString("bank_account"));
                salaryField.setText(String.valueOf(rs.getDouble("salary")));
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

    // ✏️ UPDATE employee
    @FXML
    private void handleUpdate() {

        try {
            int id = Integer.parseInt(idField.getText());
            double salary = Double.parseDouble(salaryField.getText());
            DBConnection db = new DBConnection ();

            Connection con = db.getConnection();

            String query = "UPDATE employee SET name=?, email=?, password=?, tax_id=?, bank_account=?, salary=? WHERE employee_id=?";
            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, nameField.getText());
            pst.setString(2, emailField.getText());
            pst.setString(3, passwordField.getText());
            pst.setString(4, taxIdField.getText());
            pst.setString(5, bankField.getText());
            pst.setDouble(6, salary);
            pst.setInt(7, id);

            int rowsUpdated = pst.executeUpdate();

            if (rowsUpdated > 0) {
                showAlert("Success", "Employee updated successfully!");
            } else {
                showAlert("Error", "Update failed.");
            }

        } catch (NumberFormatException e) {
            showAlert("Error", "Invalid input (ID or Salary).");
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Error", "Failed to update employee.");
        }
    }

    // 🔔 Alert helper
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }
}