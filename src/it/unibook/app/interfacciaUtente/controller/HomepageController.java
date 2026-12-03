/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unibook.app.interfacciaUtente.controller;

import it.unibook.app.entita.Aula;
import it.unibook.app.gestori.GestoreAula;
import it.unibook.app.gestori.GestoreAutenticazione;
import it.unibook.app.gestori.GestoreDocente;
import it.unibook.app.gestori.GestorePrenotazione;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

/**
 * FXML Controller class
 *
 * @author chicc
 */
public class HomepageController implements Initializable {

    @FXML
    private Button logoutButton;
    @FXML
    private Button gestioneDocentiButton;
    @FXML
    private Button gestioneAuleeButton;
    @FXML
    private Button gestionePrenotazioniButton;
    @FXML
    private Label numDocentiLabel;
    @FXML
    private Label numAuleeLabel;
    @FXML
    private Label numPrenotazioniTotaliLabel;
    @FXML
    private Label numPrenotazioniGiornataLabel;
    @FXML
    private TableView<Aula> auleeDisponibiliTable;
    @FXML
    private TableColumn<Aula, String> codiceField;
    @FXML
    private TableColumn<Aula, String> nomeField;
    @FXML
    private TableColumn<Aula, Integer> pianoField;
    @FXML
    private TableColumn<Aula, String> edificioField;
    @FXML
    private TableColumn<Aula, Integer> capienzaField;
    @FXML
    private DatePicker filtroData;
    @FXML
    private Button ricercaButton;
    @FXML
    private Button prenotaButton;
    @FXML
    private TextField oraInizio;
    @FXML
    private TextField oraFine;
    @FXML
    private Label auleLibereLabel;
    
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
    private void logout(ActionEvent event) {
    }

    @FXML
    private void daHomepageAGestioneDocenti(ActionEvent event) {
    }

    @FXML
    private void daHomepageAGestioneAulee(ActionEvent event) {
    }

    @FXML
    private void daHomepageAGestionePrenotazioni(ActionEvent event) {
    }

    @FXML
    private void ricercaAuleeDisponibili(ActionEvent event) {
    }

    @FXML
    private void vaiAAggiungiPrenotazione(ActionEvent event) {
    }
    
    private void aggiornaRiepilogo(){
    }
    
    public void setGestori(GestoreAutenticazione ga, GestoreDocente gd, GestoreAula gau, GestorePrenotazione gp){
    }
    
    public void mostraAulaDisponibili(List<Aula> aulee, String titolo){
    }
}
