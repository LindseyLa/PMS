package com.example.pms;

import com.example.pms.DBConnection;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class AddEmployee {

    @FXML
    private TextField nameField;

    @FXML
    private TextField emailField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private TextField taxIdField;

    @FXML
    private TextField bankField;

    @FXML
    private TextField salaryField;

    @FXML
    private void handleAddEmployee() {

        String name = nameField.getText();
        String email = emailField.getText();
        String password = passwordField.getText();
        String role = "employee";
        String taxId = taxIdField.getText();
        String bank = bankField.getText();
        String salaryStr = salaryField.getText();

        try {
            DBConnection db = new DBConnection ();
            Connection con = db.getConnection();
            double salary = Double.parseDouble(salaryStr);


            String query = "INSERT INTO employee (name, email, password, role, tax_id, bank_account, salary) VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, name);
            pst.setString(2, email);
            pst.setString(3, password);
            pst.setString(4, role);
            pst.setString(5, taxId);
            pst.setString(6, bank);
            pst.setDouble(7, salary);

            pst.executeUpdate();

            showAlert("Success", "Employee Added Successfully!");

            clearFields();

        } catch (NumberFormatException e) {
            showAlert("Error", "Salary must be a valid number.");
        } catch (Exception ex) {
            ex.printStackTrace();
            showAlert("Error", "Failed to add employee.");
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void clearFields() {
        nameField.clear();
        emailField.clear();
        passwordField.clear();
        taxIdField.clear();
        bankField.clear();
        salaryField.clear();
    }
}