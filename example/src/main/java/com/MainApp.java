package com;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) {

        // Input
        TextField textField = new TextField();
        textField.setPromptText("Ketik sesuatu");

        // Output
        Label label = new Label("Output muncul di sini");

        // Tombol
        Button button = new Button("Tampilkan");

        // Aksi tombol
        button.setOnAction(e -> {
            label.setText(textField.getText());
        });

        // Layout
        VBox root = new VBox(10, textField, button, label);
        root.setStyle("-fx-padding: 20; -fx-alignment: center;");

        // Scene
        Scene scene = new Scene(root, 300, 200);

        stage.setTitle("JavaFX Paling Mudah");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
