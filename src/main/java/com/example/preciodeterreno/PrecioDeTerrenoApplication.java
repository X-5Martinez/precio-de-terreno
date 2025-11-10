package com.example.preciodeterreno;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Optional;

public class PrecioDeTerrenoApplication extends Application {

    public static void main(String[] args) { launch(args); }

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(PrecioDeTerrenoApplication.class.getResource("VistaIngresoDeDatos.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 640, 480);
        stage.setTitle("Precio de terreno");
        stage.setOnCloseRequest( WindowEventevent -> {
            mostrarDialogoConfirm(stage);
        });
        stage.setScene(scene);
        stage.show();
    }

    public void mostrarDialogoConfirm(Stage stage){
        Alert alert = new Alert (Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmar cierre");
        alert.setHeaderText("¿Estas seguro de que deseas salir?");
        alert.setContentText("Elige tu respuesta.");
        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get()==ButtonType.OK)
            stage.close();//Platform.exit();

    }
}









