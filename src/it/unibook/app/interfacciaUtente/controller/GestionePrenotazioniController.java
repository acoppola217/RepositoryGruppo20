/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unibook.app.interfacciaUtente.controller;

import it.unibook.app.entita.Prenotazione;
import it.unibook.app.entita.TipoAttivita;
import it.unibook.app.gestori.GestoreAula;
import it.unibook.app.gestori.GestoreAutenticazione;
import it.unibook.app.gestori.GestoreDocente;
import it.unibook.app.gestori.GestorePrenotazione;
import java.net.URL;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

/**
 * FXML Controller class
 *
 * @author chicc
 */
public class GestionePrenotazioniController implements Initializable {
    
    @FXML
    private TableColumn<Prenotazione, String> IdColumn;
    @FXML
    private TableView<Prenotazione> prenotazioniTable;
    @FXML
    private TableColumn<Prenotazione, String> aulaColumn;
    @FXML
    private TableColumn<Prenotazione, String> docenteColumn;
    @FXML
    private TableColumn<Prenotazione, TipoAttivita> attivitaColumn;
    @FXML
    private TableColumn<Prenotazione, String> nomeAttivitaColumn;
    @FXML
    private TableColumn<Prenotazione, LocalTime> oraInizioColumn;
    @FXML
    private TableColumn<Prenotazione, LocalTime> oraFineColumn;
    @FXML
    private Button aggiungiButton;
    @FXML
    private Button indietroButton;
    @FXML
    private Button modificaButton;
    @FXML
    private Button eliminaButton;
    @FXML
    private TextField aulaField;
    @FXML
    private TextField docenteField;
    @FXML
    private Button ricercaButton;
    @FXML
    private TableColumn<Prenotazione, LocalDate> dataColumn;
    @FXML
    private TableColumn<Prenotazione, String> ricorrenzaColumn;
    @FXML
    private Button logoutButton;
    
    private GestoreAutenticazione gestoreAutenticazione;
    private GestoreDocente gestoreDocente;
    private GestoreAula gestoreAula;
    private GestorePrenotazione gestorePrenotazione;
    

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void aggiungiPrenotazione(ActionEvent event) {
    }

    @FXML
    private void daGestionePrenotazioniAHomepage(ActionEvent event) {
    }

    @FXML
    private void modificaPrenotazione(ActionEvent event) {
    }

    @FXML
    private void eliminaPrenotazione(ActionEvent event) {
    }

    @FXML
    private void ricercaPrenotazioni(ActionEvent event) {
    }
    
    public void setGestori(GestoreAutenticazione ga, GestoreDocente gd, GestoreAula gau, GestorePrenotazione gp){
    }

    @FXML
    private void logout(ActionEvent event) {
    }
}
