package com.escola.raiodesol.application;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Classe principal da aplicação JavaFX.
 * Inicializa a interface gráfica e configura a janela principal.
 *
 * <p>Responsabilidades:
 * <ul>
 *   <li>Carregar o layout FXML da interface.</li>
 *   <li>Aplicar estilos CSS.</li>
 *   <li>Exibir a janela principal maximizada.</li>
 * </ul>
 *
 * <p>Exemplo de uso:
 * <pre>
 *     public static void main(String[] args) {
 *         launch(args);
 *     }
 * </pre>
 *
 * @author Maria Eduarda
 * @version 1.0
 */
public class AppApplication extends Application {

    /**
     * Método chamado automaticamente pelo JavaFX para iniciar a aplicação.
     * Carrega o FXML, aplica o CSS e exibe a janela.
     *
     * @param primaryStage Stage principal da aplicação
     */
    @Override
    public void start(Stage primaryStage) {
        try {
            // Carrega o FXML principal da aplicação
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/SidebarView.fxml"));
            Parent root = loader.load();

            // Cria a cena e aplica CSS
            Scene scene = new Scene(root);
            scene.getStylesheets().add(getClass().getResource("/css/estilo.css").toExternalForm());

            // Configurações da janela
            primaryStage.setTitle("Gestão Escolar");
            primaryStage.setScene(scene);
            primaryStage.setMaximized(true); // abre maximizada
            primaryStage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Método main que inicializa a aplicação JavaFX.
     *
     * @param args argumentos de linha de comando (não utilizados)
     */
    public static void main(String[] args) {
        launch(args);
    }
}
