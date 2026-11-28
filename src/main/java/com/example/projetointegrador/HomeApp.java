package com.example.projetointegrador;

import com.example.projetointegrador.diario.view.TelaMenu;
import com.example.projetointegrador.financeiro.TelaMenuFinanceiro;
import com.example.projetointegrador.Metas.view.MenuView;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class HomeApp extends Application {

    @Override
    public void start(Stage stage) {
        Button btnFinanceiro = new Button("Metas Financeiras");
        Button btnDiario = new Button(" Diário");

        btnFinanceiro.setOnAction(e -> {
            Stage financeiroStage = new Stage();
            TelaMenuFinanceiro menu = new TelaMenuFinanceiro(financeiroStage);
            menu.mostrar();
        });

        btnDiario.setOnAction(e -> {
            Stage diarioStage = new Stage();
            TelaMenu menu = new TelaMenu(diarioStage);
            menu.mostrar();
        });

        Button btnMetas = new Button(" Metas");

        btnMetas.setOnAction(e -> {
            Stage metasStage = new Stage();
            MenuView menu = new MenuView();
            menu.start(metasStage);
        });

        VBox root = new VBox(20, btnFinanceiro, btnDiario, btnMetas);
        root.setAlignment(Pos.CENTER);

        Scene scene = new Scene(root, 400, 300);
        stage.setScene(scene);
        stage.setTitle("Projeto Lumen");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}