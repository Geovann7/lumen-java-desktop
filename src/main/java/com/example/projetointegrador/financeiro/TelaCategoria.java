package com.example.projetointegrador.financeiro;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.util.ArrayList;







public class TelaCategoria {

    private ArrayList<Categoria> categorias;
    private ObservableList<Categoria> listaObs;
    private ListView<Categoria> listView;
//Campo de texto
    private TextField txtCategoria;
    private TextField txtDescricao;
    private TextField txtData;
//Construtor
    public TelaCategoria() {
        try {
            categorias = Categoria.lerLista();
        } catch (Exception e) {
            categorias = new ArrayList<>();
        }
    }
//Metodo principal da tela
    public void abrir(Stage stage) {

        stage.setTitle("Categorias Financeiras");

        listaObs = FXCollections.observableArrayList(categorias);
//listVier do override
        listView = new ListView<>(listaObs);
        listView.setPrefHeight(200);
//Entrada
        txtCategoria = new TextField();
        txtCategoria.setPromptText("Categoria Financeira");

        txtDescricao = new TextField();
        txtDescricao.setPromptText("Descrição");

        txtData = new TextField();
        txtData.setPromptText("Data");

        Label lblCategoria = new Label("Categoria:");
        Label lblDescricao = new Label("Descrição:");
        Label lblData = new Label("Data:");
//Formulário
        GridPane form = new GridPane();
        form.setHgap(8);
        form.setVgap(8);

        form.add(lblCategoria, 0, 0);
        form.add(txtCategoria, 1, 0);

        form.add(lblDescricao, 0, 1);
        form.add(txtDescricao, 1, 1);

        form.add(lblData, 0, 2);
        form.add(txtData, 1, 2);

        Button btnAdicionar = new Button("Adicionar");
        Button btnAtualizar = new Button("Atualizar");
        Button btnExcluir = new Button("Excluir");


        HBox botoes = new HBox(8,
                btnAdicionar,  btnAtualizar, btnExcluir);
//Evento de clicar na lista
        listView.setOnMouseClicked(e -> {

            Categoria selecionada =
                    listView.getSelectionModel().getSelectedItem();

            if (selecionada != null) {

                txtCategoria.setText(selecionada.getCategoriaFinanceira());
                txtDescricao.setText(selecionada.getDescricaoCategoria());
                txtData.setText(selecionada.getDataCategoria());
            }
        });
//Botao Adicionar


        btnAdicionar.setOnAction(e -> {

            String categoria = txtCategoria.getText().trim();

            String descricao = txtDescricao.getText().trim();

            String data = txtData.getText().trim();

            if (categoria.isEmpty() || descricao.isEmpty() || data.isEmpty()) {
                mostrarAlerta("Preencha todos os campos.");
                return;
            }

            if (!data.matches("\\d{2}/\\d{2}/\\d{4}")) {
                mostrarAlerta("Data inválida. Use dd/MM/aaaa.");
                return;
            }

            Categoria nova = new Categoria(categoria, descricao, data);

            Categoria.adicionarCategoria(nova);
            categorias = Categoria.lerLista();
            listaObs.setAll(categorias);
            limparCampos();
        });



        //Botão atualizar
        btnAtualizar.setOnAction(e -> {

            int idx = listView.getSelectionModel()
                            .getSelectedIndex();

            if (idx < 0) {mostrarAlerta("Selecione uma categoria.");
                return;
            }

            String categoria = txtCategoria.getText().trim();

            String descricao = txtDescricao.getText().trim();

            String data = txtData.getText().trim();

            if (categoria.isEmpty() || descricao.isEmpty() || data.isEmpty()) {

                mostrarAlerta("Preencha todos os campos.");
                return;
            }

            if (!data.matches("\\d{2}/\\d{2}/\\d{4}")) {

                mostrarAlerta("Data inválida. Use dd/MM/aaaa.");
                return;
            }

            Categoria c = categorias.get(idx);

            c.setCategoriaFinanceira(categoria);
            c.setDescricaoCategoria(descricao);
            c.setDataCategoria(data);

            Categoria.salvarLista(categorias);

            listaObs.setAll(categorias);

            limparCampos();
        });

        //Botão excluir


        btnExcluir.setOnAction(e -> {

            int idx = listView.getSelectionModel().getSelectedIndex();

            if (idx < 0) {mostrarAlerta("Selecione uma categoria.");
                return;
            }

            categorias.remove(idx);

            Categoria.salvarLista(categorias);

            listaObs.setAll(categorias);

            limparCampos();
        });
//Botão limpar


        VBox raiz = new VBox(
                10,
                new Label("Lista de Categorias:"),
                listView, form, botoes);

        raiz.setPadding(new Insets(16));

        stage.setScene(
                new Scene(raiz, 500, 450));

        stage.show();
    }

    private void limparCampos() {

        txtCategoria.clear();
        txtDescricao.clear();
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