/**
 * @file ModificaPrenotazioneController.java
 * @brief Controller JavaFX per la schermata di modifica di una prenotazione esistente.
 * 
 * @author gruppo20
 * @date 07 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.interfacciaUtente.controller;

import com.sun.javafx.stage.StageHelper;
import it.unibook.app.eccezioni.UniBookException;
import it.unibook.app.entita.Prenotazione;
import it.unibook.app.entita.TipoAttivita;
import it.unibook.app.gestori.GestorePrenotazione;
import java.net.URL;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.animation.FadeTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.util.Duration;

/**
 * @class ModificaPrenotazioneController
 * @brief Gestore del modulo di aggiornamento di una prenotazione.
 * @invariant gestorePrenotazione deve essere impostato tramite setGestorePrenotazione() prima di salvare le variazioni.
 */
public class ModificaPrenotazioneController implements Initializable {

    @FXML
    private TextField aulaField; ///< Campo di testo per la modifica dell'aula prenotata.
    @FXML
    private TextField docenteField; ///< Campo di testo per la modifica del docente associato.
    @FXML
    private ChoiceBox<TipoAttivita> tipoAttivita; ///< Menu a tendina per la modifica della tipologia di attività.
    @FXML
    private TextField attivitaField; ///< Campo di testo per la modifica del nome o descrizione dell'attività.
    @FXML
    private DatePicker data; ///< Selettore per la modifica della data della prenotazione.
    @FXML
    private TextField oraInizio; ///< Campo di testo per la modifica dell'orario di inizio.
    @FXML
    private DatePicker dataFine; ///< Selettore per la visualizzazione dell'eventuale data di fine ricorrenza.
    @FXML
    private TextField oraFine; ///< Campo di testo per la modifica dell'orario di fine.
    @FXML
    private Button annullaButton; ///< Pulsante per annullare le modifiche e chiudere il modulo.
    @FXML
    private Button modificaButton; ///< Pulsante per confermare e salvare le modifiche alla prenotazione.
    
    private GestorePrenotazione gestorePrenotazione; ///< Gestore per la logica di aggiornamento e controllo conflitti delle prenotazioni.
    private Prenotazione prenotazione; ///< Prenotazione selezionata nella tabella, di cui si stanno modificando i dati.
    private boolean modificaSerie; ///< true se la modifica riguarda tutte le occorrenze future della serie, false se solo la prenotazione selezionata.
    /**
     * @brief Inizializza il controller e popola le opzioni della ChoiceBox tipoAttivita.
     * @param[in] url Percorso utilizzato per risolvere i riferimenti relativi all'oggetto radice.
     * @param[in] rb Risorse utilizzate per localizzare l'oggetto radice.
     * @post I controlli del modulo sono inizializzati e tipoAttivita contiene i valori di TipoAttivita.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        tipoAttivita.getItems().setAll(TipoAttivita.values());
        dataFine.setDisable(true);
        
    }    

    /**
     * @brief Annulla la modifica della prenotazione e chiude la schermata senza salvare.
     * @param[in] event Evento generato dal clic sul pulsante annulla.
     * @post La prenotazione originale rimane invariata.
     */
    @FXML
    private void annullaModifica(ActionEvent event) {
        
        Parent precedente = (Parent) annullaButton.getUserData();
        String titolo = (String) annullaButton.getProperties().get("titolo");

        Scene scene = annullaButton.getScene();
        precedente.setOpacity(0.0);
        scene.setRoot(precedente);
        ((Stage) scene.getWindow()).setTitle(titolo);

        FadeTransition fadeIn = new FadeTransition(Duration.millis(220), precedente);
        fadeIn.setFromValue(0.0);
        fadeIn.setToValue(1.0);
        fadeIn.play();

        Button cerca = (Button) precedente.lookup("#ricercaButton");
        if (cerca != null)
            cerca.fire();
      
    }

    /**
     * @brief Valida i nuovi dati e, previa conferma, aggiorna la prenotazione o le occorrenze future della serie.
     * Se il form è stato preparato con setPrenotazione usa verificaModifica e modificaPrenotazione,
     * se è stato preparato con setSerieFutura usa verificaModificaSerie e modificaSerieFutura.
     * 
     * @param[in] event Evento generato dal clic sul pulsante modifica.
     * @pre gestorePrenotazione non deve essere null ed è stato chiamato setPrenotazione o setSerieFutura.
     * @post Se i dati sono validi, non ci sono sovrapposizioni e l'operatore conferma, le modifiche vengono salvate e la finestra viene chiusa.
     * @post Altrimenti viene mostrato un messaggio di errore e la finestra resta aperta con i dati inseriti.
     * @see GestionePrenotazioniController
     */
    @FXML
    private void inviaModificaPrenotazione(ActionEvent event) {
        
        int id = prenotazione.getId();
        String aula = aulaField.getText();
        String docente = docenteField.getText();
        TipoAttivita tipo = tipoAttivita.getValue();
        String nome = attivitaField.getText();
        LocalDate giorno = data.getValue();
        String errore = null;

        try {
            
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("H:mm");
            String testoInizio = oraInizio.getText().trim();
            String testoFine = oraFine.getText().trim();
            LocalTime inizio = testoInizio.isEmpty() ? null : LocalTime.parse(testoInizio, formato);
            LocalTime fine = testoFine.isEmpty() ? null : LocalTime.parse(testoFine, formato);

            if (modificaSerie)
                gestorePrenotazione.verificaModificaSerie(id, aula, docente, tipo, nome, inizio, fine, LocalDateTime.now());
            else
                gestorePrenotazione.verificaModifica(id, aula, docente, tipo, nome, giorno, inizio, fine, LocalDateTime.now());
            

            Alert conferma = new Alert(Alert.AlertType.CONFIRMATION);
            conferma.initOwner(modificaButton.getScene().getWindow());
            conferma.setTitle("UniBook — Conferma modifica");
            conferma.setHeaderText(modificaSerie ? "Modificare tutte le occorrenze future?" : "Modificare la prenotazione?");
            conferma.setContentText("Attività: " + nome.trim());
            conferma.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            Optional<ButtonType> risposta = conferma.showAndWait();
            
            if (!risposta.isPresent() || risposta.get() != ButtonType.OK)
                return;

            if (modificaSerie)
                gestorePrenotazione.modificaSerieFutura(id, aula, docente, tipo, nome, inizio, fine, LocalDateTime.now());
            else
                gestorePrenotazione.modificaPrenotazione(id, aula, docente, tipo, nome, giorno, inizio, fine, LocalDateTime.now());
            
            annullaModifica(null);
            
        } catch (DateTimeParseException e) {
            
            errore = "Inserisci gli orari nel formato HH:mm (es. 09:00).";
            
        } catch (UniBookException e) {
            
            errore = e.getMessage();
            
        }

        if (errore != null) {
            
            Alert alert = new Alert(Alert.AlertType.ERROR, errore);
            alert.initOwner(modificaButton.getScene().getWindow());
            alert.setTitle("UniBook — Errore");
            alert.setHeaderText("Impossibile modificare la prenotazione");
            alert.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            alert.getDialogPane().getStyleClass().add("alert-errore");
            alert.showAndWait();
            
        }
    }
    
    /**
     * @brief Inietta il gestore delle prenotazioni nel controller.
     * @param[in] gp Istanza del gestore delle prenotazioni.
     * @pre gp deve essere diverso da null.
     * @post L'attributo interno gestorePrenotazione è inizializzato.
     */
    public void setGestorePrenotazione(GestorePrenotazione gp){
        
        this.gestorePrenotazione = gp;

        for (Stage s : StageHelper.getStages()) {
            
            if (s.isShowing()) {
                
                annullaButton.setUserData(s.getScene().getRoot());
                annullaButton.getProperties().put("titolo", s.getTitle());
                
            }
            
        }
        
    }
    
    /**
     * @brief Prepara il form per modificare solo la prenotazione selezionata.
     *
     * Se la prenotazione appartiene a una serie, dopo la modifica smetterà di farne parte.
     *
     * @param[in] p La prenotazione selezionata nella tabella.
     * @pre p non è null e non è ancora iniziata.
     * @post I campi del form contengono i dati di p e sono tutti modificabili, compresa la data.
     * @post Alla conferma verrà modificata solo p.
     */
    public void setPrenotazione(Prenotazione p){
        
        this.prenotazione = p;
        this.modificaSerie = false;

        aulaField.setText(p.getAula().getId());
        docenteField.setText(p.getDocente().getEmail());
        tipoAttivita.setValue(p.getTipo());
        attivitaField.setText(p.getNome());
        data.setValue(p.getData());
        data.setDisable(false);
        dataFine.setValue(p.getDataTermineSerie());
        oraInizio.setText(p.getOraInizio().toString());
        oraFine.setText(p.getOraFine().toString());
        
    }

    /**
     * @brief Prepara il form per modificare tutte le occorrenze future della serie di p.
     *
     * Il giorno della settimana delle occorrenze non può cambiare.
     *
     * @param[in] p Una prenotazione della serie, selezionata nella tabella.
     * @pre p non è null, appartiene a una serie e non è ancora iniziata.
     * @post I campi del form contengono i dati di p; il campo data non è modificabile.
     * @post Alla conferma verranno modificate tutte le occorrenze future della serie.
     */
    public void setSerieFutura(Prenotazione p){
        
        setPrenotazione(p);
        this.modificaSerie = true;
        data.setDisable(true);
        
    }
}