package com.ifantastici2.comunitaenergetica.controller.Utente;

import java.net.URL;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.ResourceBundle;
import com.ifantastici2.comunitaenergetica.business.BollettaService;
import com.ifantastici2.comunitaenergetica.business.BusinessException;
import com.ifantastici2.comunitaenergetica.business.impl.ram.RAMBollettaServiceImpl;
import com.ifantastici2.comunitaenergetica.controller.DataInitializable;
import com.ifantastici2.comunitaenergetica.domain.Bolletta;
import com.ifantastici2.comunitaenergetica.view.ViewDispatcher;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn.CellDataFeatures;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class BolletteController implements Initializable, DataInitializable<Object> {
    @FXML
    private TableView<Bolletta> tabellaBollette;
    @FXML
    private TableColumn<Bolletta, Integer> idTableColumn;
    @FXML
    private TableColumn<Bolletta, String> dataFatturazioneTableColumn;
    @FXML
    private TableColumn<Bolletta, String> costoTableColumn;
    @FXML
    private TableColumn<Bolletta, String> pagatoTableColumn;
    @FXML
    private TableColumn<Bolletta, ImageView> fileTableColumn;

    private BollettaService bollettaService;
    private ViewDispatcher dispatcher;




    public BolletteController() {
        bollettaService = new RAMBollettaServiceImpl();
        dispatcher = ViewDispatcher.getInstance();
    }


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        idTableColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
		dataFatturazioneTableColumn.setCellValueFactory(new PropertyValueFactory<>("dataFatturazione"));
        costoTableColumn.setCellValueFactory(new PropertyValueFactory<>("costo"));
        dataFatturazioneTableColumn.setCellValueFactory((CellDataFeatures<Bolletta, String> param) -> {
            LocalDate data = param.getValue().getDataFatturazione();
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            String dataFatturazione = data.format(formato);
			return new SimpleStringProperty(dataFatturazione);
        });
        costoTableColumn.setCellValueFactory((CellDataFeatures<Bolletta, String> param) -> {
            double costo = param.getValue().getCosto();
            DecimalFormat formato = new DecimalFormat("00.00");
            String costoBolletta = formato.format(costo) + " €";
			return new SimpleStringProperty(costoBolletta);
        });
        pagatoTableColumn.setCellValueFactory((CellDataFeatures<Bolletta, String> param) -> {
            String pagato = "";
            if (param.getValue().getPagato()) {
                pagato = "Sì";
            }
            else {
                pagato = "Da pagare";
            }
			return new SimpleStringProperty(pagato);
        });
        fileTableColumn.setCellValueFactory((CellDataFeatures<Bolletta, ImageView> param) -> {
            ImageView fileAllegato = new ImageView();
            fileAllegato.setImage(new Image("file:src/main/resources/immagini/scaricaBolletta.png"));
            return new SimpleObjectProperty<>(fileAllegato);
        });

        try {
            List<Bolletta> listaBollette = bollettaService.findAllBollette();
            ObservableList<Bolletta> bolletteData = FXCollections.observableArrayList(listaBollette);
            tabellaBollette.setItems(bolletteData);
        } catch (BusinessException e) {
            dispatcher.renderError(e);
        }
    }
}
