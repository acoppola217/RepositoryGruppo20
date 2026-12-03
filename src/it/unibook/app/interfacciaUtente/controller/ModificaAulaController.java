/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unibook.app.interfacciaUtente.controller;

import it.unibook.app.gestori.GestoreAula;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

/**
 * FXML Controller class
 *
 * @author chicc
 */
public class ModificaAulaController implements Initializable {

    @FXML
    private TextField codiceField;
    @FXML
    private TextField nomeField;
    @FXML
    private TextField pianoField;
    @FXML
    private TextField edificioField;
    @FXML
    private TextField capienzaField;
    @FXML
    private Button annullaButton;
    @FXML
    private Button modificaButton;
    
    private GestoreAula gestoreAula;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void inviaModificaAula(ActionEvent event) {
    }

    @FXML
    private void annullaModifica(ActionEvent event) {
    }
    
    public void setGestoreAula(GestoreAula ga){
    }
}
