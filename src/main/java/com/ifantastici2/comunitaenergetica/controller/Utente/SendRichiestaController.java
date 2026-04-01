package com.ifantastici2.comunitaenergetica.controller.Utente;

import java.net.URL;
import java.util.ResourceBundle;
import com.ifantastici2.comunitaenergetica.business.BusinessException;
import com.ifantastici2.comunitaenergetica.business.RichiestaService;
import com.ifantastici2.comunitaenergetica.business.impl.ram.RAMRichiestaServiceImpl;
import com.ifantastici2.comunitaenergetica.controller.DataInitializable;
import com.ifantastici2.comunitaenergetica.domain.Richiesta;
import com.ifantastici2.comunitaenergetica.domain.TipoRichiesta;
import com.ifantastici2.comunitaenergetica.domain.Utente;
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

public class SendRichiestaController implements Initializable, DataInitializable<Utente> {
    @FXML
    private ImageView indietro;
    @FXML
    private ImageView continua;
    @FXML
    private Label indicazione;
    @FXML
    private TextArea domanda;

    private Utente utente;
    private RichiestaService richiestaService;
    private ViewDispatcher dispatcher;




    public SendRichiestaController() {
        richiestaService = new RAMRichiestaServiceImpl();
        dispatcher = ViewDispatcher.getInstance();
    }


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        continua.disableProperty().bind(domanda.textProperty().isEmpty());
    }
    

    @Override
    public void initializeData(Utente utente) {
        this.utente = utente;
        indicazione.setText("La richiesta di assistenza viene spedita a nome di " + utente.getNome() + " " + utente.getCognome());
    }


    @FXML
    public void indietroAction(MouseEvent event) {
        dispatcher.renderView("richieste", utente);
    }


    @FXML
    public void continuaAction(MouseEvent event) {
        Richiesta richiesta = new Richiesta();
        richiesta.setTipoRichiesta(TipoRichiesta.Assistenza);
        richiesta.setMembro(utente);
        richiesta.setCer(utente.getComunitaEnergetica());
        richiesta.setDomanda(domanda.getText());
        
        try {
            richiestaService.effettuaRichiesta(richiesta);
            dispatcher.renderView("richieste", utente);
        } catch (BusinessException e) {
            dispatcher.renderError(e);
        }
    }
}
