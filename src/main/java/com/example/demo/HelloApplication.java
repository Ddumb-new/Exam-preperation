package com.example.demo;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ImmigrationChartApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        // This will be where the chart goes
        VBox root = new VBox();

        // Temporary scene
        Scene scene = new Scene(root, 800, 600);
        primaryStage.setTitle("Immigration Stats Chart");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
