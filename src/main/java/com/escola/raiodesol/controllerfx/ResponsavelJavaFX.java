package com.escola.raiodesol.controllerfx;

import com.escola.raiodesol.controller.ResponsavelController;
import com.escola.raiodesol.model.Endereco;
import com.escola.raiodesol.model.Responsavel;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.Optional;

public class ResponsavelJavaFX {

    @FXML private TableView<Responsavel> tabelaResponsaveis;
    @FXML private TableColumn<Responsavel, String> colNome, colCpf, colTelefone;
    @FXML private TextField nomeAtualizarField, cpfAtualizarField, telefoneAtualizarField;
    @FXML private DatePicker nascimentoAtualizarPicker;
    @FXML private TextField enderecoRuaAtualizarField, enderecoBairroAtualizarField, enderecoCepAtualizarField, enderecoCidadeAtualizarField, enderecoEstadoAtualizarField;

    @FXML private TextField buscaListarField;
    @FXML private TableView<Responsavel> tabelaListarResponsaveis;
    @FXML private TableColumn<Responsavel, String> colNomeListar, colCpfListar, colTelefoneListar;
    @FXML private ScrollPane mostrarAtualizacao, mostrarListar;

    private final ResponsavelController manager = new ResponsavelController();
    private Responsavel responsavelAtual;

    @FXML
    public void initialize() {
        colNome.setCellValueFactory(cd -> new SimpleStringProperty(cd.getValue().getNome()));
        colCpf.setCellValueFactory(cd -> new SimpleStringProperty(String.valueOf(cd.getValue().getCpf())));
        colTelefone.setCellValueFactory(cd -> new SimpleStringProperty(String.valueOf(cd.getValue().getTelefone())));

        colNomeListar.setCellValueFactory(cd -> new SimpleStringProperty(cd.getValue().getNome()));
        colCpfListar.setCellValueFactory(cd -> new SimpleStringProperty(String.valueOf(cd.getValue().getCpf())));
        colTelefoneListar.setCellValueFactory(cd -> new SimpleStringProperty(String.valueOf(cd.getValue().getTelefone())));

        atualizarTabelas();

        tabelaResponsaveis.getSelectionModel().selectedItemProperty()
                .addListener((obs, oldSel, newSel) -> {
                    responsavelAtual = newSel;
                    preencherCamposAtualizacao();
                });
    }

    @FXML
    private void mostrarAtualizacao() {
        mostrarAtualizacao.setVisible(true);
        mostrarAtualizacao.setManaged(true);
        mostrarListar.setVisible(false);
        mostrarListar.setManaged(false);
    }

    @FXML
    private void mostrarListar() {
        mostrarAtualizacao.setVisible(false);
        mostrarAtualizacao.setManaged(false);
        mostrarListar.setVisible(true);
        mostrarListar.setManaged(true);
    }

    @FXML
    private void atualizarResponsavel() {
        if (responsavelAtual != null) {
            try {
                manager.atualizar(preencherResponsavelAtual());
                atualizarTabelas();
                showInfo("Responsável atualizado!");
                limparCamposAtualizacao();
            } catch (Exception e) {
                showError(e.getMessage());
            }
        }
    }

    @FXML
    private void deletarSelecionado() {
        if (responsavelAtual != null) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Deseja realmente excluir?", ButtonType.OK, ButtonType.CANCEL);
            Optional<ButtonType> result = alert.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                manager.deletar(responsavelAtual);
                atualizarTabelas();
                responsavelAtual = null;
                showInfo("Excluído com sucesso!");
            }
        }
    }

    @FXML
    private void buscarAction() {
        tabelaListarResponsaveis.setItems(FXCollections.observableArrayList(
                manager.buscarPorNome(buscaListarField.getText())
        ));
    }

    @FXML
    private void limparCamposAtualizacao() {
        nomeAtualizarField.clear(); cpfAtualizarField.clear(); telefoneAtualizarField.clear();
        nascimentoAtualizarPicker.setValue(null);
        enderecoRuaAtualizarField.clear(); enderecoBairroAtualizarField.clear(); enderecoCepAtualizarField.clear();
        enderecoCidadeAtualizarField.clear(); enderecoEstadoAtualizarField.clear();
    }

    @FXML
    private void limparCamposListagem() {
        buscaListarField.clear();
        atualizarTabelas();
    }

    private void atualizarTabelas() {
        tabelaResponsaveis.setItems(FXCollections.observableArrayList(manager.listarTodos()));
        tabelaListarResponsaveis.setItems(FXCollections.observableArrayList(manager.listarTodos()));
    }

    private Responsavel preencherResponsavelAtual() {
        responsavelAtual.setNome(nomeAtualizarField.getText().trim());
        responsavelAtual.setTelefone(Long.parseLong(telefoneAtualizarField.getText().trim()));
        responsavelAtual.setDataNascimento(nascimentoAtualizarPicker.getValue());
        responsavelAtual.setEndereco(new Endereco(
                enderecoRuaAtualizarField.getText().trim(),
                enderecoBairroAtualizarField.getText().trim(),
                Long.parseLong(enderecoCepAtualizarField.getText().trim()),
                enderecoCidadeAtualizarField.getText().trim(),
                enderecoEstadoAtualizarField.getText().trim()
        ));
        return responsavelAtual;
    }

    private void preencherCamposAtualizacao() {
        if (responsavelAtual != null) {
            nomeAtualizarField.setText(responsavelAtual.getNome());
            cpfAtualizarField.setText(String.valueOf(responsavelAtual.getCpf()));
            telefoneAtualizarField.setText(String.valueOf(responsavelAtual.getTelefone()));
            nascimentoAtualizarPicker.setValue(responsavelAtual.getDataNascimento());
            enderecoRuaAtualizarField.setText(responsavelAtual.getEndereco().getRua());
            enderecoBairroAtualizarField.setText(responsavelAtual.getEndereco().getBairro());
            enderecoCepAtualizarField.setText(String.valueOf(responsavelAtual.getEndereco().getCep()));
            enderecoCidadeAtualizarField.setText(responsavelAtual.getEndereco().getCidade());
            enderecoEstadoAtualizarField.setText(responsavelAtual.getEndereco().getEstado());
        }
    }

    private void showInfo(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, msg, ButtonType.OK);
        alert.showAndWait();
    }

    private void showError(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR, msg, ButtonType.OK);
        alert.showAndWait();
    }
}