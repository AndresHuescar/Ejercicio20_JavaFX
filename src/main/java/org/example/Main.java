package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        // Etiqueta principal de la ventana
        Label titulo = new Label("Ventana principal");

        // Botón que mostrará el diálogo de alerta
        Button botonAlerta = new Button("Mostrar alerta");

        // Evento que se ejecuta al pulsar el botón
        botonAlerta.setOnAction(event -> {

            // Creo un diálogo de alerta de tipo información
            Alert alerta = new Alert(Alert.AlertType.INFORMATION);

            // Configuro el título de la ventana de alerta
            alerta.setTitle("Alerta");

            // Configuro el encabezado de la alerta
            alerta.setHeaderText("Mensaje de información");

            // Configuro el contenido principal de la alerta
            alerta.setContentText("Has pulsado el botón y se ha mostrado esta alerta.");

            // Muestro la alerta y espero a que el usuario la cierre
            alerta.showAndWait();
        });

        // VBox organiza los elementos en vertical
        VBox root = new VBox(15);
        root.getChildren().addAll(titulo, botonAlerta);

        // Estilo para centrar los elementos y añadir margen interior
        root.setStyle("-fx-alignment: center; -fx-padding: 20;");

        // Creo la escena principal
        Scene scene = new Scene(root, 450, 250);

        // Configuro y muestro la ventana principal
        stage.setTitle("Ejercicio 20 - JavaFX");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}