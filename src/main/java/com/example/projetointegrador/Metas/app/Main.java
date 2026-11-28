package com.example.projetointegrador.Metas.app;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import com.example.projetointegrador.Metas.view.CategoriaView;
import com.example.projetointegrador.Metas.view.MetaView;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        Button btnCat = new Button("Categorias");
        Button btnMeta = new Button("Metas");

        btnCat.setOnAction(e -> new CategoriaView().start(stage));
        btnMeta.setOnAction(e -> new MetaView().start(stage));

        VBox root = new VBox(10, btnCat, btnMeta);

        stage.setScene(new Scene(root, 300, 200));
        stage.setTitle("Menu");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}