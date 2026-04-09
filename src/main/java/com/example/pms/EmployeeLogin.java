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

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class EmployeeLogin {

    @FXML
    private TextField userEmailField;

    @FXML
    private PasswordField userPasswordField;

    @FXML
    private Label messageLabel;

    @FXML
    private Button loginButton;

    @FXML
    private void handleLogin() {
        String email = userEmailField.getText();
        String password = userPasswordField.getText();

        if (authenticateEmployee(email, password)) {
            messageLabel.setTextFill(Color.GREEN);
            messageLabel.setText("Login Successful");

            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("employeewelcomepage.fxml"));
                Parent root = loader.load();

                Stage stage = new Stage();
                stage.setScene(new Scene(root));
                stage.show();

                // Close login window
                Stage currentStage = (Stage) loginButton.getScene().getWindow();
                currentStage.close();

            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            messageLabel.setTextFill(Color.RED);
            messageLabel.setText("Invalid email or password");
        }
    }

    private boolean authenticateEmployee(String email, String password) {
        boolean isValid = false;

        // Adjust DB URL, user, and password to match your setup
        String url = "jdbc:mysql://localhost:3306/pms";
        String user = "root";
        String dbPassword = "mysql";

        String query = "SELECT * FROM employee WHERE email = ? AND password = ?";

        try (Connection con = DriverManager.getConnection(url, user, dbPassword);
             PreparedStatement stmt = con.prepareStatement(query)) {

            stmt.setString(1, email);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                isValid = true; // Found a matching employee
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return isValid;
    }
}
