module org.example.tallerautoplus {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.tallerautoplus to javafx.fxml;
    exports org.example.tallerautoplus;
}