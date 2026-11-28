package com.example.projetointegrador.financeiro;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.util.ArrayList;

public class TelaMetaFinanceira {
    private ArrayList<MetaFinanceira> metas;
    private ObservableList<MetaFinanceira> listaObs;
    private ListView<MetaFinanceira> listView;

    private TextField txtNome;
    private TextField txtValor;
    private TextField txtData;

    public TelaMetaFinanceira() {
        try {
            metas = MetaFinanceira.lerLista();
        } catch (Exception e) {
            metas = new ArrayList<>();
        }
    }

    //Stage é uma janela no JavaFx , recebe ela como parameto e define o titulo dela
    public void abrir(Stage stage) {
        stage.setTitle("Metas Financeiras");


        listaObs = FXCollections.observableArrayList(metas);
        listView = new ListView<>(listaObs);
        listView.setPrefHeight(200);

        txtNome = new TextField();
        txtNome.setPromptText("Nome da Meta");

        txtValor = new TextField();
        txtValor.setPromptText("Valor da Meta");

        txtData = new TextField();
        txtData.setPromptText("Data Final da Meta");


        Label lblNome = new Label("Nome:");
        Label lblValor = new Label("Valor Alvo:");
        Label lblData = new Label("Data Final:");

        GridPane form = new GridPane();
        form.setHgap(8);
        form.setVgap(8);
        form.add(lblNome, 0, 0);
        form.add(txtNome, 1, 0);
        form.add(lblValor, 0, 1);
        form.add(txtValor, 1, 1);
        form.add(lblData, 0, 2);
        form.add(txtData, 1, 2);


        Button btnAdicionar = new Button("Adicionar");
        Button btnAtualizar = new Button("Atualizar");
        Button btnExcluir = new Button("Excluir");


        HBox botoes = new HBox(8, btnAdicionar, btnAtualizar, btnExcluir);

        listView.setOnMouseClicked(e -> {
            MetaFinanceira selecionada = listView.getSelectionModel().getSelectedItem();
            if (selecionada != null) {
                txtNome.setText(selecionada.getNomeMeta());
                txtValor.setText(String.valueOf(selecionada.getValorMeta()));
                txtData.setText(selecionada.getDataLimiteMeta());
            }
        });


        btnAdicionar.setOnAction(e -> {
            try {
                String nome = txtNome.getText().trim();
                String dataStr = txtData.getText().trim();

                if (nome.isEmpty() || txtValor.getText().trim().isEmpty() || dataStr.isEmpty()) {
                    mostrarAlerta("Preencha todos os campos");
                    return;
                }
                if (!dataStr.matches("\\d{2}/\\d{2}/\\d{4}")) {
                    mostrarAlerta("Digite no formáto dd/mm/aaaa");
                    return;
                }

                double valor = Double.parseDouble(txtValor.getText().trim());
                MetaFinanceira nova = new MetaFinanceira(nome, valor, dataStr);
                MetaFinanceira.adicionarMeta(nova);
                metas = MetaFinanceira.lerLista();
                listaObs.setAll(metas);
                limparCampos();
            } catch (NumberFormatException ex) {
                mostrarAlerta("Valor inválido");
            }
        });

        btnAtualizar.setOnAction(e -> {
            int idx = listView.getSelectionModel().getSelectedIndex();
            if (idx < 0) {
                mostrarAlerta("Selecione uma meta primeiro");
                return;
            }
            try {
                String nome = txtNome.getText().trim();
                String dataStr = txtData.getText().trim();

                if (nome.isEmpty() || txtValor.getText().trim().isEmpty() || dataStr.isEmpty()) {
                    mostrarAlerta("Preencha todos os campos");
                    return;
                }
                if (!dataStr.matches("\\d{2}/\\d{2}/\\d{4}")) {
                    mostrarAlerta("Digite no formáto dd/mm/aaaa");
                    return;
                }

                double valor = Double.parseDouble(txtValor.getText().trim());
                MetaFinanceira m = metas.get(idx);
                m.setNomeMeta(nome);
                m.setValorMeta(valor);
                m.setDataLimiteMeta(dataStr);

                MetaFinanceira.salvarLista(metas);
                listaObs.setAll(metas);
                limparCampos();
            } catch (NumberFormatException ex) {
                mostrarAlerta("Valor inválido");
            }
        });

        btnExcluir.setOnAction(e -> {
            int idx = listView.getSelectionModel().getSelectedIndex();
            if (idx < 0) {
                mostrarAlerta("Selecione uma meta para excluir.");
                return;
            }
            metas.remove(idx);
            MetaFinanceira.salvarLista(metas);
            listaObs.setAll(metas);
            limparCampos();
        });




        VBox raiz = new VBox(12, new Label("Lista de Metas:"), listView, form, botoes);
        raiz.setPadding(new Insets(16));

        stage.setScene(new Scene(raiz, 480, 460));
        stage.show();
    }

    private void limparCampos() {
        txtNome.clear();
        txtValor.clear();
        txtData.clear();
        listView.getSelectionModel().clearSelection();
    }

    private void mostrarAlerta(String msg) {
        Alert alerta = new Alert(Alert.AlertType.WARNING);
        alerta.setTitle("Atenção");
        alerta.setHeaderText(null);
        alerta.setContentText(msg);
        alerta.showAndWait();
    }
}










