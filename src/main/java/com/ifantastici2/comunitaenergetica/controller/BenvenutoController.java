package com.ifantastici2.comunitaenergetica.controller;

import java.net.URL;
import java.util.ResourceBundle;
import com.ifantastici2.comunitaenergetica.view.ViewDispatcher;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class BenvenutoController implements Initializable, DataInitializable<Object> {
    @FXML
    private ImageView accedi;
    @FXML
    private ImageView registrati;

    private ViewDispatcher dispatcher;




    public BenvenutoController() {
        dispatcher = ViewDispatcher.getInstance();
    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {}


    @FXML
    public void accediAction(MouseEvent event) {
        dispatcher.accedi();
    }

    
    @FXML
    public void registratiAction(MouseEvent event) {
        dispatcher.registrati();
    }
}