package com.example.projetointegrador.diario.view;

import javafx.beans.property.SimpleStringProperty;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Modality;
import javafx.stage.Stage;
import com.example.projetointegrador.diario.model.EntradaDiario;

import com.example.projetointegrador.diario.repository.EntradaDiarioRepository;
import com.example.projetointegrador.diario.util.AlertaUtil;
import com.example.projetointegrador.diario.util.DataUtil;


public class TelaEntradaDiario {

    private Stage stage;
    private Stage stageOwner;
    private Scene cena;

    public TelaEntradaDiario(Stage stageOwner) {
        this.stageOwner = stageOwner;
    }

    public void mostrar() {
        this.criarUI();
        this.stage.showAndWait();
    }

    private void criarUI() {
        this.stage = new Stage();
        this.stage.setTitle("Janela Diário");
        this.stage.initModality(Modality.APPLICATION_MODAL);
        this.stage.initOwner(this.stageOwner);

        Label labelMensagem = new Label("Este é seu diário pessoal");
        labelMensagem.setFont(new Font("Arial", 26));

        Label labelText = new Label("Como você está se sentindo hoje?");
        labelText.setFont(new Font("Arial", 18));

        Label lblTitulo = new Label("Título:");
        TextField txtTitulo = new TextField();

        Label lblTexto = new Label("Texto do diário:");
        TextArea txtTexto = new TextArea();

        Label lblData = new Label("Data:");
        DatePicker datePickerData = new DatePicker();
        DataUtil.configurarDatePicker(datePickerData);

        Label lblCategoria = new Label("Categoria:");
        ComboBox<String> comboCategoria = new ComboBox<>();
        comboCategoria.getItems().addAll("Pessoal", "Família", "Estudos", "Sentimentos", "Trabalho", "Férias"
        );

        Label resultado = new Label();

        TableView<EntradaDiario> tabela = new TableView<>();

        TableColumn<EntradaDiario, String> colTitulo = new TableColumn<>("Título");
        colTitulo.setCellValueFactory(dados ->
                new SimpleStringProperty(dados.getValue().getTitulo())
        );
        colTitulo.setSortable(false);

        TableColumn<EntradaDiario, String> colTexto = new TableColumn<>("Descrição");
        colTexto.setCellValueFactory(dados ->
                new SimpleStringProperty(dados.getValue().getTexto())
        );
        colTexto.setSortable(false);
        colTexto.setPrefWidth(250);

        TableColumn<EntradaDiario, String> colData = new TableColumn<>("Data");
        colData.setCellValueFactory(dados ->
                new SimpleStringProperty(DataUtil.formatar(dados.getValue().getData()))
        );
        colData.setSortable(false);

        TableColumn<EntradaDiario, String> colCategoria = new TableColumn<>("Categoria");
        colCategoria.setCellValueFactory(dados -> new SimpleStringProperty(dados.getValue().getCategoria())
        );
        colCategoria.setSortable(false);

        tabela.getColumns().addAll(colTitulo, colTexto, colData, colCategoria);
        tabela.setItems(javafx.collections.FXCollections.observableArrayList(
                EntradaDiarioRepository.listar()
        ));

        tabela.getSelectionModel().selectedItemProperty().addListener((obs, antigo, selecionado) -> {
            if (selecionado != null) {
                txtTitulo.setText(selecionado.getTitulo());txtTexto.setText(selecionado.getTexto());datePickerData.setValue(selecionado.getData());comboCategoria.setValue(selecionado.getCategoria());
            }
        });

        Button btnSalvar = new Button("Salvar");

        btnSalvar.setOnAction((event) -> {
            if (txtTitulo.getText().isBlank()) {
                AlertaUtil.erro("O título precisa ser preenchido.");
                return;
            }

            if (txtTexto.getText().isBlank()) {
                AlertaUtil.erro("O texto do diário precisa ser preenchido.");
                return;
            }

            if (datePickerData.getValue() == null) {
                AlertaUtil.erro("A data precisa ser preenchida.");
                return;
            }

            if (comboCategoria.getValue() == null) {
                AlertaUtil.erro("A categoria precisa ser selecionada.");
                return;
            }

            EntradaDiario entrada = new EntradaDiario(
                    txtTitulo.getText(), txtTexto.getText(), datePickerData.getValue(), comboCategoria.getValue()
            );

            EntradaDiarioRepository.adicionarEntrada(entrada);

            tabela.setItems(javafx.collections.FXCollections.observableArrayList(
                    EntradaDiarioRepository.lerLista()
            ));

            resultado.setText("Dados do diário salvos com sucesso!");
            System.out.println(entrada);
        });

        Button btnAtualizar = new Button("Atualizar");

        btnAtualizar.setOnAction((event) -> {
            int indiceSelecionado = tabela.getSelectionModel().getSelectedIndex();

            if (indiceSelecionado < 0) {
                AlertaUtil.erro("Digite novamente na tabela e clique em salvar para atualizar.");
                return;
            }

            if (txtTitulo.getText().isBlank()) {
                AlertaUtil.erro("O título precisa ser preenchido.");
                return;
            }

            if (txtTexto.getText().isBlank()) {
                AlertaUtil.erro("O texto do diário precisa ser preenchido.");
                return;
            }

            if (datePickerData.getValue() == null) {
                AlertaUtil.erro("A data precisa ser preenchida.");
                return;
            }

            if (comboCategoria.getValue() == null) {
                AlertaUtil.erro("A categoria precisa ser selecionada.");
                return;
            }

            EntradaDiario entradaAtualizada = new EntradaDiario(
                    txtTitulo.getText(), txtTexto.getText(), datePickerData.getValue(), comboCategoria.getValue()
            );

            EntradaDiarioRepository.atualizarEntrada(indiceSelecionado, entradaAtualizada);

            tabela.setItems(javafx.collections.FXCollections.observableArrayList(
                    EntradaDiarioRepository.lerLista()
            ));

            resultado.setText("Dados do diário atualizados com sucesso!");
            System.out.println(entradaAtualizada);
        });

        Button btnExcluir = new Button("Excluir");

        btnExcluir.setOnAction((event) -> {
            int indiceSelecionado = tabela.getSelectionModel().getSelectedIndex();

            if (indiceSelecionado < 0) {
                AlertaUtil.erro("Selecione uma linha da tabela para excluir.");
                return;
            }

            boolean confirmou = AlertaUtil.confirmar("Deseja excluir esse dado?");

            if (confirmou) {
                EntradaDiarioRepository.excluirEntrada(indiceSelecionado);

                tabela.setItems(javafx.collections.FXCollections.observableArrayList(
                        EntradaDiarioRepository.lerLista()
                ));

                resultado.setText("Dados do diário excluídos com sucesso!");
            }
        });

        Button btnFechar = new Button("Fechar Janela");
        btnFechar.setOnAction((event) -> this.stage.close());

        VBox layout = new VBox(10);
        layout.setStyle("-fx-padding: 20; -fx-alignment: center;");

        layout.getChildren().addAll(
                labelMensagem, labelText, lblTitulo, txtTitulo, lblTexto, txtTexto, lblData, datePickerData, lblCategoria, comboCategoria, btnSalvar, btnAtualizar, btnExcluir, resultado, tabela, btnFechar
        );

        this.cena = new Scene(layout, 800, 650);
        this.stage.setScene(this.cena);
    }
}