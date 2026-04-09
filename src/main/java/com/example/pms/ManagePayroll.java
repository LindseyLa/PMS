package com.example.pms;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;

public class ManagePayroll {

    @FXML private TextField employeeIdField;
    @FXML private TextField salaryField;
    @FXML private TextField allowanceField;
    @FXML private TextField deductionField;
    @FXML private TextField netSalaryField;

    // 🔍 Load basic salary from employee table
    @FXML
    private void handleLoadSalary() {
        try {
            int id = Integer.parseInt(employeeIdField.getText());
            DBConnection db = new DBConnection ();
            Connection con = db.getConnection();
            String query = "SELECT salary FROM employee WHERE employee_id=?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, id);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                salaryField.setText(String.valueOf(rs.getDouble("salary")));
            } else {
                showAlert("Error", "Employee not found.");
            }

        } catch (Exception e) {
            showAlert("Error", "Invalid ID or database error.");
        }
    }

    // 🧮 Calculate net salary
    @FXML
    private void handleCalculate() {
        try {
            double salary = Double.parseDouble(salaryField.getText());
            //double allowance = Double.parseDouble(allowanceField.getText());
            double deduction = Double.parseDouble(deductionField.getText());

            double net = salary - deduction;

            netSalaryField.setText(String.valueOf(net));

        } catch (Exception e) {
            showAlert("Error", "Invalid input.");
        }
    }

    // 💾 Save payroll record
    @FXML
    private void handleSave() {
        try {
            int empId = Integer.parseInt(employeeIdField.getText());
            double salary = Double.parseDouble(salaryField.getText());
           // double allowance = Double.parseDouble(allowanceField.getText());
            double deduction = Double.parseDouble(deductionField.getText());
            double net = Double.parseDouble(netSalaryField.getText());
            DBConnection db = new DBConnection ();
            Connection con = db.getConnection();

            String query = "INSERT INTO payroll (employee_id, basic_salary, deductions, net_salary, month) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(query);

            pst.setInt(1, empId);
            pst.setDouble(2, salary);
           //pst.setDouble(3, allowance);
            pst.setDouble(3, deduction);
            pst.setDouble(4, net);
            pst.setDate(5, java.sql.Date.valueOf(LocalDate.now()));

            pst.executeUpdate();

            showAlert("Success", "Payroll saved successfully!");
            clearFields();

        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Error", "Failed to save payroll.");
        }
    }

    // 🔔 Alert helper
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }

    // 🧹 Clear fields
    private void clearFields() {
        employeeIdField.clear();
        salaryField.clear();
        //allowanceField.clear();
        deductionField.clear();
        netSalaryField.clear();
    }
}
