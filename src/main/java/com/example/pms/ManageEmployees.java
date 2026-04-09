package com.example.pms;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class ManageEmployees {

    private Stage stage;

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    @FXML
    private void handleAdd(ActionEvent event) {
        openPage("addemployee.fxml");
    }
    ///com.example.pms/
    @FXML
    private void handleEdit(ActionEvent event) {
        openPage("editemployee.fxml");
    }

    @FXML
    private void handleDelete(ActionEvent event) {
        openPage("archiveemployee.fxml");
    }

    private void openPage(String fxmlFile) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
            Scene scene = new Scene(loader.load());

            Stage newStage = new Stage();
            newStage.setScene(scene);
            newStage.show();

            // Close current window
            if (stage != null) {
                stage.close();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
