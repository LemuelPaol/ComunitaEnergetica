package com.ifantastici2.comunitaenergetica.controller;

import java.net.URL;
import java.util.ResourceBundle;
import com.ifantastici2.comunitaenergetica.business.BusinessException;
import com.ifantastici2.comunitaenergetica.business.MembroNotFoundException;
import com.ifantastici2.comunitaenergetica.business.MembroService;
import com.ifantastici2.comunitaenergetica.business.impl.ram.RAMMembroServiceImpl;
import com.ifantastici2.comunitaenergetica.domain.Membro;
import com.ifantastici2.comunitaenergetica.view.ViewDispatcher;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class AccediController implements Initializable, DataInitializable<Object> {
    @FXML
    private ImageView indietro;
    @FXML
    private ImageView continua;
    @FXML
    private TextField accessoNomeUtente;
    @FXML
    private PasswordField accessoPassword;
    @FXML
    private Label accessoErratoLabel;

    private MembroService membroService;
    private ViewDispatcher dispatcher;




    public AccediController() {
        membroService = new RAMMembroServiceImpl();
        dispatcher = ViewDispatcher.getInstance();
    }


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        continua.disableProperty().bind(accessoNomeUtente.textProperty().isEmpty().or(accessoPassword.textProperty().isEmpty()));
    }


    @FXML
    public void indietroAction(MouseEvent event) {
        dispatcher.esci();
    }

    
    @FXML
    public void continuaAction(MouseEvent event) {
        try {
            Membro membro = membroService.autenticazione(accessoNomeUtente.getText(), accessoPassword.getText());
            dispatcher.accessoEffettuato(membro);
        } catch (MembroNotFoundException e) {
            accessoErratoLabel.setVisible(true);
        } catch (BusinessException e) {
            dispatcher.renderError(e);
        }
    }
}
