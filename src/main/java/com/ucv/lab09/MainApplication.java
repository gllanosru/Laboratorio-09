package com.ucv.lab09;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MainApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("/com/ucv/lab09/EstudianteView.fxml"));


        Scene scene = new Scene(fxmlLoader.load(), 650, 550);
        stage.setTitle("Aplicación de Matrícula: Pregrado y Postgrado");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}