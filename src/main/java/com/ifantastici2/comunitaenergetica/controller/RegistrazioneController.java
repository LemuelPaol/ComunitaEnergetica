package com.ifantastici2.comunitaenergetica.controller;

import java.net.URL;
import java.util.ResourceBundle;
import com.ifantastici2.comunitaenergetica.business.BusinessException;
import com.ifantastici2.comunitaenergetica.business.MembroService;
import com.ifantastici2.comunitaenergetica.business.UsernameAlreadyExistsException;
import com.ifantastici2.comunitaenergetica.business.impl.ram.RAMMembroServiceImpl;
import com.ifantastici2.comunitaenergetica.domain.Membro;
import com.ifantastici2.comunitaenergetica.domain.TipoUtente;
import com.ifantastici2.comunitaenergetica.domain.Utente;
import com.ifantastici2.comunitaenergetica.view.ViewDispatcher;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class RegistrazioneController implements Initializable, DataInitializable<Object> {
    @FXML
    private ImageView indietro;
    @FXML
    private ImageView continua;
    @FXML
    private TextField registrazioneNome;
    @FXML
    private TextField registrazioneCognome;
    @FXML
    private ComboBox<TipoUtente> registrazioneTipoUtente;
    @FXML
    private TextField registrazioneNomeUtente;
    @FXML
    private PasswordField registrazionePassword;
    @FXML
    private Label registrazioneErrataLabel;

    private MembroService membroService;
    private ViewDispatcher dispatcher;




    public RegistrazioneController() {
        membroService = new RAMMembroServiceImpl();
        dispatcher = ViewDispatcher.getInstance();
    }


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        registrazioneTipoUtente.getItems().addAll(TipoUtente.values());

        continua.disableProperty().bind(registrazioneNome.textProperty().isEmpty().or(registrazioneCognome.textProperty().isEmpty()
                        .or(registrazioneTipoUtente.valueProperty().isNull().or(registrazioneNomeUtente.textProperty().isEmpty()
                        .or(registrazionePassword.textProperty().isEmpty())))));
    }

    
    @FXML
    public void indietroAction(MouseEvent event) {
        dispatcher.esci();
    }


    @FXML
    public void continuaAction(MouseEvent event) {
        try {
            Utente utente = new Utente();
            utente.setNome(registrazioneNome.getText());
            utente.setCognome(registrazioneCognome.getText());
            utente.setTipoUtente(registrazioneTipoUtente.getValue());
            utente.setUsername(registrazioneNomeUtente.getText());
            utente.setPassword(registrazionePassword.getText());

            Membro membro = membroService.registrazione(utente);
            dispatcher.accessoEffettuato(membro);
        } catch (UsernameAlreadyExistsException e) {
            registrazioneErrataLabel.setVisible(true);
            registrazioneErrataLabel.setText("Nome utente utilizzato da qualcun altro. Scegline un altro.");
        } catch (BusinessException e) {
            dispatcher.renderError(e);
        }
    }
}