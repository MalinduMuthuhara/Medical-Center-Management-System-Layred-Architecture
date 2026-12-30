module edu.ijse.layred {
    requires javafx.controls;
    requires javafx.fxml;


    opens edu.ijse.layred to javafx.fxml;
    exports edu.ijse.layred;
}