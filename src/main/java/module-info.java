module com.example.pms {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.example.pms to javafx.fxml;
    exports com.example.pms;

}
