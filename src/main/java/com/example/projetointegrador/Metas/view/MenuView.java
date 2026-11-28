package com.example.projetointegrador.Metas.view;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MenuView {

    public void start(Stage stage) {
        Button btnCategoria = new Button("Gerenciar Categorias");
        Button btnMeta = new Button("Gerenciar Metas");

        btnCategoria.setOnAction(e -> {
            stage.close();
            new CategoriaView().start(new Stage());
        });

        btnMeta.setOnAction(e -> {
            stage.close();
            new MetaView().start(new Stage());
        });

        VBox root = new VBox(10, btnCategoria, btnMeta);
        stage.setScene(new Scene(root, 300, 200));
        stage.setTitle("Menu Principal");
        stage.show();
    }
}
