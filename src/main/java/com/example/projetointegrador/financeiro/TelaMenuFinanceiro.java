package com.example.projetointegrador.financeiro;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class TelaMenuFinanceiro {

    private Stage stage;

    //Recebe o Stage
    public TelaMenuFinanceiro(Stage stage) {
        this.stage = stage;
    }

    public void mostrar() {

        Label titulo = new Label("Metas Financeiras ");
        titulo.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        Button btnMetas = new Button("Metas Financeiras");
        Button btnCategorias = new Button("Categorias");

        //Abre a tela de Metas em um alert
        btnMetas.setOnAction(e -> {
            System.out.println("");
            Stage janela = new Stage();
            new TelaMetaFinanceira().abrir(janela);
        });


        //Abre a tela de Categorias em um alert
        btnCategorias.setOnAction(e -> {
            System.out.println("");
            Stage janela = new Stage();
            new TelaCategoria().abrir(janela);
        });

        VBox raiz = new VBox(10, titulo, btnMetas, btnCategorias);
        raiz.setAlignment(Pos.CENTER);
        raiz.setPadding(new Insets(30));
        raiz.setStyle("-fx-background-color: #f0f0f0;");

        stage.setTitle("Projeto Financeiro");
        stage.setScene(new Scene(raiz, 320, 200));
        stage.show();
    }
}