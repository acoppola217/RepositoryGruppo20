/**
 * @file GestionePrenotazioniController.java
 * @brief Controller JavaFX per la schermata di gestione delle prenotazioni.
 * 
 * @author gruppo20
 * @date 07 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.interfacciaUtente.controller;

import it.unibook.app.eccezioni.ArchivioException;
import it.unibook.app.eccezioni.CancellazioneNegataException;
import it.unibook.app.eccezioni.ElementoNonTrovatoException;
import it.unibook.app.entita.Prenotazione;
import it.unibook.app.entita.TipoAttivita;
import it.unibook.app.gestori.GestoreAula;
import it.unibook.app.gestori.GestoreAutenticazione;
import it.unibook.app.gestori.GestoreDocente;
import it.unibook.app.gestori.GestorePrenotazione;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.animation.FadeTransition;
import javafx.beans.binding.Bindings;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import javafx.util.Duration;

/**
 * @class GestionePrenotazioniController
 * @brief Gestore degli eventi dell'interfaccia grafica per il registro delle prenotazioni.
 * @invariant I riferimenti ai gestori devono essere valorizzati tramite setGestori() prima di operare sui dati.
 */
public class GestionePrenotazioniController implements Initializable {
    
    @FXML
    private TableColumn<Prenotazione, String> idColumn; ///< Colonna relativa all'identificativo univoco della prenotazione.
    @FXML
    private TableView<Prenotazione> prenotazioniTable; ///< Tabella principale contenente l'elenco delle prenotazioni.
    @FXML
    private TableColumn<Prenotazione, String> aulaColumn; ///< Colonna relativa all'aula prenotata.
    @FXML
    private TableColumn<Prenotazione, String> docenteColumn; ///< Colonna relativa al docente associato alla prenotazione.
    @FXML
    private TableColumn<Prenotazione, TipoAttivita> attivitaColumn; ///< Colonna relativa alla tipologia di attività prevista.
    @FXML
    private TableColumn<Prenotazione, String> nomeAttivitaColumn; ///< Colonna relativa alla denominazione specifica dell'attività.
    @FXML
    private TableColumn<Prenotazione, LocalTime> oraInizioColumn; ///< Colonna relativa all'orario di inizio della prenotazione.
    @FXML
    private TableColumn<Prenotazione, LocalTime> oraFineColumn; ///< Colonna relativa all'orario di fine della prenotazione.
    @FXML
    private Button aggiungiButton; ///< Pulsante per aprire la vista di creazione di una nuova prenotazione.
    @FXML
    private Button indietroButton; ///< Pulsante per tornare alla Homepage.
    @FXML
    private Button modificaButton; ///< Pulsante per aprire la vista di modifica della prenotazione selezionata.
    @FXML
    private Button eliminaButton; ///< Pulsante per cancellare la prenotazione selezionata.
    @FXML
    private TextField aulaField; ///< Campo di testo per filtrare le prenotazioni per aula.
    @FXML
    private TextField docenteField; ///< Campo di testo per filtrare le prenotazioni per docente.
    @FXML
    private Button ricercaButton; ///< Pulsante per eseguire la ricerca filtrata delle prenotazioni.
    @FXML
    private TableColumn<Prenotazione, LocalDate> dataColumn; ///< Colonna relativa alla data della prenotazione.
    @FXML
    private TableColumn<Prenotazione, String> ricorrenzaColumn; ///< Colonna indicante l'eventuale ricorrenza della prenotazione.
    @FXML
    private Button logoutButton; ///< Pulsante per disconnettere l'utente corrente.
    
    private GestoreAutenticazione gestoreAutenticazione; ///< Gestore dell'autenticazione utente.
    private GestoreDocente gestoreDocente; ///< Gestore dei docenti.
    private GestoreAula gestoreAula; ///< Gestore delle aule.
    private GestorePrenotazione gestorePrenotazione; ///< Gestore delle prenotazioni.
    

    /**
     * @brief Inizializza il controller alla creazione della scena FXML e configura le colonne della tabella delle prenotazioni.
     * @param[in] url Percorso utilizzato per risolvere i riferimenti relativi all'oggetto radice.
     * @param[in] rb Risorse utilizzate per localizzare l'oggetto radice.
     * @post La colonna della ricorrenza mostra la data dell'ultima occorrenza
     * @post Quando l'operatore scrive in uno dei due campi di ricerca, l'altro viene svuotato.
     * @post I componenti della tabella e i filtri sono inizializzati.
     * @post Quando tutti i campi di ricerca vengono svuotati, la tabella torna a mostrare l'elenco completo.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        idColumn.setCellValueFactory(cellData -> {
            Prenotazione p = cellData.getValue();
            String prefisso = p.isRicorrente() ? "PR" : "PS";
            return new SimpleStringProperty(prefisso + p.getId());
        });

        aulaColumn.setCellValueFactory(cellData -> {
            Prenotazione p = cellData.getValue();
            String testo = (p.getAula() != null)
                    ? p.getAula().getId() + " - " + p.getAula().getNome()
                    : "";
            return new SimpleStringProperty(testo);
        });

        docenteColumn.setCellValueFactory(cellData -> {
            Prenotazione p = cellData.getValue();
            String testo = (p.getDocente() != null)
                    ? p.getDocente().getCognome() + " " + p.getDocente().getNome() + " (" + p.getDocente().getEmail() + ")"
                    : "";
            return new SimpleStringProperty(testo);
        });

        attivitaColumn.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        nomeAttivitaColumn.setCellValueFactory(new PropertyValueFactory<>("nome"));
        
        dataColumn.setCellValueFactory(new PropertyValueFactory<>("data"));
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        dataColumn.setCellFactory(colonna -> new TableCell<Prenotazione, LocalDate>() {
            @Override
            protected void updateItem(LocalDate data, boolean vuota) {
                super.updateItem(data, vuota);
                setText(vuota || data == null ? null : data.format(formatter));
            }
        });

        oraInizioColumn.setCellValueFactory(new PropertyValueFactory<>("oraInizio"));
        oraFineColumn.setCellValueFactory(new PropertyValueFactory<>("oraFine"));

        ricorrenzaColumn.setCellValueFactory(cellData -> {
            Prenotazione p = cellData.getValue();
            if (p.isRicorrente() && p.getDataTermineSerie() != null) {
                long settimane = ChronoUnit.WEEKS.between(p.getData(), p.getDataTermineSerie());
                LocalDate ultima = p.getData().plusWeeks(settimane);
                return new SimpleStringProperty("Fino al " + ultima.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
            }
            return new SimpleStringProperty("Singola");
        });
        
        modificaButton.disableProperty().bind(Bindings.createBooleanBinding(
            () -> {
                Prenotazione p = prenotazioniTable.getSelectionModel().getSelectedItem();
                return p == null || p.isIniziata(LocalDateTime.now());
            },
            prenotazioniTable.getSelectionModel().selectedItemProperty())
        );

        eliminaButton.disableProperty().bind(Bindings.createBooleanBinding(
            () -> {
                Prenotazione p = prenotazioniTable.getSelectionModel().getSelectedItem();
                return p == null || p.isIniziata(LocalDateTime.now());
            },
            prenotazioniTable.getSelectionModel().selectedItemProperty())
        );
        
        aulaField.textProperty().addListener((obs, vecchio, nuovo) -> {
            if (!nuovo.isEmpty()) {
                docenteField.clear();
            } else if (docenteField.getText().isEmpty()) {
                ricercaPrenotazioni(null);
            }
        });
        
        docenteField.textProperty().addListener((obs, vecchio, nuovo) -> {
            if (!nuovo.isEmpty()) {
                aulaField.clear();
            } else if (aulaField.getText().isEmpty()) {
                ricercaPrenotazioni(null);
            }
        });
    }    

    /**
     * @brief Apre la schermata per l'inserimento di una nuova prenotazione nella stessa finestra.
     * @param[in] event Evento generato dal clic sul pulsante aggiungi.
     * @post Viene visualizzata la schermata di inserimento prenotazione nella scena corrente.
     * @see InserisciPrenotazioneController
     */
    @FXML
    private void aggiungiPrenotazione(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/it/unibook/app/interfacciaUtente/view/InserisciPrenotazioneView.fxml"));
            Parent root = loader.load();

            InserisciPrenotazioneController controller = loader.getController();
            controller.setGestorePrenotazione(gestorePrenotazione);

            Scene scene = aggiungiButton.getScene();
            Stage stage = (Stage) scene.getWindow();
            root.setUserData(scene.getRoot());
            root.getProperties().put("titolo", stage.getTitle());
            stage.setTitle("UniBook — Nuova Prenotazione");

            root.setOpacity(0.0);
            scene.setRoot(root);
            stage.setMaximized(true);

            FadeTransition fadeIn = new FadeTransition(Duration.millis(220), root);
            fadeIn.setFromValue(0.0);
            fadeIn.setToValue(1.0);
            fadeIn.play();
        } catch (IOException e) {
            Alert errore = new Alert(Alert.AlertType.ERROR);
            errore.setTitle("UniBook — Errore");
            errore.setHeaderText("Errore di caricamento");
            errore.setContentText("Impossibile aprire la finestra di inserimento prenotazione.");
            errore.initOwner(prenotazioniTable.getScene().getWindow());
            errore.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            errore.getDialogPane().getStyleClass().add("alert-errore");
            errore.showAndWait();
        }
    }

    /**
     * @brief Torna dalla schermata di gestione prenotazioni alla Homepage.
     * @param[in] event Evento generato dal clic sul pulsante indietro.
     * @post La vista attiva viene riportata alla Homepage.
     * @see HomepageController
     */
    @FXML
    private void daGestionePrenotazioniAHomepage(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/it/unibook/app/interfacciaUtente/view/HomepageView.fxml"));
            Parent root = loader.load();

            HomepageController controller = loader.getController();
            controller.setGestori(gestoreAutenticazione, gestoreDocente, gestoreAula, gestorePrenotazione);

            Scene scene = indietroButton.getScene();
            Stage stage = (Stage) scene.getWindow();
            stage.setTitle("UniBook — Homepage");

            root.setOpacity(0.0);
            scene.setRoot(root);
            stage.setMaximized(true);

            FadeTransition fadeIn = new FadeTransition(Duration.millis(220), root);
            fadeIn.setFromValue(0.0);
            fadeIn.setToValue(1.0);
            fadeIn.play();
        } catch (IOException e) {
            Alert errore = new Alert(Alert.AlertType.ERROR);
            errore.setTitle("UniBook — Errore");
            errore.setHeaderText("Errore di navigazione");
            errore.setContentText("Impossibile tornare alla Homepage.");
            errore.initOwner(prenotazioniTable.getScene().getWindow());
            errore.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            errore.getDialogPane().getStyleClass().add("alert-errore");
            errore.showAndWait();
        }
    }

    /**
     * @brief Apre la schermata per la modifica di una prenotazione selezionata nella tabella nella stessa finestra.
     * 
     * Se la prenotazione appartiene a una serie, chiede prima all'operatore se modificare
     * solo l'occorrenza selezionata o tutte le occorrenze future.
     * 
     * @param[in] event Evento generato dal clic sul pulsante modifica.
     * @pre Una prenotazione non ancora iniziata è selezionata in prenotazioniTable.
     * @post Viene visualizzata la schermata di modifica prenotazione, preparata con setPrenotazione oppure, se l'operatore ha scelto tutte le occorrenze future, con setSerieFutura.
     * @see ModificaPrenotazioneController
     */
    @FXML
    private void modificaPrenotazione(ActionEvent event) {
        Prenotazione selezionata = prenotazioniTable.getSelectionModel().getSelectedItem();
        boolean modificaInteraSerie = false;
        
        if (selezionata.isRicorrente()) {
            ButtonType btnSingola = new ButtonType("Solo questa occorrenza");
            ButtonType btnSerie = new ButtonType("Tutte le occorrenze future");
            ButtonType btnAnnulla = new ButtonType("Annulla", ButtonBar.ButtonData.CANCEL_CLOSE);

            Alert scelta = new Alert(Alert.AlertType.CONFIRMATION);
            scelta.setTitle("UniBook — Modifica prenotazione ricorrente");
            scelta.setHeaderText("La prenotazione fa parte di una serie settimanale");
            scelta.setContentText("Vuoi modificare solo questa occorrenza oppure tutte le occorrenze future della serie?");
            scelta.getButtonTypes().setAll(btnSingola, btnSerie, btnAnnulla);
            scelta.initOwner(prenotazioniTable.getScene().getWindow());
            scelta.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());

            Optional<ButtonType> risposta = scelta.showAndWait();
            if (!risposta.isPresent() || risposta.get() == btnAnnulla) {
                return;
            }
            modificaInteraSerie = (risposta.get() == btnSerie);
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/it/unibook/app/interfacciaUtente/view/ModificaPrenotazioneView.fxml"));
            Parent root = loader.load();

            ModificaPrenotazioneController controller = loader.getController();
            controller.setGestorePrenotazione(gestorePrenotazione);
            if (modificaInteraSerie) {
                controller.setSerieFutura(selezionata);
            } else {
                controller.setPrenotazione(selezionata);
            }

            Scene scene = modificaButton.getScene();
            Stage stage = (Stage) scene.getWindow();
            root.setUserData(scene.getRoot());
            root.getProperties().put("titolo", stage.getTitle());
            stage.setTitle("UniBook — Modifica Prenotazione");

            root.setOpacity(0.0);
            scene.setRoot(root);
            stage.setMaximized(true);

            FadeTransition fadeIn = new FadeTransition(Duration.millis(220), root);
            fadeIn.setFromValue(0.0);
            fadeIn.setToValue(1.0);
            fadeIn.play();
        } catch (IOException e) {
            Alert errore = new Alert(Alert.AlertType.ERROR);
            errore.setTitle("UniBook — Errore");
            errore.setHeaderText("Errore di caricamento");
            errore.setContentText("Impossibile aprire la finestra di modifica prenotazione.");
            errore.initOwner(prenotazioniTable.getScene().getWindow());
            errore.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            errore.getDialogPane().getStyleClass().add("alert-errore");
            errore.showAndWait();
        }
    }

    /**
     * @brief Elimina la prenotazione, o le occorrenze future della sua serie, previa conferma.
     * 
     * Se la prenotazione appartiene a una serie, chiede prima all'operatore se eliminare
     * solo l'occorrenza selezionata o tutte le occorrenze future.
     * 
     * @param[in] event Evento generato dal clic sul pulsante elimina.
     * @pre Una prenotazione futura è selezionata in prenotazioniTable.
     * @post Se l'operatore conferma, viene eliminata la prenotazione selezionata tramite eliminaPrenotazione oppure, se ha scelto tutte le occorrenze future, la serie tramite eliminaSerieFutura; la tabella viene aggiornata.
     * @post Se l'operatore annulla, l'archivio resta invariato.
     */
    @FXML
    private void eliminaPrenotazione(ActionEvent event) {
        Prenotazione selezionata = prenotazioniTable.getSelectionModel().getSelectedItem();
        boolean serie = false;
        
        if (selezionata.isRicorrente()) {
        ButtonType btnSingola = new ButtonType("Solo questa occorrenza");
        ButtonType btnSerie = new ButtonType("Tutte le occorrenze future");
        ButtonType btnAnnulla = new ButtonType("Annulla", ButtonBar.ButtonData.CANCEL_CLOSE);

        Alert scelta = new Alert(Alert.AlertType.CONFIRMATION);
        scelta.setTitle("UniBook — Eliminazione prenotazione ricorrente");
        scelta.setHeaderText("La prenotazione fa parte di una serie settimanale");
        scelta.setContentText("Vuoi eliminare solo questa occorrenza oppure tutte le occorrenze future della serie?");
        scelta.getButtonTypes().setAll(btnSingola, btnSerie, btnAnnulla);
        scelta.initOwner(prenotazioniTable.getScene().getWindow());
        scelta.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());

        Optional<ButtonType> risposta = scelta.showAndWait();
        if (!risposta.isPresent() || risposta.get() == btnAnnulla) {
            return;
        }
        serie = (risposta.get() == btnSerie);
        }
        
        Alert conferma = new Alert(Alert.AlertType.CONFIRMATION);
        conferma.setTitle("UniBook — Conferma eliminazione");
        if (serie) {
            conferma.setHeaderText("Eliminare tutte le occorrenze future della serie?");
        } else if (selezionata.isRicorrente()) {
            conferma.setHeaderText("Eliminare solo questa occorrenza?");
        } else {
            conferma.setHeaderText("Eliminare la prenotazione selezionata?");
        }
        conferma.setContentText("Attività: " + selezionata.getNome()
            + "\nData: " + selezionata.getData().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
            + "\nOrario: " + selezionata.getOraInizio() + "-" + selezionata.getOraFine());
        conferma.initOwner(prenotazioniTable.getScene().getWindow());
        conferma.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());

        Optional<ButtonType> ok = conferma.showAndWait();
        if (!ok.isPresent() || ok.get() != ButtonType.OK) {
            return;
        }
        
        try {
            if (serie) {
                gestorePrenotazione.eliminaSerieFutura(selezionata.getId(), LocalDateTime.now());
            } else {
                gestorePrenotazione.eliminaPrenotazione(selezionata.getId(), LocalDateTime.now());
            }
            ricercaPrenotazioni(null);
        } catch (ElementoNonTrovatoException | CancellazioneNegataException | ArchivioException e) {
            Alert errore = new Alert(Alert.AlertType.ERROR);
            errore.setTitle("UniBook — Errore");
            errore.setHeaderText("Impossibile eliminare la prenotazione");
            errore.setContentText(e.getMessage());
            errore.initOwner(prenotazioniTable.getScene().getWindow());
            errore.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            errore.getDialogPane().getStyleClass().add("alert-errore");
            errore.showAndWait();
        }
    }

    /**
     * @brief Filtra l'elenco delle prenotazioni in base all'aula o al docente inseriti.
     * @param[in] event Evento generato dal clic sul pulsante ricerca.
     * @pre gestorePrenotazione deve essere diverso da null.
     * @post prenotazioniTable visualizza esclusivamente le prenotazioni corrispondenti ai criteri.
     * @post Se la ricerca è avviata dall'operatore e non trova risultati, viene mostrato il messaggio "Nessuna prenotazione trovata".
     * @post La tabella mostra solo le prenotazioni non ancora concluse; quelle concluse restano nell'archivio (ED1.12).
     */
    @FXML
    private void ricercaPrenotazioni(ActionEvent event) {
        if (gestorePrenotazione == null) {
            return;
        }

        String filtroAula = (aulaField.getText() != null) ? aulaField.getText().trim() : "";
        String filtroDocente = (docenteField.getText() != null) ? docenteField.getText().trim() : "";
        
        LocalDateTime adesso = LocalDateTime.now();
        List<Prenotazione> risultati;
        if (!filtroAula.isEmpty()) {
            risultati = gestorePrenotazione.ricercaPerAula(filtroAula);
        } else if (!filtroDocente.isEmpty()) {
            risultati = gestorePrenotazione.ricercaPerDocente(filtroDocente);
        } else {
            risultati = gestorePrenotazione.getPrenotazioniTotali();
        }
        risultati.removeIf(p -> p.isConclusa(adesso));

        prenotazioniTable.setItems(FXCollections.observableArrayList(risultati));
        prenotazioniTable.refresh();
        
        if (event != null && risultati.isEmpty() && !(filtroAula.isEmpty() && filtroDocente.isEmpty())) {
            Alert info = new Alert(Alert.AlertType.INFORMATION);
            info.setTitle("UniBook — Ricerca prenotazioni");
            info.setHeaderText("Nessuna prenotazione trovata");
            info.setContentText("Nessuna prenotazione corrisponde al criterio di ricerca.");
            info.initOwner(prenotazioniTable.getScene().getWindow());
            info.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            info.showAndWait();
        }
    }
    
    /**
     * @brief Inietta i gestori applicativi necessari al funzionamento del controller.
     * @param[in] ga Gestore dell'autenticazione.
     * @param[in] gd Gestore dei docenti.
     * @param[in] gau Gestore delle aule.
     * @param[in] gp Gestore delle prenotazioni.
     * @pre I gestori forniti non devono essere null.
     * @post Tutti i riferimenti ai gestori interni sono inizializzati.
     * @post La tabella mostra le prenotazioni non ancora concluse, ordinate per data e ora.
     */
    public void setGestori(GestoreAutenticazione ga, GestoreDocente gd, GestoreAula gau, GestorePrenotazione gp){
        this.gestoreAutenticazione = ga;
        this.gestoreDocente = gd;
        this.gestoreAula = gau;
        this.gestorePrenotazione = gp;

        ricercaPrenotazioni(null);
    }

    /**
     * @brief Disconnette l'utente attivo e reindirizza alla schermata di login.
     * @param[in] event Evento generato dal clic sul pulsante logout.
     * @pre gestoreAutenticazione deve essere inizializzato.
     * @post L'utente viene disconnesso e viene mostrata la schermata di login.
     * @see LoginController
     */
    @FXML
    private void logout(ActionEvent event) {
        if (gestoreAutenticazione != null) {
            gestoreAutenticazione.logout();
        }
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/it/unibook/app/interfacciaUtente/view/LoginView.fxml"));
            Parent root = loader.load();

            LoginController loginController = loader.getController();
            loginController.setGestori(gestoreAutenticazione, gestoreDocente, gestoreAula, gestorePrenotazione);

            Scene scene = logoutButton.getScene();
            Stage stage = (Stage) scene.getWindow();
            stage.setTitle("UniBook — Accesso");

            root.setOpacity(0.0);
            scene.setRoot(root);
            stage.setMaximized(true);

            FadeTransition fadeIn = new FadeTransition(Duration.millis(220), root);
            fadeIn.setFromValue(0.0);
            fadeIn.setToValue(1.0);
            fadeIn.play();
        } catch (IOException e) {
            Alert errore = new Alert(Alert.AlertType.ERROR);
            errore.setTitle("UniBook — Errore");
            errore.setHeaderText("Errore di navigazione");
            errore.setContentText("Impossibile tornare alla schermata di login.");
            errore.initOwner(prenotazioniTable.getScene().getWindow());
            errore.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            errore.getDialogPane().getStyleClass().add("alert-errore");
            errore.showAndWait();
        }
    }
}
