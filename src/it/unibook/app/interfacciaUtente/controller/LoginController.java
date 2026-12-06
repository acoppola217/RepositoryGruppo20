/**
 * @file LoginController.java
 * @brief Controller JavaFX per la schermata di autenticazione (Login) dell'applicazione UniBook.
 * 
 * @author gruppo20
 * @date 07 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.interfacciaUtente.controller;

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
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

/**
 * @class LoginController
 * @brief Gestore degli eventi dell'interfaccia di accesso al sistema.
 * @invariant I gestori applicativi devono essere inizializzati tramite setGestori() prima di effettuare il login.
 */
public class LoginController implements Initializable {

    @FXML
    private TextField emailField; ///< Campo di testo per l'inserimento dell'indirizzo email dell'utente.
    @FXML
    private PasswordField passwordField; ///< Campo mascherato per l'inserimento della password.
    @FXML
    private Button invioCredenzialiButton; ///< Pulsante per inviare le credenziali e avviare l'autenticazione.
    
    private GestoreAutenticazione gestoreAutenticazione; ///< Gestore responsabile della verifica delle credenziali.
    private GestoreDocente gestoreDocente; ///< Gestore dei docenti da passare alla schermata successiva.
    private GestoreAula gestoreAula; ///< Gestore delle aule da passare alla schermata successiva.
    private GestorePrenotazione gestorePrenotazione; ///< Gestore delle prenotazioni da passare alla schermata successiva.         

    /**
     * @brief Inizializza il controller della vista di login.
     * @param[in] url Percorso utilizzato per risolvere i riferimenti relativi all'oggetto radice.
     * @param[in] rb Risorse utilizzate per localizzare l'oggetto radice.
     * @post I campi di input delle credenziali sono pronti.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    /**
     * @brief Verifica le credenziali inserite e, in caso di esito positivo, apre la Homepage.
     * @param[in] event Evento generato dal clic sul pulsante di invio credenziali.
     * @pre gestoreAutenticazione non deve essere null; emailField e passwordField non devono essere vuoti.
     * @post Se l'autenticazione ha successo, viene caricata la vista Homepage passando i gestori; altrimenti viene mostrato un messaggio di errore.
     * @see HomepageController
     */
    @FXML
    private void invioCredenziali(ActionEvent event) {
    }
    
    /**
     * @brief Inietta i gestori della logica applicativa nel controller di login.
     * @param[in] ga Gestore dell'autenticazione.
     * @param[in] gd Gestore dei docenti.
     * @param[in] gau Gestore delle aule.
     * @param[in] gp Gestore delle prenotazioni.
     * @pre I gestori forniti devono essere istanze valide (non null).
     * @post Gli attributi interni dei gestori sono inizializzati e pronti per essere propagati alla Homepage.
     */
    public void setGestori(GestoreAutenticazione ga, GestoreDocente gd, GestoreAula gau, GestorePrenotazione gp){
    }
    
}
