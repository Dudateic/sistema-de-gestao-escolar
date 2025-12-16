package com.escola.raiodesol.controllerfx;

import com.escola.raiodesol.controller.AlunoController;
import com.escola.raiodesol.controller.ProfessorController;
import com.escola.raiodesol.controller.TurmaController;
import com.escola.raiodesol.model.Aluno;
import com.escola.raiodesol.model.Professor;
import com.escola.raiodesol.model.Turma;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.StackPane;

import java.util.List;
import java.util.stream.Collectors;

public class TurmaJavaFX {

    @FXML private TableView<Turma> tabelaTurmasAtualizacao;
    @FXML private TableColumn<Turma, String> colSerieAtualizacao;
    @FXML private TableColumn<Turma, String> colAnoAtualizacao;
    @FXML private TableColumn<Turma, String> colProfessorAtualizacao;
    @FXML private TableColumn<Turma, Number> colAlunosAtualizacao;

    @FXML private TableView<Turma> tabelaListarTurmas;
    @FXML private TableColumn<Turma, String> colSerieListar;
    @FXML private TableColumn<Turma, String> colAnoListar;
    @FXML private TableColumn<Turma, String> colProfessorListar;
    @FXML private TableColumn<Turma, Number> colAlunosListar;

    @FXML private TextField serieField;
    @FXML private TextField anoField;
    @FXML private ComboBox<Professor> professorComboBox;
    @FXML private ComboBox<Aluno> alunosDisponiveisBox;
    @FXML private ListView<Aluno> listaAlunosSelecionados;

    @FXML private TextField serieAtualizarField;
    @FXML private TextField anoAtualizarField;
    @FXML private ComboBox<Professor> professorAtualizarComboBox;
    @FXML private ComboBox<Aluno> alunosDisponiveisAtualizacaoBox;
    @FXML private ListView<Aluno> listaAlunosAtualizacao;

    @FXML private TextField buscaListarField;

    @FXML private StackPane conteudoArea;
    @FXML private ScrollPane mostrarCadastro;
    @FXML private ScrollPane mostrarAtualizacao;
    @FXML private ScrollPane mostrarListar;

    private final TurmaController turmaController = new TurmaController();
    private final ProfessorController professorController = new ProfessorController();
    private final AlunoController alunoController = new AlunoController();
    private String chaveAntigaTurma;

    @FXML
    public void initialize() {
        configurarTabela();
        configurarComboBoxes();
        atualizarTabela();
        configurarSelecaoTabelaAtualizacao();
    }

    private void configurarTabela() {
        colSerieAtualizacao.setCellValueFactory(cd -> new SimpleStringProperty(cd.getValue().getSerie()));
        colAnoAtualizacao.setCellValueFactory(cd -> new SimpleStringProperty(String.valueOf(cd.getValue().getAnoLetivo())));
        colProfessorAtualizacao.setCellValueFactory(cd -> new SimpleStringProperty(cd.getValue().getProfessorRegente() != null ? cd.getValue().getProfessorRegente().getNome() : ""));
        colAlunosAtualizacao.setCellValueFactory(cd -> new SimpleIntegerProperty(cd.getValue().getAlunos().size()));

        colSerieListar.setCellValueFactory(cd -> new SimpleStringProperty(cd.getValue().getSerie()));
        colAnoListar.setCellValueFactory(cd -> new SimpleStringProperty(String.valueOf(cd.getValue().getAnoLetivo())));
        colProfessorListar.setCellValueFactory(cd -> new SimpleStringProperty(cd.getValue().getProfessorRegente() != null ? cd.getValue().getProfessorRegente().getNome() : ""));
        colAlunosListar.setCellValueFactory(cd -> new SimpleIntegerProperty(cd.getValue().getAlunos().size()));
    }

    private void configurarComboBoxes() {
        professorComboBox.setItems(FXCollections.observableArrayList(professorController.listarTodos()));
        professorAtualizarComboBox.setItems(FXCollections.observableArrayList(professorController.listarTodos()));
        alunosDisponiveisBox.setItems(FXCollections.observableArrayList(alunoController.listarTodos()));
        alunosDisponiveisAtualizacaoBox.setItems(FXCollections.observableArrayList(alunoController.listarTodos()));

        configurarComboBoxProfessor(professorComboBox);
        configurarComboBoxProfessor(professorAtualizarComboBox);
        configurarComboBoxAluno(alunosDisponiveisBox);
        configurarComboBoxAluno(alunosDisponiveisAtualizacaoBox);
        configurarListViewAluno(listaAlunosSelecionados);
        configurarListViewAluno(listaAlunosAtualizacao);
    }

    private void configurarComboBoxProfessor(ComboBox<Professor> comboBox) {
        comboBox.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(Professor item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.getNome());
            }
        });
        comboBox.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(Professor item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.getNome());
            }
        });
    }

    private void configurarComboBoxAluno(ComboBox<Aluno> comboBox) {
        comboBox.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(Aluno item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.getNome());
            }
        });
        comboBox.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(Aluno item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.getNome());
            }
        });
    }

    private void configurarListViewAluno(ListView<Aluno> listView) {
        listView.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(Aluno item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.getNome());
            }
        });
    }

    private void atualizarTabela() {
        tabelaTurmasAtualizacao.setItems(FXCollections.observableArrayList(turmaController.listarTurmas()));
        tabelaListarTurmas.setItems(FXCollections.observableArrayList(turmaController.listarTurmas()));
    }

    private void configurarSelecaoTabelaAtualizacao() {
        tabelaTurmasAtualizacao.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, novaSel) -> {
            if (novaSel != null) {
                chaveAntigaTurma = novaSel.getSerie() + novaSel.getAnoLetivo();
                serieAtualizarField.setText(novaSel.getSerie());
                anoAtualizarField.setText(String.valueOf(novaSel.getAnoLetivo()));
                professorAtualizarComboBox.setValue(novaSel.getProfessorRegente());
                listaAlunosAtualizacao.setItems(FXCollections.observableArrayList(novaSel.getAlunos()));

                List<Aluno> disponiveis = alunoController.listarTodos().stream()
                        .filter(a -> !novaSel.getAlunos().contains(a))
                        .filter(a -> !turmaController.alunoEmOutraTurma(a, novaSel))
                        .collect(Collectors.toList());
                alunosDisponiveisAtualizacaoBox.setItems(FXCollections.observableArrayList(disponiveis));
            }
        });
    }

    // =================== Ações UI ===================
    @FXML public void mostrarCadastro() {
        mostrarCadastro.setVisible(true); mostrarCadastro.setManaged(true);
        mostrarAtualizacao.setVisible(false); mostrarAtualizacao.setManaged(false);
        mostrarListar.setVisible(false); mostrarListar.setManaged(false);
    }

    @FXML public void mostrarAtualizacao() {
        mostrarCadastro.setVisible(false); mostrarCadastro.setManaged(false);
        mostrarAtualizacao.setVisible(true); mostrarAtualizacao.setManaged(true);
        mostrarListar.setVisible(false); mostrarListar.setManaged(false);
    }

    @FXML public void mostrarListar() {
        mostrarCadastro.setVisible(false); mostrarCadastro.setManaged(false);
        mostrarAtualizacao.setVisible(false); mostrarAtualizacao.setManaged(false);
        mostrarListar.setVisible(true); mostrarListar.setManaged(true);
        atualizarTabela();
    }

    @FXML
    public void onAdicionarAluno() {
        Aluno selecionado = alunosDisponiveisBox.getValue();
        if (selecionado != null && !listaAlunosSelecionados.getItems().contains(selecionado)) {
            listaAlunosSelecionados.getItems().add(selecionado);
        }
    }

    @FXML
    public void onRemoverAluno() {
        Aluno selecionado = listaAlunosSelecionados.getSelectionModel().getSelectedItem();
        if (selecionado != null) {
            listaAlunosSelecionados.getItems().remove(selecionado);
        }
    }

    @FXML
    public void onSalvar() {
        if (serieField.getText().isEmpty() || anoField.getText().isEmpty() || professorComboBox.getValue() == null) {
            mostrarErro("Preencha todos os campos obrigatórios!");
            return;
        }

        int ano;
        try {
            ano = Integer.parseInt(anoField.getText());
        } catch (NumberFormatException e) {
            mostrarErro("Ano inválido!");
            return;
        }

        Turma turma = new Turma(serieField.getText(), ano, professorComboBox.getValue());
        turma.getAlunos().addAll(listaAlunosSelecionados.getItems());

        String resultado = turmaController.salvarTurma(turma, null);
        if (resultado.isEmpty()) {
            // --- LOG NA HOME ---
            HomeJavaFX.registrarLog("Nova turma criada: " + turma.getSerie());

            mostrarErro("Turma salva com sucesso!");
            atualizarTabela();
            onLimpar();
        } else {
            mostrarErro(resultado); // mostra a mensagem de erro retornada pelo controller/service
        }
    }

    @FXML
    public void onLimpar() {
        serieField.clear();
        anoField.clear();
        professorComboBox.setValue(null);
        alunosDisponiveisBox.setValue(null);
        listaAlunosSelecionados.getItems().clear();
    }

    @FXML
    public void onAdicionarAlunoAtualizacao() {
        Aluno selecionado = alunosDisponiveisAtualizacaoBox.getValue();
        if(selecionado != null && !listaAlunosAtualizacao.getItems().contains(selecionado)) {
            listaAlunosAtualizacao.getItems().add(selecionado);
            alunosDisponiveisAtualizacaoBox.getItems().remove(selecionado);
        }
    }

    @FXML
    public void removerAlunoAtualizacao() {
        Aluno selecionado = listaAlunosAtualizacao.getSelectionModel().getSelectedItem();
        if(selecionado != null) {
            listaAlunosAtualizacao.getItems().remove(selecionado);
            alunosDisponiveisAtualizacaoBox.getItems().add(selecionado);
        }
    }

    @FXML
    public void atualizarTurma() {
        Turma turmaSelecionada = tabelaTurmasAtualizacao.getSelectionModel().getSelectedItem();
        if(turmaSelecionada != null) {
            if (serieAtualizarField.getText().isEmpty() || anoAtualizarField.getText().isEmpty() || professorAtualizarComboBox.getValue() == null) {
                mostrarErro("Preencha todos os campos obrigatórios!");
                return;
            }

            int ano;
            try {
                ano = Integer.parseInt(anoAtualizarField.getText());
            } catch (NumberFormatException e) {
                mostrarErro("Ano inválido!");
                return;
            }

            turmaSelecionada.setSerie(serieAtualizarField.getText());
            turmaSelecionada.setAnoLetivo(ano);
            turmaSelecionada.setProfessorRegente(professorAtualizarComboBox.getValue());
            turmaSelecionada.getAlunos().clear();
            for (Aluno a : listaAlunosAtualizacao.getItems()) {
                turmaSelecionada.getAlunos().add(a);
                a.setTurmaAtual(turmaSelecionada);
            }

            String resultado = turmaController.salvarTurma(turmaSelecionada, chaveAntigaTurma);
            if (resultado.isEmpty()) {
                // --- LOG NA HOME ---
                HomeJavaFX.registrarLog("Turma atualizada: " + turmaSelecionada.getSerie());

                mostrarErro("Turma atualizada com sucesso!");
                atualizarTabela();
            } else {
                mostrarErro(resultado);
            }
        }
    }

    @FXML
    public void limparCamposAtualizacao() {
        serieAtualizarField.clear();
        anoAtualizarField.clear();
        professorAtualizarComboBox.setValue(null);
        alunosDisponiveisAtualizacaoBox.setValue(null);
        listaAlunosAtualizacao.getItems().clear();
    }

    @FXML
    public void onBuscar() {
        String filtro = buscaListarField.getText();
        List<Turma> resultado = turmaController.listarTurmas().stream()
                .filter(t -> t.getSerie().contains(filtro) || String.valueOf(t.getAnoLetivo()).contains(filtro))
                .collect(Collectors.toList());
        tabelaListarTurmas.setItems(FXCollections.observableArrayList(resultado));
    }

    @FXML
    public void onExcluirTurma() {
        Turma selecionada = tabelaListarTurmas.getSelectionModel().getSelectedItem();
        if(selecionada != null) {
            turmaController.removerTurma(selecionada);

            // --- LOG NA HOME ---
            HomeJavaFX.registrarLog("Turma excluída: " + selecionada.getSerie());

            mostrarErro("Turma excluída com sucesso!");
            atualizarTabela();
        }
    }

    private void mostrarErro(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, msg, ButtonType.OK);
        alert.showAndWait();
    }
}