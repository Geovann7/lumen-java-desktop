package com.example.projetointegrador.Metas.view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import com.example.projetointegrador.Metas.model.Meta;
import com.example.projetointegrador.Metas.repository.MetaRepository;
import com.example.projetointegrador.Metas.Util.AlertaUtil;

import java.util.ArrayList;

public class MetaView {

    private MetaRepository repo = new MetaRepository();
    private ObservableList<Meta> lista = FXCollections.observableArrayList();

    public void start(Stage stage) {

        TextField titulo = new TextField();
        titulo.setPromptText("Título");

        TextField desc = new TextField();
        desc.setPromptText("Descrição");

        TextField prazo = new TextField();
        prazo.setPromptText("dd/MM/yyyy");

        TextField progresso = new TextField();
        progresso.setPromptText("0 a 100");

        Button salvar = new Button("Salvar");
        Button atualizar = new Button("Atualizar");
        Button excluir = new Button("Excluir");
        Button voltar = new Button("Voltar"); // novo botão

        TableView<Meta> tabela = new TableView<>();

        TableColumn<Meta, String> colTitulo = new TableColumn<>("Título");
        colTitulo.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getTitulo()));

        TableColumn<Meta, String> colPrazo = new TableColumn<>("Prazo");
        colPrazo.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getPrazo()));

        TableColumn<Meta, String> colProg = new TableColumn<>("Progresso");
        colProg.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(
                        String.valueOf(d.getValue().getProgresso())));

        tabela.getColumns().addAll(colTitulo, colPrazo, colProg);

        try {
            lista.addAll(repo.carregar());
        } catch (Exception e) {
            AlertaUtil.erro("Erro ao carregar metas: " + e.getMessage());
        }
        tabela.setItems(lista);

        // SALVAR
        salvar.setOnAction(e -> {
            try {
                if (!progresso.getText().matches("\\d+")) {
                    throw new NumberFormatException();
                }

                Meta m = new Meta(
                        titulo.getText(),
                        desc.getText(),
                        prazo.getText(),
                        Integer.parseInt(progresso.getText())
                );

                lista.add(m);
                repo.salvar(new ArrayList<>(lista));
                AlertaUtil.sucesso("Meta salva com sucesso!");
                limpar(titulo, desc, prazo, progresso);

            } catch (Exception ex) {
                AlertaUtil.erro("Preencha corretamente os campos!");
            }
        });

        // SELEÇÃO
        tabela.setOnMouseClicked(e -> {
            Meta m = tabela.getSelectionModel().getSelectedItem();
            if (m != null) {
                titulo.setText(m.getTitulo());
                desc.setText(m.getDescricao());
                prazo.setText(m.getPrazo());
                progresso.setText(String.valueOf(m.getProgresso()));
            }
        });

        // UPDATE
        atualizar.setOnAction(e -> {
            try {
                Meta m = tabela.getSelectionModel().getSelectedItem();

                if (m == null) {
                    AlertaUtil.info("Selecione uma meta para atualizar.");
                    return;
                }

                if (!progresso.getText().matches("\\d+")) {
                    throw new NumberFormatException();
                }

                m.setTitulo(titulo.getText());
                m.setDescricao(desc.getText());
                m.setPrazo(prazo.getText());
                m.setProgresso(Integer.parseInt(progresso.getText()));

                tabela.refresh();
                repo.salvar(new ArrayList<>(lista));
                AlertaUtil.sucesso("Meta atualizada com sucesso!");
                limpar(titulo, desc, prazo, progresso);

            } catch (Exception ex) {
                AlertaUtil.erro("Selecione uma meta e preencha corretamente!");
            }
        });

        // DELETE
        excluir.setOnAction(e -> {
            try {
                Meta m = tabela.getSelectionModel().getSelectedItem();

                if (m != null) {
                    boolean confirmado = AlertaUtil.confirmar("Deseja realmente excluir?");
                    if (confirmado) {
                        lista.remove(m);
                        repo.salvar(new ArrayList<>(lista));
                        AlertaUtil.sucesso("Meta excluída com sucesso!");
                        limpar(titulo, desc, prazo, progresso);
                    }
                } else {
                    AlertaUtil.info("Selecione uma meta para excluir!");
                }
            } catch (Exception ex) {
                AlertaUtil.erro("Erro ao excluir meta: " + ex.getMessage());
            }
        });

        // VOLTAR
        voltar.setOnAction(e -> {
            stage.close(); // fecha a tela atual
            new MenuView().start(new Stage()); // abre o menu principal
        });

        VBox root = new VBox(5,
                titulo, desc, prazo, progresso,
                salvar, atualizar, excluir, voltar,
                tabela
        );

        stage.setScene(new Scene(root, 500, 350));
        stage.setTitle("Meta");
        stage.show();
    }

    private void limpar(TextField... campos) {
        for (TextField c : campos) {
            c.clear();
        }
    }
}
