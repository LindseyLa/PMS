package com.example.pms;


import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.util.HashMap;

public class AdminLogin0 {

    @FXML
    private TextField userIDField;

    @FXML
    private PasswordField userPasswordField;

    @FXML
    private Label messageLabel;

    @FXML
    private Button loginButton;

    // TEMP login storage (you will replace with MySQL later)
    HashMap<String, String> Admindata = new HashMap<>();

    public void initialize() {
        // sample login
        System.out.println("Initialized!");
        Admindata.put("Admin", "Payroll123");
    }

    @FXML
    private void handleLogin() {


        String userID = userIDField.getText();
        String password = userPasswordField.getText();

        if(Admindata.containsKey(userID)){
            if(Admindata.get(userID).equals(password)){
                messageLabel.setTextFill(Color.GREEN);
                messageLabel.setText("Login Successful");

                //new WelcomePage();
                try {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("welcomepage.fxml"));
                    Parent root = loader.load();

                    Stage stage = new Stage();
                    stage.setScene(new Scene(root));
                    stage.show();

                } catch (Exception e) {
                    e.printStackTrace();
                }

            } else {
                messageLabel.setTextFill(Color.RED);
                messageLabel.setText("Wrong Password");
            }
        } else {
            messageLabel.setTextFill(Color.RED);
            messageLabel.setText("UserID not found");
        }
    }
}
