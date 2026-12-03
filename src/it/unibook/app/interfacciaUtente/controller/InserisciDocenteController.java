/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unibook.app.interfacciaUtente.controller;

import it.unibook.app.gestori.GestoreDocente;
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
public class InserisciDocenteController implements Initializable {

    @FXML
    private Button annullaButton;
    @FXML
    private Button invioButton;
    @FXML
    private TextField nomeField;
    @FXML
    private TextField cognomeField;
    @FXML
    private TextField emailField;
    
    private GestoreDocente gestoreDocente;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void annullaInserimento(ActionEvent event) {
    }

    @FXML
    private void inviaInserimentoDocente(ActionEvent event) {
    }
    
    public void setGestoreDocente(GestoreDocente gd){
    }
}
