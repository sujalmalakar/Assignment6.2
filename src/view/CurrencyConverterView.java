
package view;

import controller.CurrencyConverterController;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CurrencyConverterView extends Application {

    private CurrencyConverterController controller;

    @Override
    public void start(Stage stage) {

        controller = new CurrencyConverterController();

        Label title = new Label("Currency Converter");
        Label instructions = new Label("Enter an amount and select the currencies.");

        Label amountLabel = new Label("Amount:");
        TextField amountField = new TextField();
        amountField.setPromptText("Enter amount");

        Label fromLabel = new Label("From Currency:");
        ComboBox<String> fromCurrency = new ComboBox<>();
        fromCurrency.getItems().addAll(controller.getCurrencies().keySet());
        fromCurrency.setValue("USD - US Dollar");

        Label toLabel = new Label("To Currency:");
        ComboBox<String> toCurrency = new ComboBox<>();
        toCurrency.getItems().addAll(controller.getCurrencies().keySet());
        toCurrency.setValue("EUR - Euro");

        Button convertButton = new Button("Convert");

        Label resultLabel = new Label("Converted Amount:");
        TextField resultField = new TextField();
        resultField.setEditable(false);
        resultField.setPromptText("Result will appear here");

        convertButton.setOnAction(e -> {
            try {
                double amount = Double.parseDouble(amountField.getText());

                if (amount < 0) {
                    resultField.setText("Enter a positive amount");
                    return;
                }

                double result = controller.convertCurrency(
                        amount,
                        fromCurrency.getValue(),
                        toCurrency.getValue()
                );

                resultField.setText(String.format("%.2f", result));

            } catch (NumberFormatException ex) {
                resultField.setText("Enter a valid number");
            }
        });

        VBox layout = new VBox(12);
        layout.setPadding(new Insets(20));

        layout.getChildren().addAll(
                title,
                instructions,
                amountLabel,
                amountField,
                fromLabel,
                fromCurrency,
                toLabel,
                toCurrency,
                convertButton,
                resultLabel,
                resultField
        );

        Scene scene = new Scene(layout, 400, 500);

        scene.getStylesheets().add(
                new java.io.File("resources/style.css").toURI().toString()
        );

        stage.setTitle("Currency Converter");
        stage.setScene(scene);
        stage.show();
    }
}

