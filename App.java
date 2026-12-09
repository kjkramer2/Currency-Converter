package com.mycompany.currencyconverter;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;


/**
 * JavaFX App
 */
public class App extends Application {

    @Override
    public void start(Stage stage) {
        //showing the scene
        Scene sce = new Scene(new currencypane(), 600, 200);
        stage.setTitle("Currency Converter");
        stage.setScene(sce);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

}