package com.example.pms;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class MainPage {

    @FXML
    private Button adminButton;

    @FXML
    private Button employeeButton;

    @FXML
    private void handleAdminClick() {
        loadPage("hello-view.fxml"); // Navigate to Admin Login page
    }

    @FXML
    private void handleEmployeeClick() {
        loadPage("employeelogin.fxml"); // Navigate to Employee Login page
    }

    private void loadPage(String fxmlFile) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.show();

            // Close current homepage window if desired
            Stage currentStage = (Stage) adminButton.getScene().getWindow();
            currentStage.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

