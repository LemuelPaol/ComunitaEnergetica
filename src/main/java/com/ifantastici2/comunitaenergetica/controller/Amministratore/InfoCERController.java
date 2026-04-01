package com.ifantastici2.comunitaenergetica.controller.Amministratore;

import java.net.URL;
import java.util.ResourceBundle;
import com.ifantastici2.comunitaenergetica.controller.DataInitializable;
import com.ifantastici2.comunitaenergetica.domain.CER;
import com.ifantastici2.comunitaenergetica.view.ViewDispatcher;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class InfoCERController implements Initializable, DataInitializable<CER> {
    @FXML
    private ImageView indietro;
    @FXML
    private ImageView membri;
    @FXML
    private ImageView richieste;
    @FXML
    private Label nomeCER;

    private CER cer;
    private ViewDispatcher dispatcher;




    public InfoCERController() {
        dispatcher = ViewDispatcher.getInstance();
    }


    @Override
    public void initialize(URL location, ResourceBundle resources) {}


    @Override
    public void initializeData(CER cer) {
        this.cer = cer;

        // Il metodo toUpperCase() consente di mettere tutto in maiuscolo una stringa.
        nomeCER.setText(cer.getNome().toUpperCase());
    }


    @FXML
    public void indietroAction(MouseEvent event) {
        dispatcher.renderView("gestioneCER", null);
    }


    @FXML
    public void visualizzaMembriAction(MouseEvent event) {
        dispatcher.renderView("gestioneMembri", cer);
    }


    @FXML
    public void visualizzaRichiesteAction(MouseEvent event) {
        dispatcher.renderView("gestioneRichieste", cer);
    }
}
