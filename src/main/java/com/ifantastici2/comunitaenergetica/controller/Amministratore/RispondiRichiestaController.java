package com.ifantastici2.comunitaenergetica.controller.Amministratore;

import java.net.URL;
import java.util.ResourceBundle;
import com.ifantastici2.comunitaenergetica.controller.DataInitializable;
import com.ifantastici2.comunitaenergetica.domain.Richiesta;
import com.ifantastici2.comunitaenergetica.view.ViewDispatcher;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class RispondiRichiestaController implements Initializable, DataInitializable<Richiesta> {
    @FXML
    private ImageView indietro;
    @FXML
    private ImageView continua;
    @FXML
    private Label indicazione;
    @FXML
    private Label domanda;
    @FXML
    private TextArea risposta;

    private Richiesta richiesta;
    private ViewDispatcher dispatcher;




    public RispondiRichiestaController() {
        dispatcher = ViewDispatcher.getInstance();
    }


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        continua.disableProperty().bind(risposta.textProperty().isEmpty());
    }


    @Override
    public void initializeData(Richiesta richiesta) {
        this.richiesta = richiesta;
        indicazione.setText("Il membro " + richiesta.getMembro().getNome() + " " + richiesta.getMembro().getCognome() + 
                            " ti ha inviato questa richiesta:");
        domanda.setText(richiesta.getDomanda());
    }


    @FXML
    public void indietroAction(MouseEvent event) {
        dispatcher.renderView("gestioneRichieste", richiesta.getCer());
    }


    @FXML
    public void continuaAction(MouseEvent event) {
        richiesta.setRisposta(risposta.getText());

        dispatcher.renderView("gestioneRichieste", richiesta.getCer());
    }
}
