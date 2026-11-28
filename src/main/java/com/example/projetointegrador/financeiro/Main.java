package com.example.projetointegrador.financeiro;



import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage stagePrincipal) {


        Label titulo = new Label("Sistema Financeiro Pessoal");
        titulo.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        Button btnMetas = new Button("Gerenciar Metas");


        Button btnCategorias = new Button("Categorias");


        btnMetas.setOnAction(e -> {
            Stage janela = new Stage();
            new TelaMetaFinanceira().abrir(janela);
        });

        btnCategorias.setOnAction(e -> {
            Stage janela = new Stage();
            new TelaCategoria().abrir(janela);
        });

        VBox raiz = new VBox(10, titulo, btnMetas, btnCategorias);
        raiz.setAlignment(Pos.CENTER);
        raiz.setPadding(new Insets(30));
        raiz.setStyle("-fx-background-color: #f0f0f0;");

        stagePrincipal.setScene(new Scene(raiz, 320, 200));
        raiz.setStyle("-fx-background-color: #f0f0f0;");
        stagePrincipal.show();


    }



}