package edu.erciyes.trafiksimulasyonu3;


import edu.erciyes.trafiksimulasyonu3.controller.MenuController;
import edu.erciyes.trafiksimulasyonu3.view.Menu;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        Menu view = new Menu();
        new MenuController(view);

        primaryStage.setTitle("Trafik Simülasyonu Giriş");
        primaryStage.setScene(new Scene(view, 500, 500));//menu boyutu
        primaryStage.setResizable(true);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}


