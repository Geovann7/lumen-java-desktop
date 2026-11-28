module com.example.projetointegrador {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.projetointegrador to javafx.fxml;
    exports com.example.projetointegrador;
}