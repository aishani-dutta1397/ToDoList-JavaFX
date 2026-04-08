module ToDoList {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;

    opens application to javafx.fxml; // This allows FXML to see your Controller
    exports application;
}