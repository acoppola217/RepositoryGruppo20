/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unibook.app.interfacciaUtente.controller;

import it.unibook.app.entita.Docente;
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
public class GestioneDocentiController implements Initializable {

    @FXML
    private TableView<Docente> docentiTable;
    @FXML
    private TableColumn<Docente, String> nomeColumn;
    @FXML
    private TableColumn<Docente, String> cognomeColumn;
    @FXML
    private TableColumn<Docente, String> emailColumn;
    @FXML
    private Button indietroButton;
    @FXML
    private Button aggiungiButton;
    @FXML
    private Button modificaButton;
    @FXML
    private Button eliminaButton;
    @FXML
    private TextField cognomeField;
    @FXML
    private TextField emailField;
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
    private void daGestioneDocentiAHomepage(ActionEvent event) {
    }

    @FXML
    private void aggiungiDocente(ActionEvent event) {
    }

    @FXML
    private void modificaDocente(ActionEvent event) {
    }

    @FXML
    private void eliminaDocente(ActionEvent event) {
    }

    @FXML
    private void ricercaDocenti(ActionEvent event) {
    }
    
    public void setGestori(GestoreAutenticazione ga, GestoreDocente gd, GestoreAula gau, GestorePrenotazione gp){
    }

    @FXML
    private void logout(ActionEvent event) {
    }
}
