/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unibook.app.interfacciaUtente.controller;

import it.unibook.app.entita.TipoAttivita;
import it.unibook.app.gestori.GestorePrenotazione;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

/**
 * FXML Controller class
 *
 * @author chicc
 */
public class InserisciPrenotazioneController implements Initializable {

    @FXML
    private TextField aulaField;
    @FXML
    private TextField docenteField;
    @FXML
    private ChoiceBox<TipoAttivita> tipoAttività;
    @FXML
    private TextField attivitaField;
    @FXML
    private Button invioButton;
    @FXML
    private Button annullaButton;
    @FXML
    private TextField oraInizio;
    @FXML
    private DatePicker dataFine;
    @FXML
    private TextField oraFine;
    @FXML
    private CheckBox checkSerie;
    @FXML
    private DatePicker data;
    
    private GestorePrenotazione gestorePrenotazione;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void inviaInserimentoPrenotazione(ActionEvent event) {
    }

    @FXML
    private void annullaInserimento(ActionEvent event) {
    }

    @FXML
    private void creaSerieRicorrente(ActionEvent event) {
    }
    
    public void setGestorePrenotazione(GestorePrenotazione gp){
    }
}
