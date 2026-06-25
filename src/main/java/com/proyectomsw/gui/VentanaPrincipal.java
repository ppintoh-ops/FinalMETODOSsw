package com.proyectomsw.gui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class VentanaPrincipal extends Application {

    @Override
    public void start(Stage escenarioPrincipal) throws Exception {
        // 1. Cargamos el diseño desde la carpeta resources/fxml
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/VentanaPrincipal.fxml"));
        Parent raiz = loader.load();

        // 2. Creamos la escena
        Scene escena = new Scene(raiz, 800, 600);

        // 3. Mostramos la ventana
        escenarioPrincipal.setTitle("FormalModel Sim");
        escenarioPrincipal.setScene(escena);
        escenarioPrincipal.show();
    }
}