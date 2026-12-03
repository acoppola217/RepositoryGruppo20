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
public class GestioneAuleController implements Initializable {

    @FXML
    private TableView<Aula> auleeTable;
    @FXML
    private TableColumn<Aula, String> codiceColumn;
    @FXML
    private TableColumn<Aula, String> nomeColumn;
    @FXML
    private TableColumn<Aula, Integer> pianoColumn;
    @FXML
    private TableColumn<Aula, String> edificioColumn;
    @FXML
    private TableColumn<Aula, Integer> capienzaColumn;
    @FXML
    private Button indietroButton;
    @FXML
    private Button aggiungiButton;
    @FXML
    private Button modificaButton;
    @FXML
    private Button eliminaButton;
    @FXML
    private TextField nomeField;
    @FXML
    private TextField codiceField;
    @FXML
    private TextField capienzaField;
    @FXML
    private Button ricercaButton;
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
    private void daGestioneAuleeAHomepage(ActionEvent event) {
    }

    @FXML
    private void aggiungiAula(ActionEvent event) {
    }

    @FXML
    private void modificaAula(ActionEvent event) {
    }

    @FXML
    private void eliminaAula(ActionEvent event) {
    }

    @FXML
    private void ricercaAulee(ActionEvent event) {
    }
    
    public void setGestori(GestoreAutenticazione ga, GestoreDocente gd, GestoreAula gau, GestorePrenotazione gp){
    }

    @FXML
    private void logout(ActionEvent event) {
    }
}
