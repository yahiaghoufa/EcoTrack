module org.example.ecotrack {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.ecotrack to javafx.fxml;
    exports org.example.ecotrack;
}