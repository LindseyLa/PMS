package com.example.pms;


import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class ManageEmployees1 extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("ManageEmployees.fxml"));
        Scene scene = new Scene(loader.load());

        ManageEmployees controller = loader.getController();
        controller.setStage(stage);

        stage.setTitle("Manage Employees");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
