package com.escola.raiodesol.Appication;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class HelloApplicationTest {

    @Test
    void fxmlPrincipal_deveCarregarCorretamente() throws Exception {
        // Testa se o FXML principal é carregado corretamente
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/SidebarView.fxml"));
        Parent root = loader.load();
        assertNotNull(root, "O FXML principal deve ser carregado corretamente");
    }
}
