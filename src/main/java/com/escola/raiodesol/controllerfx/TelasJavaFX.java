package com.escola.raiodesol.controllerfx;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import java.io.IOException;

public class TelasJavaFX {

    @FXML private StackPane conteudoPane;

    @FXML private Button btnAlunos;
    @FXML private Button btnTurmas;
    @FXML private Button btnProfessores;
    @FXML private Button btnResponsaveis;
    @FXML private Button btnHome;
    @FXML private Button btnSair;

    @FXML
    public void initialize() {
        // Navegação do menu lateral
        btnAlunos.setOnAction(e -> carregarTela("/view/AlunoView.fxml"));
        btnTurmas.setOnAction(e -> carregarTela("/view/TurmaView.fxml"));
        btnProfessores.setOnAction(e -> carregarTela("/view/ProfessorView.fxml"));
        btnResponsaveis.setOnAction(e -> carregarTela("/view/ResponsavelView.fxml"));
        btnHome.setOnAction(e -> carregarTela("/view/HomeView.fxml"));
        btnSair.setOnAction(e -> javafx.application.Platform.exit());
        // Carrega home automaticamente
        carregarTela("/view/HomeView.fxml");
    }

    private void carregarTela(String caminhoFxml) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(caminhoFxml));
            Node tela = loader.load();
            conteudoPane.getChildren().setAll(tela);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
