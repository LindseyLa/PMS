package com.example.pms;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class WelcomePage {

    @FXML
    private void handleEmployees(ActionEvent event) {
        openPage("ManageEmployees.fxml");
    }

    @FXML
    private void handlePayroll(ActionEvent event) {
        openPage("ManagePayroll.fxml");
    }

    @FXML
    private void handlePayslip(ActionEvent event) {
        openPage("ManagePayslip.fxml");
    }

    private void openPage(String fxmlFile) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
            Scene scene = new Scene(loader.load());

            Stage stage = new Stage();
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}