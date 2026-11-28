package com.example.projetointegrador.diario.view;
import com.example.projetointegrador.diario.util.DataUtil;
import com.example.projetointegrador.diario.util.AlertaUtil;
import com.example.projetointegrador.diario.model.RegistroHumor;
import com.example.projetointegrador.diario.repository.RegistroHumorRepository;
import javafx.beans.property.SimpleStringProperty;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Modality;
import javafx.stage.Stage;


public class TelaRegistroHumor {

    private Stage stage;
    private Stage stageOwner;
    private Scene cena;

    public TelaRegistroHumor(Stage stageOwner) {
        this.stageOwner = stageOwner;
    }

    public void mostrar() {
        this.criarUI();
        this.stage.showAndWait();
    }

    private void criarUI() {
        this.stage = new Stage();
        this.stage.setTitle("Janela Registro de Humor");
        this.stage.initModality(Modality.APPLICATION_MODAL);
        this.stage.initOwner(this.stageOwner);

        Label labelMensagem = new Label("Este é seu Registro de Humor");
        labelMensagem.setFont(new Font("Arial", 26));

        Label labelText = new Label("Como está seu humor hoje?");
        labelText.setFont(new Font("Arial", 18));

        Label lblData = new Label("Data:");
        DatePicker datePickerData = new DatePicker();
        DataUtil.configurarDatePicker(datePickerData);

        Label lblHumor = new Label("Humor:");
        ComboBox<String> comboHumor = new ComboBox<>();
        comboHumor.getItems().addAll("Muito bem", "Bem", "Normal", "Neutro", "Mal", "Muito Mal"
        );

        Label lblIntensidade = new Label("Intensidade:");
        Spinner<Integer> spinnerIntensidade = new Spinner<>(1, 5, 3);

        Label lblObservacao = new Label("Observação:");
        TextArea txtObservacao = new TextArea();

        Label resultado = new Label();

        TableView<RegistroHumor> tabela = new TableView<>();

        TableColumn<RegistroHumor, String> colData = new TableColumn<>("Data");
        colData.setCellValueFactory(dados ->
                new SimpleStringProperty(DataUtil.formatar(dados.getValue().getData()))
        );
        colData.setSortable(false);

        TableColumn<RegistroHumor, String> colHumor = new TableColumn<>("Humor");
        colHumor.setCellValueFactory(dados ->
                new SimpleStringProperty(dados.getValue().getHumor())
        );
        colHumor.setSortable(false);

        TableColumn<RegistroHumor, String> colIntensidade = new TableColumn<>("Intensidade");
        colIntensidade.setCellValueFactory(dados ->
                new SimpleStringProperty(String.valueOf(dados.getValue().getIntensidade()))
        );
        colIntensidade.setSortable(false);

        TableColumn<RegistroHumor, String> colObservacao = new TableColumn<>("Observação");
        colObservacao.setCellValueFactory(dados ->
                new SimpleStringProperty(dados.getValue().getObservacao())
        );
        colObservacao.setSortable(false);

        tabela.getColumns().addAll(colData, colHumor, colIntensidade, colObservacao);

        tabela.setItems(javafx.collections.FXCollections.observableArrayList(
                RegistroHumorRepository.listar()
        ));

        tabela.getSelectionModel().selectedItemProperty().addListener((obs, antigo, selecionado) -> {
            if (selecionado != null) {
                datePickerData.setValue(selecionado.getData());
                comboHumor.setValue(selecionado.getHumor());
                spinnerIntensidade.getValueFactory().setValue(selecionado.getIntensidade());
                txtObservacao.setText(selecionado.getObservacao());
            }
        });

        Button btnSalvar = new Button("Salvar");

        btnSalvar.setOnAction((event) -> {
            if (datePickerData.getValue() == null) {
                AlertaUtil.erro("A data precisa ser preenchida.");
                return;
            }

            if (comboHumor.getValue() == null) {
                AlertaUtil.erro("O humor precisa ser selecionado.");
                return;
            }

            if (spinnerIntensidade.getValue() == null) {
                AlertaUtil.erro("A intensidade precisa ser preenchida.");
                return;
            }

            RegistroHumor registro = new RegistroHumor(
                    datePickerData.getValue(),
                    comboHumor.getValue(),
                    txtObservacao.getText(),
                    spinnerIntensidade.getValue()
            );

            RegistroHumorRepository.adicionarRegistro(registro);

            tabela.setItems(javafx.collections.FXCollections.observableArrayList(
                    RegistroHumorRepository.lerLista()
            ));

            resultado.setText("Dados do humor salvos com sucesso!");
            System.out.println(registro);
        });

        Button btnAtualizar = new Button("Atualizar");

        btnAtualizar.setOnAction((event) -> {
            int indiceSelecionado = tabela.getSelectionModel().getSelectedIndex();

            if (indiceSelecionado < 0) {
                AlertaUtil.erro("Digite novamente o dado dentro tabela para atualizar.");
                return;
            }

            if (datePickerData.getValue() == null) {
                AlertaUtil.erro("A data precisa ser preenchida.");
                return;
            }

            if (comboHumor.getValue() == null) {
                AlertaUtil.erro("O humor precisa ser selecionado.");
                return;
            }

            if (spinnerIntensidade.getValue() == null) {
                AlertaUtil.erro("A intensidade precisa ser preenchida.");
                return;
            }

            RegistroHumor registroAtualizado = new RegistroHumor(
                    datePickerData.getValue(),
                    comboHumor.getValue(),
                    txtObservacao.getText(),
                    spinnerIntensidade.getValue()
            );

            RegistroHumorRepository.atualizarRegistro(indiceSelecionado, registroAtualizado);

            tabela.setItems(javafx.collections.FXCollections.observableArrayList(
                    RegistroHumorRepository.lerLista()
            ));

            resultado.setText("Dados do humor atualizados com sucesso!");
            System.out.println(registroAtualizado);
        });

        Button btnExcluir = new Button("Excluir");

        btnExcluir.setOnAction((event) -> {
            int indiceSelecionado = tabela.getSelectionModel().getSelectedIndex();

            if (indiceSelecionado < 0) {
                AlertaUtil.erro("Selecione um dado da tabela para excluir.");
                return;
            }

            boolean confirmou = AlertaUtil.confirmar("Deseja excluir esse dado?");

            if (confirmou) {
                RegistroHumorRepository.excluirRegistro(indiceSelecionado);

                tabela.setItems(javafx.collections.FXCollections.observableArrayList(
                        RegistroHumorRepository.lerLista()
                ));

                resultado.setText("Dados do humor excluídos com sucesso!");
            }
        });

        Button btnFechar = new Button("Fechar Janela");
        btnFechar.setOnAction((event) -> this.stage.close());

        VBox layout = new VBox(10);
        layout.setStyle("-fx-padding: 20; -fx-alignment: center;");

        layout.getChildren().addAll(labelMensagem, labelText, lblData, datePickerData, lblHumor, comboHumor, lblIntensidade, spinnerIntensidade, lblObservacao, txtObservacao, btnSalvar, btnAtualizar, btnExcluir, resultado, tabela, btnFechar
        );

        this.cena = new Scene(layout, 800, 650);
        this.stage.setScene(this.cena);
    }
}