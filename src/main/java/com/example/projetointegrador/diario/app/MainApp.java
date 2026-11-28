package com.example.projetointegrador.diario.app;

import javafx.application.Application;
import javafx.stage.Stage;
import com.example.projetointegrador.diario.view.TelaMenu;

public class MainApp extends Application {

    public static void main(String[] args){
        launch();
    }

    @Override
    public void start(Stage stage) throws Exception {
        TelaMenu menu = new TelaMenu(stage);
        menu.mostrar();

    }
}