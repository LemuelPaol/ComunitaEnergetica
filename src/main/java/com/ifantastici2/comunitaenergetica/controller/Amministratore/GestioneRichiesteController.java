package com.ifantastici2.comunitaenergetica.controller.Amministratore;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import com.ifantastici2.comunitaenergetica.business.BusinessException;
import com.ifantastici2.comunitaenergetica.business.MembroService;
import com.ifantastici2.comunitaenergetica.business.RichiestaService;
import com.ifantastici2.comunitaenergetica.business.impl.ram.RAMMembroServiceImpl;
import com.ifantastici2.comunitaenergetica.business.impl.ram.RAMRichiestaServiceImpl;
import com.ifantastici2.comunitaenergetica.controller.DataInitializable;
import com.ifantastici2.comunitaenergetica.domain.CER;
import com.ifantastici2.comunitaenergetica.domain.Richiesta;
import com.ifantastici2.comunitaenergetica.domain.TipoRichiesta;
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

public class GestioneRichiesteController implements Initializable, DataInitializable<CER> {
    @FXML
    private ImageView indietro;
    @FXML
    private Label nomeVista;
    @FXML
    private TableView<Richiesta> tabellaRichieste;
    @FXML
    private TableColumn<Richiesta, Integer> idTableColumn;
    @FXML
    private TableColumn<Richiesta, String> tipoRichiestaTableColumn;
    @FXML
    private TableColumn<Richiesta, String> mittenteTableColumn;
    @FXML
    private TableColumn<Richiesta, Button> rifiutaTableColumn;
    @FXML
    private TableColumn<Richiesta, Button> accettaTableColumn;

    private CER cer;
    private RichiestaService richiestaService;
    private MembroService membroService;
    private ViewDispatcher dispatcher;




    public GestioneRichiesteController() {
        richiestaService = new RAMRichiestaServiceImpl();
        membroService = new RAMMembroServiceImpl();
        dispatcher = ViewDispatcher.getInstance();
    }


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        tabellaRichieste.setPlaceholder(new Label("Nessuna richiesta in arrivo!"));

        idTableColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        tipoRichiestaTableColumn.setCellValueFactory(new PropertyValueFactory<>("tipoRichiesta"));
        mittenteTableColumn.setCellValueFactory(
				(CellDataFeatures<Richiesta, String> param) -> {
			String mittente = param.getValue().getMembro().getNome() + " " + param.getValue().getMembro().getCognome();
			return new SimpleStringProperty(mittente);
        });
        rifiutaTableColumn.setCellValueFactory(
				(CellDataFeatures<Richiesta, Button> param) -> {
			final Button rifiutaButton = new Button("Rifiuta");
            if (param.getValue().getTipoRichiesta().equals(TipoRichiesta.Assistenza)) {
                rifiutaButton.setVisible(false);
            }

			rifiutaButton.setOnAction((ActionEvent event) -> {
                try {
                    richiestaService.rimuoviRichiesta(param.getValue());

                    dispatcher.renderView("gestioneRichieste", cer);
                } catch (BusinessException e) {
                    dispatcher.renderError(e);
                }
			});
			return new SimpleObjectProperty<Button>(rifiutaButton);
		});
        accettaTableColumn.setCellValueFactory(
				(CellDataFeatures<Richiesta, Button> param) -> {
			final Button accettaRispondiButton = new Button("");
            /* Se l'amministratore ha fornito la sua risposta (se si tratta di una richiesta di assistenza),
               il pulsante non viene mostrato nuovamente. */
            if (param.getValue().getRisposta() != null) {
                accettaRispondiButton.setVisible(false);
            }

            // Se si è ricevuto una richiesta di adesione ad una CER:
            if (param.getValue().getTipoRichiesta().equals(TipoRichiesta.Adesione)) {
                accettaRispondiButton.setText("Accetta");
                accettaRispondiButton.setOnAction((ActionEvent event) -> {
                    try {
                        richiestaService.rimuoviRichiesta(param.getValue());
    
                        Utente utente = (Utente) param.getValue().getMembro();
                        utente.setLimiteConsumo(0.0);
                        utente.setComunitaEnergetica(cer);
                        membroService.aggiungiUtente(utente);
    
                        dispatcher.renderView("gestioneRichieste", cer);
                    } catch (BusinessException e) {
                        dispatcher.renderError(e);
                    }
                });
            }
            else {
                // Se si è ricevuto, invece, una richiesta di assistenza da parte di un membro di una CER.
                accettaRispondiButton.setText("Visualizza e rispondi");
                accettaRispondiButton.setOnAction((ActionEvent event) -> {
                    dispatcher.renderView("rispondiRichiesta", param.getValue());
                });
            }
			return new SimpleObjectProperty<Button>(accettaRispondiButton);
		});
    }


    @Override
    public void initializeData(CER cer) {
        this.cer = cer;
        nomeVista.setText("TUTTE LE RICHIESTE DELLA CER " + cer.getNome());

        try {
            List<Richiesta> listaRichieste = richiestaService.findAllRichiesteByCER(cer);
            ObservableList<Richiesta> richiesteData = FXCollections.observableArrayList(listaRichieste);
            tabellaRichieste.setItems(richiesteData);
        } catch (BusinessException e) {
            dispatcher.renderError(e);
        }
    }


    @FXML
    public void indietroAction(MouseEvent event) {
        dispatcher.renderView("infoCER", cer);
    }
}
