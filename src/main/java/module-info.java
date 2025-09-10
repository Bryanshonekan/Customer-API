module com.example.customerapi {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.customerapi to javafx.fxml;
    exports com.example.customerapi;
}