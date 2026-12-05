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
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

/**
 * FXML Controller class
 *
 * @author chicc
 */
public class ModificaPrenotazioneController implements Initializable {

    @FXML
    private TextField aulaField;
    @FXML
    private TextField docenteField;
    @FXML
    private ChoiceBox<TipoAttivita> tipoAttività;
    @FXML
    private TextField attivitaField;
    @FXML
    private DatePicker data;
    @FXML
    private TextField oraInizio;
    @FXML
    private DatePicker dataFine;
    @FXML
    private TextField oraFine;
    @FXML
    private Button annullaButton;
    @FXML
    private Button modificaButton;
    
    private GestorePrenotazione gestorePrenotazione;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void annullaModifica(ActionEvent event) {
    }

    @FXML
    private void inviaModificaPrenotazione(ActionEvent event) {
    }
    
    public void setGestorePrenotazione(GestorePrenotazione gp){
    }
}
