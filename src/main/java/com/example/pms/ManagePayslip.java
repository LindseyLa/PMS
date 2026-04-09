package com.example.pms;

import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ManagePayslip {

    @FXML private TableView<Payslip> tableView;

    @FXML private TableColumn<Payslip, Integer> colId;
    @FXML private TableColumn<Payslip, Integer> colEmpId;
    @FXML private TableColumn<Payslip, Double> colSalary;
    @FXML private TableColumn<Payslip, Double> colDeduction;
    @FXML private TableColumn<Payslip, Double> colNet;
    @FXML private TableColumn<Payslip, String> colDate;

    @FXML
    private void handleLoad() {
        try {
            DBConnection db = new DBConnection();
            Connection con = db.getConnection();

            String query = "SELECT * FROM payroll";
            PreparedStatement pst = con.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            // Clear old data so we don’t get duplicates
            PayslipDataStore.payslipList.clear();

            while (rs.next()) {
                String dateStr = rs.getString("month");

                PayslipDataStore.payslipList.add(new Payslip(
                        rs.getInt("payroll_id"),
                        rs.getInt("employee_id"),
                        rs.getDouble("basic_salary"),
                        rs.getDouble("deductions"),
                        rs.getDouble("net_salary"),
                        dateStr
                ));
            }

            System.out.println("Loaded: " + PayslipDataStore.payslipList.size()); // debug

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("payrollId"));
        colEmpId.setCellValueFactory(new PropertyValueFactory<>("employeeId"));
        colSalary.setCellValueFactory(new PropertyValueFactory<>("salary"));
        colDeduction.setCellValueFactory(new PropertyValueFactory<>("deduction"));
        colNet.setCellValueFactory(new PropertyValueFactory<>("netSalary"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));

        // Bind to the shared list
        tableView.setItems(PayslipDataStore.payslipList);
    }
}

