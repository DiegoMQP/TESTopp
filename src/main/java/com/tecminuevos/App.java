package com.tecminuevos;

import com.tecminuevos.vista.VentanaPrincipal;
import javafx.application.Application;
import javafx.stage.Stage;

/**
 * Clase principal de la aplicación TecmiNuevos.
 * Punto de entrada de la aplicación JavaFX.
 */
public class App extends Application {
    
    @Override
    public void start(Stage stage) {
        VentanaPrincipal ventana = new VentanaPrincipal(stage);
        ventana.mostrar();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
