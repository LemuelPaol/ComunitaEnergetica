package com.ifantastici2.comunitaenergetica.controller.Utente;

import java.net.URL;
import java.util.ResourceBundle;
import com.ifantastici2.comunitaenergetica.controller.DataInitializable;
import com.ifantastici2.comunitaenergetica.domain.Utente;
import com.ifantastici2.comunitaenergetica.view.ViewDispatcher;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class NoCERController implements Initializable, DataInitializable<Utente> {
    @FXML
    private ImageView aderisciOra;

    private Utente utente;
    private ViewDispatcher dispatcher;

    


    public NoCERController() {
        dispatcher = ViewDispatcher.getInstance();
    }


    @Override
    public void initialize(URL location, ResourceBundle resources) {}


    @Override
    public void initializeData(Utente utente) {
        this.utente = utente;
    }


    @FXML
    public void aderisciAction(MouseEvent event) {
        dispatcher.renderView("aderisciCER", utente);
    }
}
