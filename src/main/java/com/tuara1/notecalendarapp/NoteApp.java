package com.tuara1.notecalendarapp;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class NoteApp extends Application {
    @Override
    public void start(Stage stage) {
        // Создаем простой текст
        Label label = new Label("Привет, это мое приложение!");

        // Кладем его в корневой контейнер
        StackPane root = new StackPane(label);

        // Создаем сцену
        Scene scene = new Scene(root, 800, 600);

        // Настраиваем окно
        stage.setTitle("Note Calendar App");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}