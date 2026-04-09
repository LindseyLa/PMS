package com.example.pms;

import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class EmployeeWelcomePage {

    @FXML private TableView<Payslip> tableView;

    @FXML private TableColumn<Payslip, Integer> colId;
    @FXML private TableColumn<Payslip, Integer> colEmpId;
    @FXML private TableColumn<Payslip, Double> colSalary;
    @FXML private TableColumn<Payslip, Double> colDeduction;
    @FXML private TableColumn<Payslip, Double> colNet;
    @FXML private TableColumn<Payslip, String> colDate;

    private int employeeId; // set this after login

    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("payrollId"));
        colEmpId.setCellValueFactory(new PropertyValueFactory<>("employeeId"));
        colSalary.setCellValueFactory(new PropertyValueFactory<>("salary"));
        colDeduction.setCellValueFactory(new PropertyValueFactory<>("deduction"));
        colNet.setCellValueFactory(new PropertyValueFactory<>("netSalary"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
    }

    // Called from login page after authentication
    public void showPayslipForEmployee(int empId) {
        this.employeeId = empId;

        // Filter the shared list
        FilteredList<Payslip> filtered = new FilteredList<>(PayslipDataStore.payslipList);
        filtered.setPredicate(p -> p.getEmployeeId() == employeeId);

        tableView.setItems(filtered);
    }
}


