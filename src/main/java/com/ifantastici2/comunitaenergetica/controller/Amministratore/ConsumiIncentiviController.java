package com.ifantastici2.comunitaenergetica.controller.Amministratore;

import java.net.URL;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.ResourceBundle;
import com.ifantastici2.comunitaenergetica.business.BusinessException;
import com.ifantastici2.comunitaenergetica.business.CERService;
import com.ifantastici2.comunitaenergetica.business.impl.ram.RAMCERServiceImpl;
import com.ifantastici2.comunitaenergetica.controller.DataInitializable;
import com.ifantastici2.comunitaenergetica.domain.CER;
import com.ifantastici2.comunitaenergetica.view.ViewDispatcher;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn.CellDataFeatures;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class ConsumiIncentiviController implements Initializable, DataInitializable<Object> {
    @FXML
    private ImageView grafico;
    @FXML
    private Label indicazione;
    @FXML
    private ComboBox<String> selezioneCER;
    @FXML
    private ImageView cerca;
    @FXML
    private TableView<Object[]> tabellaIncentivi;
    @FXML
    private TableColumn<Object[], String> dataIncentivoTableColumn;
    @FXML
    private TableColumn<Object[], String> importoIncentivoTableColumn;
    @FXML
    private TableView<Object[]> tabellaConsumi;
    @FXML
    private TableColumn<Object[], String> dataConsumoTableColumn;
    @FXML
    private TableColumn<Object[], String> importoConsumoTableColumn;

    private CERService cerService;
    private ViewDispatcher dispatcher;
    



    public ConsumiIncentiviController() {
        cerService = new RAMCERServiceImpl();
        dispatcher = ViewDispatcher.getInstance();
    }


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Inizializza la ComboBox di stringhe.
        List<String> cer = new ArrayList<>();
        try {
            List<CER> tutteLeCER = cerService.findAllCER();
            for (CER comunita : tutteLeCER) {
                cer.add(comunita.getNome());
            }
        } catch (BusinessException e) {
            dispatcher.renderError(e);
        }
        selezioneCER.getItems().addAll(cer);

        // Inizializzazione della tabella degli incentivi.
        dataIncentivoTableColumn.setCellValueFactory((CellDataFeatures<Object[], String> param) -> {
            LocalDate data = (LocalDate) param.getValue()[0];
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            String dataIncentivo = data.format(formato);
			return new SimpleStringProperty(dataIncentivo);
        });
        importoIncentivoTableColumn.setCellValueFactory((CellDataFeatures<Object[], String> param) -> {
            String importoIncentivo = (String) param.getValue()[1];
			return new SimpleStringProperty(importoIncentivo);
        });

        // Inizializzazione della tabella dei consumi.
        dataConsumoTableColumn.setCellValueFactory((CellDataFeatures<Object[], String> param) -> {
            LocalDate data = (LocalDate) param.getValue()[0];
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            String dataConsumo = data.format(formato);
			return new SimpleStringProperty(dataConsumo);
        });
        importoConsumoTableColumn.setCellValueFactory((CellDataFeatures<Object[], String> param) -> {
            String importoConsumo = (String) param.getValue()[1];
			return new SimpleStringProperty(importoConsumo);
        });
    }


    @FXML
    public void cercaAction(MouseEvent event) {
        try {
            List<CER> tutteLeCER = cerService.findAllCER();

            if (cerService.findAllCER().size() != 0) {
                if (selezioneCER.getValue() != null) {
                    for (CER comunita : tutteLeCER) {
                        if (cerService.findAllCER().size() != 0 && selezioneCER.getValue().equals(comunita.getNome())) {
                            grafico.setVisible(false);
                            indicazione.setVisible(false);
                            tabellaIncentivi.setVisible(true);
                            tabellaConsumi.setVisible(true);
        
        
                            List<Object[]> listaIncentivi = new ArrayList<>();
                            Object[] incentivo1 = new Object[2];
                            LocalDate dataIncentivo1 = LocalDate.of(2023, 1, 4);
                            incentivo1[0] = dataIncentivo1;
                            incentivo1[1] = generaNumeroCasuale(0, 4) + " €";
        
                            Object[] incentivo2 = new Object[2];
                            LocalDate dataIncentivo2 = LocalDate.of(2023, 2, 13);
                            incentivo2[0] = dataIncentivo2;
                            incentivo2[1] = generaNumeroCasuale(0, 4) + " €";
        
                            listaIncentivi.add(incentivo1);
                            listaIncentivi.add(incentivo2);
        
        
        
                            List<Object[]> listaConsumi = new ArrayList<>();
                            Object[] consumo1 = new Object[2];
                            LocalDate dataConsumo1 = LocalDate.of(2023, 1, 7);
                            consumo1[0] = dataConsumo1;
                            consumo1[1] = generaNumeroCasuale(0, 135) + " €";
        
                            Object[] consumo2 = new Object[2];
                            LocalDate dataConsumo2 = LocalDate.of(2023, 2, 3);
                            consumo2[0] = dataConsumo2;
                            consumo2[1] = generaNumeroCasuale(0, 135) + " €";
        
                            listaConsumi.add(consumo1);
                            listaConsumi.add(consumo2);
        
        
        
                            ObservableList<Object[]> incentiviData = FXCollections.observableArrayList(listaIncentivi);
                            tabellaIncentivi.setItems(incentiviData);
        
                            ObservableList<Object[]> consumiData = FXCollections.observableArrayList(listaConsumi);
                            tabellaConsumi.setItems(consumiData);
                        }
                    }
                }
            }
        } catch (BusinessException e) {
            dispatcher.renderError(e);
        }
    }


    // Metodo che permette di generare un numero decimale random sotto forma di stringa, specificando in input un range (intervallo) di valori.
    public String generaNumeroCasuale(double minimo, double massimo) {
        double min = minimo;
        double max = massimo;
        Random random = new Random();

        double numeroGenerato = (random.nextDouble() * (max - min)) + min;

        NumberFormat formatter = new DecimalFormat("#0.00");     
        String numeroFormattato = formatter.format(numeroGenerato);

        return numeroFormattato;
    }
}