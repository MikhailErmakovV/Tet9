module com.example.tet9 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.example.tet9 to javafx.fxml;
    exports com.example.tet9;
}