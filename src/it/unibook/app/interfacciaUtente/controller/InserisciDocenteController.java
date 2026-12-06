/**
 * @file InserisciDocenteController.java
 * @brief Controller JavaFX per la schermata di inserimento di un nuovo docente.
 * 
 * @author gruppo20
 * @date 07 Dicembre 2026
 * @version 1.0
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
 * @class InserisciDocenteController
 * @brief Gestore del modulo di creazione di un docente.
 * @invariant gestoreDocente deve essere inizializzato tramite setGestoreDocente() prima del salvataggio.
 */
public class InserisciDocenteController implements Initializable {

    @FXML
    private Button annullaButton; ///< Pulsante per annullare l'inserimento e tornare indietro.
    @FXML
    private Button invioButton; ///< Pulsante per confermare la registrazione del docente.
    @FXML
    private TextField nomeField; ///< Campo di testo per il nome del docente.
    @FXML
    private TextField cognomeField; ///< Campo di testo per il cognome del docente.
    @FXML
    private TextField emailField; ///< Campo di testo per l'indirizzo email istituzionale del docente.
    
    private GestoreDocente gestoreDocente; ///< Gestore per la logica di business relativa ai docenti.

    /**
     * @brief Inizializza il controller della vista di inserimento docente.
     * @param[in] url Percorso utilizzato per risolvere i riferimenti relativi all'oggetto radice.
     * @param[in] rb Risorse utilizzate per localizzare l'oggetto radice.
     * @post I componenti grafici del form sono inizializzati.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    /**
     * @brief Interrompe l'operazione di inserimento docente e chiude la vista corrente.
     * @param[in] event Evento generato dal clic sul pulsante annulla.
     * @post Nessun nuovo docente viene registrato nel sistema.
     */
    @FXML
    private void annullaInserimento(ActionEvent event) {
    }

    /**
     * @brief Acquisisce i dati inseriti e, previa conferma, registra il nuovo docente tramite gestoreDocente.
     * @param[in] event Evento generato dal clic sul pulsante invio.
     * @pre gestoreDocente non deve essere null; nome, cognome ed email devono essere validi.
     * @post Il nuovo docente viene salvato in gestoreDocente e la finestra viene chiusa.
     */
    @FXML
    private void inviaInserimentoDocente(ActionEvent event) {
    }
    
    /**
     * @brief Inietta il gestore dei docenti nel controller.
     * @param[in] gd Istanza del gestore dei docenti.
     * @pre gd deve essere diverso da null.
     * @post L'attributo interno gestoreDocente è valorizzato.
     */
    public void setGestoreDocente(GestoreDocente gd){
    }
}
