package com.example.projetointegrador.Metas.view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import com.example.projetointegrador.Metas.model.Categoria;
import com.example.projetointegrador.Metas.repository.CategoriaRepository;
import com.example.projetointegrador.Metas.Util.AlertaUtil;

import java.util.ArrayList;

public class CategoriaView {

    private CategoriaRepository repo = new CategoriaRepository();
    private ObservableList<Categoria> lista = FXCollections.observableArrayList();

    public void start(Stage stage) {

        TextField nome = new TextField();
        nome.setPromptText("Nome");

        TextField desc = new TextField();
        desc.setPromptText("Descrição");

        TextField cor = new TextField();
        cor.setPromptText("Cor");

        Button salvar = new Button("Salvar");
        Button atualizar = new Button("Atualizar");
        Button excluir = new Button("Excluir");
        Button voltar = new Button("Voltar"); // novo botão

        TableView<Categoria> tabela = new TableView<>();

        TableColumn<Categoria, String> colNome = new TableColumn<>("Nome");
        colNome.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getNome()));

        TableColumn<Categoria, String> colDesc = new TableColumn<>("Descrição");
        colDesc.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getDescricao()));

        TableColumn<Categoria, String> colCor = new TableColumn<>("Cor");
        colCor.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getCor()));

        tabela.getColumns().addAll(colNome, colDesc, colCor);

        // Carregar dados do arquivo
        try {
            lista.addAll(repo.carregar());
        } catch (Exception e) {
            AlertaUtil.erro("Erro ao carregar categorias: " + e.getMessage());
        }
        tabela.setItems(lista);

        // Botão salvar
        salvar.setOnAction(e -> {
            try {
                Categoria c = new Categoria(nome.getText(), desc.getText(), cor.getText());
                lista.add(c);
                repo.salvar(new ArrayList<>(lista));
                AlertaUtil.sucesso("Categoria salva com sucesso!");
                limparCampos(nome, desc, cor);
            } catch (Exception ex) {
                AlertaUtil.erro("Erro ao salvar categoria: " + ex.getMessage());
            }
        });

        // Seleção na tabela
        tabela.setOnMouseClicked(e -> {
            Categoria c = tabela.getSelectionModel().getSelectedItem();
            if (c != null) {
                nome.setText(c.getNome());
                desc.setText(c.getDescricao());
                cor.setText(c.getCor());
            }
        });

        // Botão atualizar
        atualizar.setOnAction(e -> {
            try {
                Categoria c = tabela.getSelectionModel().getSelectedItem();
                if (c != null) {
                    c.setNome(nome.getText());
                    c.setDescricao(desc.getText());
                    c.setCor(cor.getText());

                    tabela.refresh();
                    repo.salvar(new ArrayList<>(lista));
                    AlertaUtil.sucesso("Categoria atualizada com sucesso!");
                    limparCampos(nome, desc, cor);
                } else {
                    AlertaUtil.info("Selecione uma categoria para atualizar.");
                }
            } catch (Exception ex) {
                AlertaUtil.erro("Erro ao atualizar categoria: " + ex.getMessage());
            }
        });

        // Botão excluir
        excluir.setOnAction(e -> {
            try {
                Categoria c = tabela.getSelectionModel().getSelectedItem();
                if (c != null) {
                    boolean confirmado = AlertaUtil.confirmar("Deseja realmente excluir?");
                    if (confirmado) {
                        lista.remove(c);
                        repo.salvar(new ArrayList<>(lista));
                        AlertaUtil.sucesso("Categoria excluída com sucesso!");
                        limparCampos(nome, desc, cor);
                    }
                } else {
                    AlertaUtil.info("Selecione uma categoria para excluir.");
                }
            } catch (Exception ex) {
                AlertaUtil.erro("Erro ao excluir categoria: " + ex.getMessage());
            }
        });

        // Botão voltar
        voltar.setOnAction(e -> {
            stage.close(); // fecha a tela atual
            new MenuView().start(new Stage()); // abre o menu principal
        });

        VBox root = new VBox(5,
                nome, desc, cor,
                salvar, atualizar, excluir, voltar,
                tabela
        );

        stage.setScene(new Scene(root, 500, 350));
        stage.setTitle("Categoria");
        stage.show();
    }

    // Método auxiliar para limpar os campos
    private void limparCampos(TextField nome, TextField desc, TextField cor) {
        nome.clear();
        desc.clear();
        cor.clear();
    }
}
