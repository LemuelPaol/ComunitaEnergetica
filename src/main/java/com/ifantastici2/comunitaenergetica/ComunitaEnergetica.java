package com.ifantastici2.comunitaenergetica;

import com.ifantastici2.comunitaenergetica.view.ViewDispatcher;
import com.ifantastici2.comunitaenergetica.view.ViewException;
import javafx.application.Application;
import javafx.stage.Stage;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class ComunitaEnergetica extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    
    @Override
    public void start(Stage stage) {
        try {
            ViewDispatcher viewDispatcher = ViewDispatcher.getInstance();
            viewDispatcher.benvenuto(stage);
        } catch (ViewException e) {
            e.printStackTrace();
        }
    }
}