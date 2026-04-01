package com.ifantastici2.comunitaenergetica.controller.Utente;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import com.ifantastici2.comunitaenergetica.business.BusinessException;
import com.ifantastici2.comunitaenergetica.business.RichiestaService;
import com.ifantastici2.comunitaenergetica.business.impl.ram.RAMRichiestaServiceImpl;
import com.ifantastici2.comunitaenergetica.controller.DataInitializable;
import com.ifantastici2.comunitaenergetica.domain.Richiesta;
import com.ifantastici2.comunitaenergetica.domain.Utente;
import com.ifantastici2.comunitaenergetica.view.ViewDispatcher;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn.CellDataFeatures;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class RichiesteController implements Initializable, DataInitializable<Utente> {
    @FXML
    private Label nomeVista;
    @FXML
    private ImageView aggiungi;
    @FXML
    private TableView<Richiesta> tabellaRichieste;
    @FXML
    private TableColumn<Richiesta, Integer> idTableColumn;
    @FXML
    private TableColumn<Richiesta, String> domandaTableColumn;
    @FXML
    private TableColumn<Richiesta, String> rispostaTableColumn;
    @FXML
    private TableColumn<Richiesta, Button> risoltoTableColumn;

    private Utente utente;
    private RichiestaService richiestaService;
    private ViewDispatcher dispatcher;




    public RichiesteController() {
        richiestaService = new RAMRichiestaServiceImpl();
        dispatcher = ViewDispatcher.getInstance();
    }


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        tabellaRichieste.setPlaceholder(new Label("Nessuna richiesta effettuata!"));
        idTableColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        domandaTableColumn.setCellValueFactory((CellDataFeatures<Richiesta, String> param) -> {
			String domanda = param.getValue().getDomanda();
			return new SimpleStringProperty(domanda);
        });
        rispostaTableColumn.setCellValueFactory((CellDataFeatures<Richiesta, String> param) -> {
			String risposta = "";

            if (param.getValue().getRisposta() != null) {
                risposta = param.getValue().getRisposta();
            }
            else {
                risposta = "Nessuna risposta";
            }
            
			return new SimpleStringProperty(risposta);
        });
        risoltoTableColumn.setCellValueFactory((CellDataFeatures<Richiesta, Button> param) -> {
            final Button risoltoButton = new Button("Risolto");
            /* Il pulsante "Risolto" comparirà solamente nel momento in cui si riceve la risposta da
               parte dell'amministratore. */
            if (param.getValue().getRisposta() == null) {
                risoltoButton.setVisible(false);
            }

            risoltoButton.setOnAction((ActionEvent event) -> {
                try {
                    richiestaService.rimuoviRichiesta(param.getValue());
                    dispatcher.renderView("richieste", utente);
                }
                catch (BusinessException e) {
                    dispatcher.renderError(e);
                }
            });
            return new SimpleObjectProperty<Button>(risoltoButton);
        });
    }


    @Override
    public void initializeData(Utente utente) {
        this.utente = utente;
        nomeVista.setText("TUTTE LE RICHIESTE DI " + utente.getNome());

        try {
            List<Richiesta> listaRichieste = richiestaService.findAllRichiesteByUtente(utente);
            ObservableList<Richiesta> richiesteData = FXCollections.observableArrayList(listaRichieste);
            tabellaRichieste.setItems(richiesteData);
        } catch (BusinessException e) {
            dispatcher.renderError(e);
        }
    }


    @FXML
    public void aggiungiAction(MouseEvent event) {
        dispatcher.renderView("sendRichiesta", utente);
    }
}