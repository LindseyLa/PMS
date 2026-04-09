package com.example.pms;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class PayslipDataStore {
    // Shared list of payslips across controllers/windows
    public static ObservableList<Payslip> payslipList = FXCollections.observableArrayList();
}

