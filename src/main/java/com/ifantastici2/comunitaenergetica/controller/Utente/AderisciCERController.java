package com.ifantastici2.comunitaenergetica.controller.Utente;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import com.ifantastici2.comunitaenergetica.business.BusinessException;
import com.ifantastici2.comunitaenergetica.business.CERService;
import com.ifantastici2.comunitaenergetica.business.RichiestaService;
import com.ifantastici2.comunitaenergetica.business.impl.ram.RAMCERServiceImpl;
import com.ifantastici2.comunitaenergetica.business.impl.ram.RAMRichiestaServiceImpl;
import com.ifantastici2.comunitaenergetica.controller.DataInitializable;
import com.ifantastici2.comunitaenergetica.domain.CER;
import com.ifantastici2.comunitaenergetica.domain.Richiesta;
import com.ifantastici2.comunitaenergetica.domain.TipoRichiesta;
import com.ifantastici2.comunitaenergetica.domain.Utente;
import com.ifantastici2.comunitaenergetica.view.ViewDispatcher;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class AderisciCERController implements Initializable, DataInitializable<Utente> {
    @FXML
    private ImageView indietro;
    @FXML
    private ImageView continua;
    @FXML
    private ComboBox<String> listaCER;

    private Utente utente;
    private CERService cerService;
    private RichiestaService richiestaService;
    private ViewDispatcher dispatcher;




    public AderisciCERController() {
        cerService = new RAMCERServiceImpl();
        richiestaService = new RAMRichiestaServiceImpl();
        dispatcher = ViewDispatcher.getInstance();
    }


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        List<String> cer = new ArrayList<>();

        try {
            List<CER> tutteLeCER = cerService.findAllCER();
            for (CER comunita : tutteLeCER) {
                cer.add(comunita.getNome());
            }
        } catch (BusinessException e) {
            dispatcher.renderError(e);
        }

        listaCER.getItems().addAll(cer);

        continua.disableProperty().bind(listaCER.valueProperty().isNull());
    }


    @Override
    public void initializeData(Utente utente) {
        this.utente = utente;
    }
    

    @FXML
    public void indietroAction(MouseEvent event) {
        dispatcher.renderView("noCER", null);
    }


    @FXML
    public void continuaAction(MouseEvent event) {
        Richiesta richiesta = new Richiesta();
        richiesta.setTipoRichiesta(TipoRichiesta.Adesione);
        richiesta.setMembro(utente);

        CER cer = null;
        try {
            List<CER> tutteLeCER = cerService.findAllCER();
            for (CER comunita : tutteLeCER) {
                if (comunita.getNome().equals(listaCER.getValue())) {
                    cer = comunita;
                }
            }
        } catch (BusinessException e) {
            dispatcher.renderError(e);
        }
        richiesta.setCer(cer);

        try {
            richiestaService.effettuaRichiesta(richiesta);
            dispatcher.renderView("noCER", utente);
        } catch (BusinessException e) {
            dispatcher.renderError(e);
        }
    }
}
