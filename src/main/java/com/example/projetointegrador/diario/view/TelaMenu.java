package com.example.projetointegrador.diario.view;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;

public class TelaMenu {
        private Stage stage;
        private Scene cena;

        public TelaMenu(Stage stage) {
            this.stage = stage;
        }

        public void mostrar() {
            this.criarUI();
            this.stage.show();
        }

        private void criarUI() {
            this.stage.setTitle("Janela de Inicio Diário");
            VBox layout = new VBox();
            layout.setStyle("-fx-padding: 20; -fx-alignment: center;");
            layout.setSpacing((double) 30.0F);
            Label labelMensagem = new Label("Diário Pessoal");
            labelMensagem.setFont(new Font("Arial", (double) 26.0F));
            layout.getChildren().add(labelMensagem);
            Button btn1 = new Button("Tela para Diário");
            btn1.setOnAction(new EventHandler<ActionEvent>() {
                @Override
                public void handle(ActionEvent actionEvent) {
                    System.out.println("Botão Tela para Diário clicado com sucesso!");
                    TelaEntradaDiario telaDiario = new TelaEntradaDiario(TelaMenu.this.stage);
                    telaDiario.mostrar();
                }
            });
                Button btn2 = new Button("Tela Registro de Humor");
                btn2.setOnAction((e) -> {
                    System.out.println("Botão Tela Registro de Humor clicado com sucesso!");
                    TelaRegistroHumor telaHumor = new TelaRegistroHumor(this.stage);
                    telaHumor.mostrar();

            });
            layout.getChildren().add(btn1);
            layout.getChildren().add(btn2);
            this.cena = new Scene(layout, (double) 800.0F, (double) 500.0F);
            this.stage.setScene(this.cena);
        }
    }

