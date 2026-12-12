    /**
 * @file InserisciPrenotazioneController.java
 * @brief Controller JavaFX per la schermata di inserimento di una nuova prenotazione.
 * 
 * @author gruppo20
 * @date 07 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.interfacciaUtente.controller;

import it.unibook.app.eccezioni.UniBookException;
import it.unibook.app.entita.Aula;
import it.unibook.app.entita.TipoAttivita;
import it.unibook.app.gestori.GestorePrenotazione;
import java.net.URL;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.Locale;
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
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.stage.Window;
import javafx.util.Duration;

/**
 * @class InserisciPrenotazioneController
 * @brief Gestore del modulo di creazione di prenotazioni singole o ricorrenti.
 * @invariant gestorePrenotazione deve essere impostato prima di confermare una prenotazione.
 */
public class InserisciPrenotazioneController implements Initializable {

    @FXML
    private TextField aulaField; ///< Campo di testo per specificare l'aula da prenotare.
    @FXML
    private TextField docenteField; ///< Campo di testo per specificare il docente richiedente.
    @FXML
    private ChoiceBox<TipoAttivita> tipoAttivita; ///< Menu a tendina per selezionare la tipologia di attività.
    @FXML
    private TextField attivitaField; ///< Campo di testo per il nome dell'attività.
    @FXML
    private Button invioButton; ///< Pulsante per confermare e salvare la prenotazione.
    @FXML
    private Button annullaButton; ///< Pulsante per annullare l'inserimento.
    @FXML
    private TextField oraInizio; ///< Campo di testo per l'orario di inizio della prenotazione.
    @FXML
    private DatePicker dataFine; ///< Selettore della data di fine in caso di prenotazione ricorrente.
    @FXML
    private TextField oraFine; ///< Campo di testo per l'orario di fine della prenotazione.
    @FXML
    private CheckBox checkSerie; ///< Casella di spunta per abilitare la creazione di una serie ricorrente.
    @FXML
    private DatePicker data; ///< Selettore della data della prenotazione (o data di inizio serie).
    
    private GestorePrenotazione gestorePrenotazione; ///< Gestore per la logica e la verifica dei conflitti delle prenotazioni.

    /**
     * @brief Inizializza il controller e popola le opzioni della ChoiceBox tipoAttivita.
     * @param[in] url Percorso utilizzato per risolvere i riferimenti relativi all'oggetto radice.
     * @param[in] rb Risorse utilizzate per localizzare l'oggetto radice.
     * @post I controlli del form sono inizializzati e tipoAttivita contiene i valori di TipoAttivita.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        tipoAttivita.getItems().setAll(TipoAttivita.values());
        dataFine.setDisable(true);
         
    }    

    /**
     * @brief Valida i dati inseriti e, previa conferma, registra la prenotazione (singola o ricorrente) nel sistema.
     * @param[in] event Evento generato dal clic sul pulsante invio.
     * @pre gestorePrenotazione non deve essere null.
     * @post Se i dati sono validi, non ci sono sovrapposizioni e l'operatore conferma, la prenotazione (o la serie) viene salvata e la finestra viene chiusa.
     * @post Altrimenti viene mostrato un messaggio di errore e la finestra resta aperta con i dati inseriti.
     * @post Per una serie, la conferma indica il numero di occorrenze e la data dell'ultima.
     */
    @FXML
    private void inviaInserimentoPrenotazione(ActionEvent event) {
        
        String aula = aulaField.getText();
        String docente = docenteField.getText();
        TipoAttivita tipo = tipoAttivita.getValue();
        String nome = attivitaField.getText();
        LocalDate giorno = data.getValue();
        LocalDate termine = dataFine.getValue();
        boolean serie = checkSerie.isSelected();
        String errore = null;

        if (serie && termine == null)
            errore = "Seleziona la data di fine della serie.";
        
        else {
            
            try {
                
                DateTimeFormatter formato = DateTimeFormatter.ofPattern("H:mm");
                String testoInizio = oraInizio.getText().trim();
                String testoFine = oraFine.getText().trim();
                LocalTime inizio = testoInizio.isEmpty() ? null : LocalTime.parse(testoInizio, formato);
                LocalTime fine = testoFine.isEmpty() ? null : LocalTime.parse(testoFine, formato);

                if (serie)
                    gestorePrenotazione.verificaInserimento(aula, docente, tipo, nome, giorno, termine, inizio, fine, LocalDateTime.now());
                else
                    gestorePrenotazione.verificaInserimento(aula, docente, tipo, nome, giorno, inizio, fine, LocalDateTime.now());
                

                Alert conferma = new Alert(Alert.AlertType.CONFIRMATION);
                conferma.initOwner(invioButton.getScene().getWindow());
                conferma.setTitle("UniBook — Conferma");
                conferma.setHeaderText(serie ? "Registrare la serie di prenotazioni?" : "Registrare la prenotazione?");
                
                String riepilogo = "Attività: " + nome.trim() + "\nData: " + giorno.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                if (serie) {
                    long settimane = ChronoUnit.WEEKS.between(giorno, termine);
                    riepilogo += "\nOccorrenze: " + (settimane + 1) + ", l'ultima "
                            + giorno.plusWeeks(settimane).format(DateTimeFormatter.ofPattern("EEEE dd/MM/yyyy", Locale.ITALIAN));
                }
                conferma.setContentText(riepilogo);
                
                conferma.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
                Optional<ButtonType> risposta = conferma.showAndWait();
                
                if (!risposta.isPresent() || risposta.get() != ButtonType.OK)
                    return;
                

                if (serie)
                    gestorePrenotazione.inserisciPrenotazione(aula, docente, tipo, nome, giorno, termine, inizio, fine, LocalDateTime.now());
                else
                    gestorePrenotazione.inserisciPrenotazione(aula, docente, tipo, nome, giorno, inizio, fine, LocalDateTime.now());
                
                
                annullaInserimento(null);
                
            } catch (DateTimeParseException e) {
                
                errore = "Inserisci gli orari nel formato HH:mm (es. 09:00).";
                
            } catch (UniBookException e) {
                
                errore = e.getMessage();
                
            }
        }

        if (errore != null) {
            
            Alert alert = new Alert(Alert.AlertType.ERROR, errore);
            alert.initOwner(invioButton.getScene().getWindow());
            alert.setTitle("UniBook — Errore");
            alert.setHeaderText("Impossibile registrare la prenotazione");
            alert.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            alert.getDialogPane().getStyleClass().add("alert-errore");
            alert.showAndWait();
            
        }
    }

    /**
     * @brief Annulla la creazione della prenotazione e chiude la schermata.
     * @param[in] event Evento generato dal clic sul pulsante annulla.
     * @post Nessuna prenotazione viene registrata.
     */
    @FXML
    private void annullaInserimento(ActionEvent event) {
        
        Scene scene = annullaButton.getScene();
        Parent precedente = (Parent) scene.getRoot().getUserData();
        String titolo = (String) scene.getRoot().getProperties().get("titolo");
        precedente.setOpacity(0.0);
        scene.setRoot(precedente);
        ((Stage) scene.getWindow()).setTitle(titolo);

        FadeTransition fadeIn = new FadeTransition(Duration.millis(220), precedente);
        fadeIn.setFromValue(0.0);
        fadeIn.setToValue(1.0);
        fadeIn.play();

        if (precedente.lookup("#prenotazioniTable") != null)
            ((Button) precedente.lookup("#ricercaButton")).fire();
        
        else {
           
            Label totali = (Label) precedente.lookup("#numPrenotazioniTotaliLabel");
            Label oggi = (Label) precedente.lookup("#numPrenotazioniGiornataLabel");
            if (totali != null && oggi != null) {
                
                totali.setText(String.valueOf(gestorePrenotazione.getPrenotazioniInProgramma(LocalDateTime.now()).size()));
                oggi.setText(String.valueOf(gestorePrenotazione.getPrenotazioniGiornata(LocalDate.now()).size()));
                
            }
            
        }
        
    }

    /**
     * @brief Abilita o disabilita i controlli relativi alla data di fine in base allo stato di checkSerie.
     * @param[in] event Evento generato dalla selezione/deselezione della checkbox checkSerie.
     * @post Il campo dataFine risulta attivo se checkSerie è selezionata, disabilitato altrimenti.
     */
    @FXML
    private void creaSerieRicorrente(ActionEvent event) {
        
        dataFine.setDisable(!checkSerie.isSelected());
        if (!checkSerie.isSelected())
            dataFine.setValue(null);
        
    }
    
    /**
     * @brief Imposta il gestore delle prenotazioni utilizzato dal controller.
     * @param[in] gp Istanza del gestore delle prenotazioni.
     * @pre gp deve essere diverso da null.
     * @post L'attributo interno gestorePrenotazione è inizializzato.
     */
    public void setGestorePrenotazione(GestorePrenotazione gp){
        
        this.gestorePrenotazione = gp;
        
    }
    
    /**
     * @brief Compila in anticipo il form con l'aula selezionata nella homepage e, se presenti, con data e orari della ricerca.
     *
     * Viene chiamato solo quando il form è aperto dal comando "Prenota" della homepage con un'aula selezionata;
     * negli altri casi il form si apre vuoto.
     *
     * @param[in] aula L'aula selezionata nella tabella delle aule disponibili.
     * @param[in] data La data della ricerca, oppure null se non è stata fatta una ricerca.
     * @param[in] oraInizio L'ora di inizio della ricerca, oppure null.
     * @param[in] oraFine L'ora di fine della ricerca, oppure null.
     * @pre aula non è null.
     * @post Il campo aula contiene il codice di aula; data e orari sono compilati se non sono null.
     * @see HomepageController
     */
    public void precompila(Aula aula, LocalDate data, LocalTime oraInizio, LocalTime oraFine){
        
        aulaField.setText(aula.getId());
        if (data != null)
            this.data.setValue(data);
        
        if (oraInizio != null)
            this.oraInizio.setText(oraInizio.toString());
        
        if (oraFine != null)
            this.oraFine.setText(oraFine.toString());
        
    }
    
}