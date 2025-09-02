package com.escola.raiodesol.controllerfx;

import com.escola.raiodesol.controller.ProfessorController;
import com.escola.raiodesol.model.Professor;
import com.escola.raiodesol.model.Endereco;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.Optional;

public class ProfessorJavaFX {

    // ===================== Campos FXML =====================
    @FXML private TextField nomeField, cpfField, telefoneField, formacaoField;
    @FXML private DatePicker dataNascimentoPicker;
    @FXML private TextField enderecoRuaField, enderecoBairroField, enderecoCepField, enderecoCidadeField, enderecoEstadoField;

    @FXML private TableView<Professor> tabelaProfessores;
    @FXML private TableColumn<Professor, String> colNome;
    @FXML private TableColumn<Professor, String> colCpf;
    @FXML private TableColumn<Professor, String> colFormacao;

    @FXML private TextField nomeAtualizarField, cpfAtualizarField, telefoneAtualizarField, formacaoAtualizarField;
    @FXML private DatePicker nascimentoAtualizarPicker;
    @FXML private TextField enderecoRuaAtualizarField, enderecoBairroAtualizarField, enderecoCepAtualizarField, enderecoCidadeAtualizarField, enderecoEstadoAtualizarField;

    @FXML private TextField buscaListarField;
    @FXML private TableView<Professor> tabelaListarProfessores;
    @FXML private TableColumn<Professor, String> colNomeListar;
    @FXML private TableColumn<Professor, String> colCpfListar;
    @FXML private TableColumn<Professor, String> colFormacaoListar;
    @FXML private ScrollPane mostrarCadastro, mostrarAtualizacao, mostrarListar;

    private final ProfessorController professorController = new ProfessorController();
    private Professor professorAtual = null;

    @FXML
    public void initialize() {
        colNome.setCellValueFactory(cd -> new SimpleStringProperty(cd.getValue().getNome()));
        colCpf.setCellValueFactory(cd -> new SimpleStringProperty(String.valueOf(cd.getValue().getCpf())));
        colFormacao.setCellValueFactory(cd -> new SimpleStringProperty(cd.getValue().getFormacao()));

        colNomeListar.setCellValueFactory(cd -> new SimpleStringProperty(cd.getValue().getNome()));
        colCpfListar.setCellValueFactory(cd -> new SimpleStringProperty(String.valueOf(cd.getValue().getCpf())));
        colFormacaoListar.setCellValueFactory(cd -> new SimpleStringProperty(cd.getValue().getFormacao()));

        atualizarTabelas();

        // Seleção para atualização
        tabelaProfessores.getSelectionModel().selectedItemProperty()
                .addListener((obs, oldSel, newSel) -> {
                    professorAtual = newSel;
                    preencherCamposAtualizacao();
                });

        // Seleção para exclusão na listagem
        tabelaListarProfessores.getSelectionModel().selectedItemProperty()
                .addListener((obs, oldSel, newSel) -> {
                    professorAtual = newSel;
                });
    }

    @FXML
    private void mostrarCadastro() {
        mostrarCadastro.setVisible(true);mostrarCadastro.setManaged(true);
        mostrarAtualizacao.setVisible(false);mostrarAtualizacao.setManaged(false);
        mostrarListar.setVisible(false);mostrarListar.setManaged(false);
    }

    @FXML
    private void mostrarAtualizacao() {
        mostrarCadastro.setVisible(false);mostrarCadastro.setManaged(false);
        mostrarAtualizacao.setVisible(true);mostrarAtualizacao.setManaged(true);
        mostrarListar.setVisible(false);mostrarListar.setManaged(false);
    }

    @FXML
    private void mostrarListar() {
        mostrarCadastro.setVisible(false);mostrarCadastro.setManaged(false);
        mostrarAtualizacao.setVisible(false);mostrarAtualizacao.setManaged(false);
        mostrarListar.setVisible(true);mostrarListar.setManaged(true);
    }

    @FXML
    private void cadastrarProfessor() {
        Professor p = criarProfessorFromCampos();
        if (p != null) {
            try {
                professorController.criar(p);
                atualizarTabelas();
                showAlert(Alert.AlertType.INFORMATION, "Sucesso", "Professor cadastrado!");
                limparCamposCadastro();
            } catch (Exception e) {
                showAlert(Alert.AlertType.ERROR, "Erro", e.getMessage());
            }
        }
    }

    @FXML
    private void atualizarProfessor() {
        if (professorAtual != null) {
            try {
                professorController.atualizar(preencherProfessorAtual());
                atualizarTabelas(); // atualiza os itens
                tabelaProfessores.refresh(); // força atualização visual
                tabelaListarProfessores.refresh();
                showAlert(Alert.AlertType.INFORMATION, "Sucesso", "Professor atualizado!");
                limparCamposAtualizacao();
            } catch (Exception e) {
                showAlert(Alert.AlertType.ERROR, "Erro", e.getMessage());
            }
        }
    }

    @FXML
    private void deletarSelecionado() {
        if (professorAtual != null) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION,
                    "Deseja realmente excluir o professor " + professorAtual.getNome() + "?",
                    ButtonType.OK, ButtonType.CANCEL);

            Optional<ButtonType> result = alert.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                professorController.deletar(professorAtual);
                atualizarTabelas();
                professorAtual = null;
            }
        } else {
            showAlert(Alert.AlertType.WARNING, "Atenção", "Nenhum professor selecionado.");
        }
    }

    @FXML
    private void buscarProfessor() {
        tabelaListarProfessores.setItems(FXCollections.observableArrayList(
                professorController.buscarPorNome(buscaListarField.getText())
        ));
    }

    @FXML
    private Professor criarProfessorFromCampos() {
        try {
            Professor professor = professorController.salvarProfessor(
                    nomeField.getText().trim(),
                    Long.parseLong(cpfField.getText().trim()),
                    Long.parseLong(telefoneField.getText().trim()),
                    dataNascimentoPicker.getValue(),
                    enderecoRuaField.getText().trim(),
                    enderecoBairroField.getText().trim(),
                    Long.parseLong(enderecoCepField.getText().trim()),
                    enderecoCidadeField.getText().trim(),
                    enderecoEstadoField.getText().trim(),
                    formacaoField.getText().trim()
            );
        } catch (Exception e) {
            showAlert(Alert.AlertType.WARNING, "Erro", "Preencha todos os campos corretamente.");
            return null;
        }
        return null;
    }

    @FXML
    private Professor preencherProfessorAtual() {
        professorAtual.setNome(nomeAtualizarField.getText().trim());
        professorAtual.setCpf(Long.parseLong(cpfAtualizarField.getText().trim()));
        professorAtual.setTelefone(Long.parseLong(telefoneAtualizarField.getText().trim()));
        professorAtual.setDataNascimento(nascimentoAtualizarPicker.getValue());
        professorAtual.setFormacao(formacaoAtualizarField.getText().trim());

        // Atualiza endereço a partir dos campos de atualização
        professorAtual.setEndereco(new Endereco(
                enderecoRuaAtualizarField.getText().trim(),
                enderecoBairroAtualizarField.getText().trim(),
                Long.parseLong(enderecoCepAtualizarField.getText().trim()),
                enderecoCidadeAtualizarField.getText().trim(),
                enderecoEstadoAtualizarField.getText().trim()
        ));

        return professorAtual;
    }

    @FXML
    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML
    private void limparCamposCadastro() {
        nomeField.clear(); cpfField.clear(); telefoneField.clear(); formacaoField.clear();
        dataNascimentoPicker.setValue(null);
        enderecoRuaField.clear(); enderecoBairroField.clear(); enderecoCepField.clear();
        enderecoCidadeField.clear(); enderecoEstadoField.clear();
    }

    @FXML
    private void limparCamposAtualizacao() {
        nomeAtualizarField.clear();
        cpfAtualizarField.clear();
        telefoneAtualizarField.clear();
        formacaoAtualizarField.clear();
        nascimentoAtualizarPicker.setValue(null);

        enderecoRuaAtualizarField.clear();
        enderecoBairroAtualizarField.clear();
        enderecoCepAtualizarField.clear();
        enderecoCidadeAtualizarField.clear();
        enderecoEstadoAtualizarField.clear();

        buscaListarField.clear();
        professorAtual = null;
    }

    private void atualizarTabelas() {
        tabelaProfessores.setItems(FXCollections.observableArrayList(professorController.listarTodos()));
        tabelaListarProfessores.setItems(FXCollections.observableArrayList(professorController.listarTodos()));
    }

    private void preencherCamposAtualizacao() {
        if (professorAtual != null) {
            nomeAtualizarField.setText(professorAtual.getNome());
            cpfAtualizarField.setText(String.valueOf(professorAtual.getCpf()));
            telefoneAtualizarField.setText(String.valueOf(professorAtual.getTelefone()));
            nascimentoAtualizarPicker.setValue(professorAtual.getDataNascimento());
            formacaoAtualizarField.setText(professorAtual.getFormacao());

            enderecoRuaAtualizarField.setText(professorAtual.getEndereco().getRua());
            enderecoBairroAtualizarField.setText(professorAtual.getEndereco().getBairro());
            enderecoCepAtualizarField.setText(String.valueOf(professorAtual.getEndereco().getCep()));
            enderecoCidadeAtualizarField.setText(professorAtual.getEndereco().getCidade());
            enderecoEstadoAtualizarField.setText(professorAtual.getEndereco().getEstado());
        } else {
            nomeAtualizarField.clear();
            cpfAtualizarField.clear();
            telefoneAtualizarField.clear();
            formacaoAtualizarField.clear();
            nascimentoAtualizarPicker.setValue(null);
            enderecoRuaAtualizarField.clear();
            enderecoBairroAtualizarField.clear();
            enderecoCepAtualizarField.clear();
            enderecoCidadeAtualizarField.clear();
            enderecoEstadoAtualizarField.clear();
        }
    }
}
