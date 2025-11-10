package com.example.preciodeterreno;

import javafx.event.ActionEvent;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;

import java.util.Optional;

public class ControladorIngresoDeDatos {

    public Button BtnCalcular;
    public Button BtnSalir;
    public TextField txtFldAncho;
    public TextField txtFldLargo;
    public TextField txtFldPrecioPorMetro;


    public void BtnSalirOnAction(ActionEvent actionEvent) {
        // Obtenemos el Stage (ventana) actual y llamamos al diálogo de confirmación.
        Stage stage =(Stage)((Node) actionEvent.getSource()).getScene().getWindow();
        mostrarDialogoConfirm(stage);
    }

    public void mostrarDialogoConfirm(Stage stage){
        Alert alert = new Alert (Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmar cierre");
        alert.setHeaderText("¿Estás seguro de que deseas salir?");
        alert.setContentText("Elige tu respuesta.");
        Optional<ButtonType> result = alert.showAndWait();

        if (result.isPresent() && result.get()==ButtonType.OK)
            stage.close();
    }

    /**
     * Maneja el evento del botón Calcular, realiza el cálculo y maneja errores de entrada.
     */
    public void btnCalcularOnAction(ActionEvent actionEvent) {
        double largo;
        double ancho;
        double precioPorMetro;
        double precioTerreno;
        Alert dialogoResultado; // Usamos esta variable para mostrar resultados o errores.

        try {
            // 1. Convertir texto a números (puede lanzar NumberFormatException)
            largo = Double.parseDouble(txtFldLargo.getText());
            ancho = Double.parseDouble(txtFldAncho.getText());
            precioPorMetro = Double.parseDouble(txtFldPrecioPorMetro.getText());

            // 2. Realizar la validación de valores positivos (opcional pero recomendado)
            if (largo <= 0 || ancho <= 0 || precioPorMetro <= 0) {
                dialogoResultado = new Alert(Alert.AlertType.ERROR);
                dialogoResultado.setTitle("Error de Datos");
                dialogoResultado.setHeaderText("Valores No Válidos");
                dialogoResultado.setContentText("Por favor, ingresa valores positivos y mayores a cero para todas las dimensiones y el precio.");
                dialogoResultado.showAndWait();
                return; // Salir del método si hay valores inválidos
            }

            // 3. Crear el objeto Terreno y calcular el precio
            Terreno t = new Terreno(largo, ancho, precioPorMetro);
            precioTerreno = t.calcularPrecio();

            // 4. Mostrar el resultado
            dialogoResultado = new Alert(Alert.AlertType.INFORMATION);
            dialogoResultado.setTitle("Resultado del Cálculo");
            dialogoResultado.setHeaderText("Cálculo Exitoso");
            dialogoResultado.setContentText(String.format("El área del terreno es de %.2f m².\nEl precio total del terreno es: $%,.2f", t.calcularArea(), precioTerreno));
            dialogoResultado.showAndWait();

        } catch (NumberFormatException e) {
            // 5. Manejar el error si el usuario ingresa texto o deja campos vacíos
            dialogoResultado = new Alert(Alert.AlertType.ERROR);
            dialogoResultado.setTitle("Error de Entrada");
            dialogoResultado.setHeaderText("Valor(es) Inválido(s)");
            dialogoResultado.setContentText("Por favor, asegúrate de ingresar *números válidos* en todos los campos (Largo, Ancho y Precio por Metro Cuadrado).");
            dialogoResultado.showAndWait();
        }
    }
}