package com.ifantastici2.comunitaenergetica.controller.Amministratore;

import java.net.URL;
import java.util.ResourceBundle;
import com.ifantastici2.comunitaenergetica.business.BusinessException;
import com.ifantastici2.comunitaenergetica.business.CERAlreadyExistsException;
import com.ifantastici2.comunitaenergetica.business.CERService;
import com.ifantastici2.comunitaenergetica.business.impl.ram.RAMCERServiceImpl;
import com.ifantastici2.comunitaenergetica.controller.DataInitializable;
import com.ifantastici2.comunitaenergetica.domain.CER;
import com.ifantastici2.comunitaenergetica.view.ViewDispatcher;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class AddEditCERController implements Initializable, DataInitializable<CER> {
    @FXML
    private ImageView indietro;
    @FXML
    private ImageView continua;
    @FXML
    private TextField nome;
    @FXML
    private Label nomeVista;
    @FXML
    private Label indicazione;
    @FXML
    private Label addEditErratoLabel;

    private CER cer;
    private CERService cerService;
    private ViewDispatcher dispatcher;




    public AddEditCERController() {
        cerService = new RAMCERServiceImpl();
        dispatcher = ViewDispatcher.getInstance();
    }


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        continua.disableProperty().bind(nome.textProperty().isEmpty());
    }


    @Override
    public void initializeData(CER cer) {
        this.cer = cer;
        this.nome.setText(cer.getNome());

        if (cer.getId() != null) {
            nomeVista.setText("MODIFICA CER");
            indicazione.setText("Per modificare una comunità energetica, digita il suo nuovo nome.");
        }
    }


    @FXML
    public void indietroAction(MouseEvent event) {
        dispatcher.renderView("gestioneCER", null);
    }


    @FXML
    public void continuaAction(MouseEvent event) {
        try {
            cer.setNome(nome.getText());

            if (cer.getId() == null) {
                cerService.aggiungiCER(cer);
            } else {
                cerService.modificaCER(cer);
            }

            dispatcher.renderView("gestioneCER", null);
        } catch (CERAlreadyExistsException e) {
            addEditErratoLabel.setText("CER esiste già con questo nome!");
        } catch (BusinessException e) {
            dispatcher.renderError(e);
        }
    }
}
