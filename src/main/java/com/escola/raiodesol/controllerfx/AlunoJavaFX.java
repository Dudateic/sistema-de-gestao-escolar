package com.escola.raiodesol.controllerfx;

import com.escola.raiodesol.controller.AlunoController;
import com.escola.raiodesol.controller.ResponsavelController;
import com.escola.raiodesol.controller.TurmaController;
import com.escola.raiodesol.model.Aluno;
import com.escola.raiodesol.model.Endereco;
import com.escola.raiodesol.model.Professor;
import com.escola.raiodesol.model.Responsavel;
import com.escola.raiodesol.model.Turma;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class AlunoJavaFX {

    // ===================== Campos Responsável =====================
    @FXML private TextField nomeRespField, cpfRespField, telefoneRespField;
    @FXML private DatePicker nascimentoRespPicker;
    @FXML private TextField ruaField, bairroField, cidadeField, estadoField, cepField;

    // ===================== Campos Aluno (Cadastro) =====================
    @FXML private TextField nomeAlunoField, cpfAlunoField, naturalidadeAlunoField;
    @FXML private DatePicker nascimentoAlunoPicker;
    @FXML private ComboBox<String> turmaAlunoBox;
    @FXML private TextField ruaAlunoField, bairroAlunoField, cidadeAlunoField, estadoAlunoField, cepAlunoField;

    // ===================== Campos Aluno (Atualizar) =====================
    @FXML private TextField nomeField, cpfField, naturalidadeField;
    @FXML private DatePicker nascimentoPicker;
    @FXML private ComboBox<String> turmaComboBox;
    @FXML private TextField ruaAlunoFieldUp, bairroAlunoFieldUp, cidadeAlunoFieldUp, estadoAlunoFieldUp, cepAlunoFieldUp;

    // ===================== Tabelas =====================
    @FXML private TableView<Aluno> tabelaAlunos;
    @FXML private TableColumn<Aluno, String> colNome;
    @FXML private TableColumn<Aluno, Long> colCpf;
    @FXML private TableColumn<Aluno, LocalDate> colNascimento;
    @FXML private TableColumn<Aluno, String> colNaturalidade;
    @FXML private TableColumn<Aluno, String> colTurma;

    @FXML private TableView<Aluno> tabelaListarAlunos;
    @FXML private TableColumn<Aluno, String> colNomeAluno;
    @FXML private TableColumn<Aluno, Long> colCpfAluno;
    @FXML private TableColumn<Aluno, LocalDate> colNascimentoAluno;
    @FXML private TableColumn<Aluno, String> colNaturalidadeAluno;
    @FXML private TableColumn<Aluno, String> colTurmaAluno;

    @FXML private ComboBox<String> tipoResponsavelBox;
    @FXML private ComboBox<String> professorBox;
    @FXML private TextField buscaField;
    @FXML private ScrollPane mostrarCadastro, mostrarAtualizacao, mostrarListar;

    private final AlunoController alunoController = new AlunoController();
    private final ResponsavelController responsavelController = new ResponsavelController();
    private final TurmaController turmaController = new TurmaController();
    private final ObservableList<Aluno> lista = FXCollections.observableArrayList();
    private List<Professor> professores;

    @FXML
    public void initialize() {
        // Popula ComboBoxes de turmas
        List<String> turmas = turmaController.listarTurmas().stream().map(Turma::getSerie).toList();
        turmaAlunoBox.setItems(FXCollections.observableArrayList(turmas));
        turmaComboBox.setItems(FXCollections.observableArrayList(turmas));

        // Configura colunas da tabela de atualização
        colNome.setCellValueFactory(a -> new SimpleStringProperty(a.getValue().getNome()));
        colCpf.setCellValueFactory(a -> new SimpleLongProperty(a.getValue().getCpf()).asObject());
        colNascimento.setCellValueFactory(a -> new SimpleObjectProperty<>(a.getValue().getDataNascimento()));
        colNaturalidade.setCellValueFactory(a -> new SimpleStringProperty(a.getValue().getNaturalidade()));
        colTurma.setCellValueFactory(a -> new SimpleStringProperty(
                a.getValue().getTurmaAtual() != null ? a.getValue().getTurmaAtual().getSerie() : ""));

        tabelaAlunos.setItems(lista);

        // Configura colunas da tabela de listagem
        colNomeAluno.setCellValueFactory(a -> new SimpleStringProperty(a.getValue().getNome()));
        colCpfAluno.setCellValueFactory(a -> new SimpleLongProperty(a.getValue().getCpf()).asObject());
        colNascimentoAluno.setCellValueFactory(a -> new SimpleObjectProperty<>(a.getValue().getDataNascimento()));
        colNaturalidadeAluno.setCellValueFactory(a -> new SimpleStringProperty(a.getValue().getNaturalidade()));
        colTurmaAluno.setCellValueFactory(a -> new SimpleStringProperty(
                a.getValue().getTurmaAtual() != null ? a.getValue().getTurmaAtual().getSerie() : ""));
        tabelaListarAlunos.setItems(lista);

        // Formatação de datas
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        colNascimento.setCellFactory(column -> new TableCell<>() {
            @Override
            protected void updateItem(LocalDate item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "" : formatter.format(item));
            }
        });
        colNascimentoAluno.setCellFactory(column -> new TableCell<>() {
            @Override
            protected void updateItem(LocalDate item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "" : formatter.format(item));
            }
        });

        // Carrega lista de professores e popula ComboBox
        professores = alunoController.listarProfessores();
        professorBox.setItems(FXCollections.observableArrayList(
                professores.stream().map(Professor::getNome).toList()
        ));
        professorBox.setDisable(true);

        // Listener para preencher campos ao selecionar professor
        professorBox.setOnAction(event -> {
            String nomeSelecionado = professorBox.getValue();
            if (nomeSelecionado != null) preencherCamposProfessorSelecionado(nomeSelecionado);
        });

        // Listener para preencher campos de atualização ao selecionar aluno
        tabelaAlunos.getSelectionModel().selectedItemProperty()
                .addListener((obs, oldSel, newSel) -> preencherCamposAtualizacao(newSel));

        atualizarTabela();
    }

    // ===================== Métodos de Navegação =====================
    @FXML
    private void mostrarCadastro() {
        mostrarCadastro.setVisible(true); mostrarCadastro.setManaged(true);
        mostrarAtualizacao.setVisible(false); mostrarAtualizacao.setManaged(false);
        mostrarListar.setVisible(false); mostrarListar.setManaged(false);
    }

    @FXML
    private void mostrarAtualizacao() {
        mostrarCadastro.setVisible(false); mostrarCadastro.setManaged(false);
        mostrarAtualizacao.setVisible(true); mostrarAtualizacao.setManaged(true);
        mostrarListar.setVisible(false); mostrarListar.setManaged(false);
    }

    @FXML
    private void mostrarListar() {
        mostrarCadastro.setVisible(false); mostrarCadastro.setManaged(false);
        mostrarAtualizacao.setVisible(false); mostrarAtualizacao.setManaged(false);
        mostrarListar.setVisible(true); mostrarListar.setManaged(true);
    }

    // ===================== Cadastro =====================
    @FXML
    private void adicionarAlunoAction() {
        Aluno aluno = criarAlunoFromCampos();
        if (aluno != null) {
            // --- LOG NA HOME ---
            HomeJavaFX.registrarLog("Novo aluno matriculado: " + aluno.getNome());

            atualizarTabela();
            limparCampos();
            showAlert(Alert.AlertType.INFORMATION, "Sucesso", "Aluno cadastrado e vinculado!");
        }
    }

    private Aluno criarAlunoFromCampos() {
        try {
            // CPF e CEP do responsável
            long cpfResp = Long.parseLong(cpfRespField.getText().trim());
            long telefoneResp = Long.parseLong(telefoneRespField.getText().trim());
            long cepResp = Long.parseLong(cepField.getText().trim());

            // Cria responsável
            responsavelController.salvarResponsavel(
                    nomeRespField.getText().trim(),
                    cpfResp,
                    telefoneResp,
                    nascimentoRespPicker.getValue(),
                    ruaField.getText().trim(),
                    bairroField.getText().trim(),
                    cepResp,
                    cidadeField.getText().trim(),
                    estadoField.getText().trim()
            );

            Responsavel responsavel = responsavelController.buscarPorId(cpfResp);

            long cpfAluno = Long.parseLong(cpfAlunoField.getText().trim());
            long cepAluno = Long.parseLong(cepAlunoField.getText().trim());

            Aluno aluno = alunoController.criarAluno(
                    nomeAlunoField.getText().trim(),
                    nascimentoAlunoPicker.getValue(),
                    cpfAluno,
                    naturalidadeAlunoField.getText().trim(),
                    responsavel,
                    ruaAlunoField.getText().trim(),
                    bairroAlunoField.getText().trim(),
                    cepAluno,
                    cidadeAlunoField.getText().trim(),
                    estadoAlunoField.getText().trim(),
                    null
            );

            // Vincula ao professor se selecionado
            String tipoResp = tipoResponsavelBox.getValue();
            if ("Professor".equals(tipoResp) && professorBox.getValue() != null) {
                Professor prof = professores.stream()
                        .filter(p -> p.getNome().equals(professorBox.getValue()))
                        .findFirst().orElse(null);
                if (prof != null) alunoController.vincularAlunoProfessor(prof, aluno);
            }
            alunoController.vincularAlunoResponsavel(responsavel, aluno);

            return aluno;

        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Erro", "CPF ou CEP inválido.");
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR,"Erro", e.toString());
            return null;
        }
    }


    // ===================== Atualização =====================
    @FXML
    private void atualizarAlunoAction() {
        Aluno aluno = tabelaAlunos.getSelectionModel().getSelectedItem();
        if (aluno != null) {
            try {
                aluno.setNome(nomeField.getText());
                aluno.setCpf(Long.parseLong(cpfField.getText()));
                aluno.setDataNascimento(nascimentoPicker.getValue());
                aluno.setNaturalidade(naturalidadeField.getText());

                Endereco endereco = aluno.getEndereco();
                endereco.setRua(ruaAlunoFieldUp.getText());
                endereco.setBairro(bairroAlunoFieldUp.getText());
                endereco.setCep(Long.parseLong(cepAlunoFieldUp.getText()));
                endereco.setCidade(cidadeAlunoFieldUp.getText());
                endereco.setEstado(estadoAlunoFieldUp.getText());
                aluno.setEndereco(endereco);

                alunoController.atualizarAluno(aluno, aluno.getTurmaAtual() != null ? aluno.getTurmaAtual().getSerie() : null);

                // --- LOG NA HOME ---
                HomeJavaFX.registrarLog("Dados do aluno atualizados: " + aluno.getNome());

                atualizarTabela();
                limparCampos();
                showAlert(Alert.AlertType.INFORMATION, "Sucesso", "Aluno atualizado!");
            } catch (Exception e) {
                showAlert(Alert.AlertType.ERROR, "Erro", "Falha ao atualizar aluno: " + e.getMessage());
            }
        } else {
            showAlert(Alert.AlertType.WARNING, "Aviso", "Selecione um aluno para atualizar.");
        }
    }

    private void preencherCamposAtualizacao(Aluno aluno) {
        if (aluno != null) {
            nomeField.setText(aluno.getNome());
            cpfField.setText(String.valueOf(aluno.getCpf()));
            nascimentoPicker.setValue(aluno.getDataNascimento());
            naturalidadeField.setText(aluno.getNaturalidade());
            turmaComboBox.setValue(aluno.getTurmaAtual() != null ? aluno.getTurmaAtual().getSerie() : "");

            Endereco endereco = aluno.getEndereco();
            if (endereco != null) {
                ruaAlunoFieldUp.setText(endereco.getRua());
                bairroAlunoFieldUp.setText(endereco.getBairro());
                cepAlunoFieldUp.setText(String.valueOf(endereco.getCep()));
                cidadeAlunoFieldUp.setText(endereco.getCidade());
                estadoAlunoFieldUp.setText(endereco.getEstado());
            }
        } else {
            nomeField.clear();
            cpfField.clear();
            nascimentoPicker.setValue(null);
            naturalidadeField.clear();
            turmaComboBox.setValue(null);
            ruaAlunoFieldUp.clear();
            bairroAlunoFieldUp.clear();
            cepAlunoFieldUp.clear();
            cidadeAlunoFieldUp.clear();
            estadoAlunoFieldUp.clear();
        }
    }

    // ===================== Exclusão =====================
    @FXML
    private void deletarAluno() {
        Aluno selecionado = tabelaListarAlunos.getSelectionModel().getSelectedItem();
        if (selecionado != null) {
            Responsavel responsavel = responsavelController.buscarPorId(selecionado.getCpfResponsavel());
            alunoController.deletarAluno(selecionado.getCpf(), responsavel);

            // --- LOG NA HOME ---
            HomeJavaFX.registrarLog("Aluno excluído do sistema: " + selecionado.getNome());

            atualizarTabela();
            showAlert(Alert.AlertType.INFORMATION, "Sucesso", "Aluno excluído!");
        } else {
            showAlert(Alert.AlertType.WARNING, "Aviso", "Selecione um aluno para excluir.");
        }
    }

    // ===================== Busca =====================
    @FXML
    private void buscarAlunosAction() {
        lista.setAll(alunoController.buscarPorNome(buscaField.getText()));
    }

    @FXML
    private void limparBuscaAction() {
        buscaField.clear();
        atualizarTabela();
    }

    // ===================== Tipos de responsável =====================
    @FXML
    private void selecionarTipoResponsavel() {
        String tipo = tipoResponsavelBox.getValue();
        if ("Professor".equals(tipo)) {
            professorBox.setDisable(false);
            if (professorBox.getValue() != null) preencherCamposProfessorSelecionado(professorBox.getValue());
        } else {
            professorBox.setDisable(true);
            professorBox.getSelectionModel().clearSelection();
            limparCamposResponsavel();
        }
    }

    private void preencherCamposProfessorSelecionado(String nomeSelecionado) {
        for (Professor prof : professores) {
            if (prof.getNome().equals(nomeSelecionado)) {
                nomeRespField.setText(prof.getNome());
                cpfRespField.setText(String.valueOf(prof.getCpf()));
                telefoneRespField.setText(String.valueOf(prof.getTelefone()));
                nascimentoRespPicker.setValue(prof.getDataNascimento());
                ruaField.setText(prof.getEndereco().getRua());
                bairroField.setText(prof.getEndereco().getBairro());
                cepField.setText(String.valueOf(prof.getEndereco().getCep()));
                cidadeField.setText(prof.getEndereco().getCidade());
                estadoField.setText(prof.getEndereco().getEstado());

                nomeRespField.setEditable(false);
                cpfRespField.setEditable(false);
                telefoneRespField.setEditable(false);
                nascimentoRespPicker.setDisable(true);
                ruaField.setEditable(false);
                bairroField.setEditable(false);
                cidadeField.setEditable(false);
                estadoField.setEditable(false);
                cepField.setEditable(false);
                break;
            }
        }
    }

    // ===================== Limpeza de campos =====================
    @FXML
    private void limparCampos() {
        limparCamposResponsavel();
        limparCamposAluno();
    }

    @FXML
    private void limparCamposResponsavel() {
        nomeRespField.clear();
        cpfRespField.clear();
        telefoneRespField.clear();
        nascimentoRespPicker.setValue(null);
        ruaField.clear();
        bairroField.clear();
        cidadeField.clear();
        estadoField.clear();
        cepField.clear();
        tipoResponsavelBox.setValue(null);

        nomeRespField.setEditable(true);
        cpfRespField.setEditable(true);
        telefoneRespField.setEditable(true);
        nascimentoRespPicker.setDisable(false);
        ruaField.setEditable(true);
        bairroField.setEditable(true);
        cidadeField.setEditable(true);
        estadoField.setEditable(true);
        cepField.setEditable(true);
    }

    @FXML
    private void limparCamposAluno() {
        nomeAlunoField.clear();
        cpfAlunoField.clear();
        nascimentoAlunoPicker.setValue(null);
        naturalidadeAlunoField.clear();
        turmaAlunoBox.setValue(null);
        ruaAlunoField.clear();
        bairroAlunoField.clear();
        cepAlunoField.clear();
        cidadeAlunoField.clear();
        estadoAlunoField.clear();

        nomeField.clear();
        cpfField.clear();
        nascimentoPicker.setValue(null);
        naturalidadeField.clear();
        turmaComboBox.setValue(null);
        ruaAlunoFieldUp.clear();
        bairroAlunoFieldUp.clear();
        cepAlunoFieldUp.clear();
        cidadeAlunoFieldUp.clear();
        estadoAlunoFieldUp.clear();
    }

    // ===================== Util =====================
    private void atualizarTabela() {
        lista.setAll(alunoController.listarTodos());
    }

    private void showAlert(Alert.AlertType tipo, String titulo, String mensagem) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }
}