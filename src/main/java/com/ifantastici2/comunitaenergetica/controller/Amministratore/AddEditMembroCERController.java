package com.ifantastici2.comunitaenergetica.controller.Amministratore;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import com.ifantastici2.comunitaenergetica.business.BusinessException;
import com.ifantastici2.comunitaenergetica.business.MembroService;
import com.ifantastici2.comunitaenergetica.business.impl.ram.RAMMembroServiceImpl;
import com.ifantastici2.comunitaenergetica.controller.DataInitializable;
import com.ifantastici2.comunitaenergetica.domain.Utente;
import com.ifantastici2.comunitaenergetica.view.ViewDispatcher;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

// Classe che permette di aggiungere un membro "utente" (DataInitializable<Utente>) all'interno di una CER.
public class AddEditMembroCERController implements Initializable, DataInitializable<Utente> {
    @FXML
    private ImageView indietro;
    @FXML
    private ImageView continua;
    @FXML
    private Label nomeVista;
    @FXML
    private Label indicazione;
    @FXML
    private ComboBox<String> membro;
    @FXML
    private TextField limiteConsumo;

    private Utente utente;
    private MembroService membroService;
    private ViewDispatcher dispatcher;




    public AddEditMembroCERController() {
        membroService = new RAMMembroServiceImpl();
        dispatcher = ViewDispatcher.getInstance();
    }


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        List<String> utenti = new ArrayList<>();

        try {
            List<Utente> utentiRegistrati = membroService.findAllUtenti();
            for (Utente utente : utentiRegistrati) {
                // Inserisci nella ComboBox solamente gli utenti che "non" fanno parte di una comunità.
                if (utente.getComunitaEnergetica() == null) {
                    utenti.add(utente.getNome() + " " + utente.getCognome());
                }
            }
        } catch (BusinessException e) {
            dispatcher.renderError(e);
        }

        membro.getItems().addAll(utenti);    
    }
    

    @Override
    public void initializeData(Utente utente) {
        this.utente = utente;
        limiteConsumo.setText(Double.toString(utente.getLimiteConsumo()));
        continua.disableProperty().bind(membro.valueProperty().isNull().or(limiteConsumo.textProperty().isEmpty()));

        if (utente.getId() != null) {
            // Se l'utente non è nullo (quindi esiste), la ComboBox di selezione viene nascosta.
            nomeVista.setText("MODIFICA MEMBRO DI QUESTA CER");

            indicazione.setText("In questa schermata puoi modificare il membro di questa comunità. Imposta un nuovo limite di consumo.");
            membro.setVisible(false);
            continua.disableProperty().bind(limiteConsumo.textProperty().isEmpty());
        }
    }

    
    @FXML
    public void indietroAction(MouseEvent event) {
        dispatcher.renderView("gestioneMembri", utente.getComunitaEnergetica());
    }

    @FXML
    public void continuaAction(MouseEvent event) {
        try {
            utente.setLimiteConsumo(Double.parseDouble(limiteConsumo.getText()));

            if (utente.getId() == null) {
                List<Utente> utentiRegistrati = membroService.findAllUtenti();
                for (Utente u : utentiRegistrati) {
                    String nomeCognome = u.getNome() + " " + u.getCognome();
                    if (membro.getValue().equals(nomeCognome)) {
                        Utente ut = u;
                        ut.setLimiteConsumo(utente.getLimiteConsumo());
                        ut.setComunitaEnergetica(utente.getComunitaEnergetica());
                        membroService.aggiungiUtente(ut);
                    }
                }
            }
            else {
                membroService.modificaUtente(utente);
            }

            dispatcher.renderView("gestioneMembri", utente.getComunitaEnergetica());
        } catch (BusinessException e) {
            dispatcher.renderError(e);
        }
    }
}
