/**
 * @file GestorePrenotazione.java
 *
 * @brief Gestisce le prenotazioni delle aule.
 *
 * @author gruppo20
 * @date 07 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.gestori;

import it.unibook.app.archivio.GestoreDati;
import it.unibook.app.eccezioni.*;
import it.unibook.app.entita.Prenotazione;
import it.unibook.app.entita.TipoAttivita;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

/**
 * @brief Gestisce le operazioni sulle prenotazioni.
 * Si occupa di inserire, modificare, eliminare e cercare le prenotazioni. 
 * Controlla anche i dati inseriti e le eventuali sovrapposizioni.
 * Dopo le modifiche salva i dati tramite GestoreDati.
 */
public class GestorePrenotazione {

    private GestoreDati gestoreDati;

    /**
     * @brief Crea un nuovo gestore delle prenotazioni.
     * @param[in] gestoreDati Il gestore dei dati da utilizzare.
     */
    public GestorePrenotazione(GestoreDati gestoreDati) {

        //da implementare

    }

    /**
     * @brief Inserisce una nuova prenotazione singola.
     * @param[in] codiceAula Il codice dell'aula.
     * @param[in] emailDocente L'e-mail del docente.
     * @param[in] tipo Il tipo di attività.
     * @param[in] nome Il nome dell'attività.
     * @param[in] data Il giorno della prenotazione.
     * @param[in] oraInizio L'ora di inizio.
     * @param[in] oraFine L'ora di fine.
     * @param[in] adesso La data e l'ora attuali.
     * @pre I dati inseriti sono validi e la prenotazione non è nel passato.
     * @pre L'aula e il docente esistono.
     * @pre Non ci sono altre prenotazioni sovrapposte nella stessa aula.
     * @post La prenotazione viene aggiunta all'archivio.
     * @post L'archivio viene salvato su file.
     */
    public void inserisciPrenotazione(String codiceAula, String emailDocente, TipoAttivita tipo, String nome, LocalDate data, LocalTime oraInizio, LocalTime oraFine, LocalDateTime adesso) throws DatiNonValidiException, ElementoNonTrovatoException, SovrapposizionePrenotazioneException, ArchivioException {

        //da implementare

    }

    /**
     * @brief Inserisce una serie di prenotazioni settimanali.
     * Crea una prenotazione ogni settimana, dalla data iniziale fino alla data di termine compresa.
     *
     * @param[in] codiceAula Il codice dell'aula.
     * @param[in] emailDocente L'e-mail del docente.
     * @param[in] tipo Il tipo di attività.
     * @param[in] nome Il nome dell'attività.
     * @param[in] data Il giorno della prima prenotazione.
     * @param[in] dataTermineSerie L'ultimo giorno della serie.
     * @param[in] oraInizio L'ora di inizio.
     * @param[in] oraFine L'ora di fine.
     * @param[in] adesso La data e l'ora attuali.
     * @pre I dati sono validi e la data di termine non precede quella iniziale.
     * @pre L'aula e il docente esistono.
     * @pre Nessuna prenotazione della serie si sovrappone alle altre.
     * @post Tutte le prenotazioni della serie vengono aggiunte all'archivio,
     *       oppure non ne viene aggiunta nessuna.
     * @post L'archivio viene salvato su file.
     */
    public void inserisciPrenotazione(String codiceAula, String emailDocente, TipoAttivita tipo, String nome, LocalDate data, LocalDate dataTermineSerie, LocalTime oraInizio, LocalTime oraFine, LocalDateTime adesso) throws DatiNonValidiException, ElementoNonTrovatoException, SovrapposizionePrenotazioneException, ArchivioException {

        //da implementare

    }

    /**
     * @brief Modifica una prenotazione.
     * Se fa parte di una serie, viene separata dalle altre prenotazioni della serie e diventa singola.
     *
     * @param[in] id L'ID della prenotazione da modificare.
     * @param[in] codiceAula Il nuovo codice dell'aula.
     * @param[in] emailDocente La nuova e-mail del docente.
     * @param[in] tipo Il nuovo tipo di attività.
     * @param[in] nome Il nuovo nome dell'attività.
     * @param[in] data La nuova data.
     * @param[in] oraInizio La nuova ora di inizio.
     * @param[in] oraFine La nuova ora di fine.
     * @param[in] adesso La data e l'ora attuali.
     * @pre La prenotazione esiste e non è ancora iniziata.
     * @pre I nuovi dati sono validi e non ci sono sovrapposizioni.
     * @post La prenotazione viene aggiornata e l'archivio viene salvato.
     */
    public void modificaPrenotazione(int id, String codiceAula, String emailDocente, TipoAttivita tipo, String nome, LocalDate data, LocalTime oraInizio, LocalTime oraFine, LocalDateTime adesso) throws DatiNonValidiException, ElementoNonTrovatoException, ModificaNegataException,SovrapposizionePrenotazioneException, ArchivioException {

        //da implementare

    }

    /**
     * @brief Modifica la prenotazione scelta e tutte le successive della serie. Le date delle prenotazioni rimangono invariate.
     *
     * @param[in] id L'ID di una prenotazione della serie.
     * @param[in] codiceAula Il nuovo codice dell'aula.
     * @param[in] emailDocente La nuova e-mail del docente.
     * @param[in] tipo Il nuovo tipo di attività.
     * @param[in] nome Il nuovo nome dell'attività.
     * @param[in] oraInizio La nuova ora di inizio.
     * @param[in] oraFine La nuova ora di fine.
     * @param[in] adesso La data e l'ora attuali.
     * @pre La prenotazione esiste e le occorrenze da modificare non sono iniziate.
     * @pre I nuovi dati sono validi e non ci sono sovrapposizioni.
     * @post Le prenotazioni future vengono aggiornate, oppure nessuna viene modificata.
     * @post L'archivio viene salvato su file.
     */
    public void modificaSerieFutura(int id, String codiceAula, String emailDocente, TipoAttivita tipo, String nome, LocalTime oraInizio, LocalTime oraFine, LocalDateTime adesso) throws DatiNonValidiException, ElementoNonTrovatoException, ModificaNegataException, SovrapposizionePrenotazioneException, ArchivioException {

        //da implementare

    }

    /**
     * @brief Elimina una prenotazione singola.
     * @param[in] id L'ID della prenotazione da eliminare.
     * @param[in] adesso La data e l'ora attuali.
     * @pre La prenotazione esiste e non è ancora iniziata.
     * @post La prenotazione viene rimossa dall'archivio.
     * @post L'archivio viene salvato su file.
     */
    public void eliminaPrenotazione(int id, LocalDateTime adesso) throws ElementoNonTrovatoException, CancellazioneNegataException, ArchivioException {

        //da implementare

    }

    /**
     * @brief Elimina la prenotazione scelta e tutte le successive della serie.
     * @param[in] id L'ID di una prenotazione della serie.
     * @param[in] adesso La data e l'ora attuali.
     * @pre La prenotazione esiste e non è ancora iniziata.
     * @post Le prenotazioni future della serie vengono rimosse dall'archivio.
     * @post L'archivio viene salvato su file.
     */
    public void eliminaSerieFutura(int id, LocalDateTime adesso) throws ElementoNonTrovatoException, CancellazioneNegataException, ArchivioException {

        //da implementare

    }

    /**
     * @brief Cerca le prenotazioni di un'aula.
     * @param[in] codiceAula Il codice dell'aula.
     * @return Le prenotazioni dell'aula, ordinate per data e ora.
     */
    public List<Prenotazione> ricercaPerAula(String codiceAula){

        //da implementare

    }

    /**
     * @brief Cerca le prenotazioni di un docente.
     * @param[in] emailDocente L'e-mail del docente.
     * @return Le prenotazioni del docente, ordinate per data e ora.
     */
    public List<Prenotazione> ricercaPerDocente(String emailDocente){

        //da implementare

    }

    /**
     * @brief Restituisce tutte le prenotazioni presenti nell'archivio.
     * @return Tutte le prenotazioni, ordinate per data e ora.
     */
    public List<Prenotazione> getPrenotazioniTotali() {

        //da implementare

    }

    /**
     * @brief Restituisce le prenotazioni di un determinato giorno.
     * @param[in] data Il giorno da cercare.
     * @return Le prenotazioni del giorno, ordinate per ora.
     */
    public List<Prenotazione> getPrenotazioniGiornata(LocalDate data) {

        //da implementare

    }

    /**
     * @brief Restituisce le prenotazioni non ancora terminate.
     * @param[in] adesso La data e l'ora attuali.
     * @return Le prenotazioni non ancora concluse, ordinate per data e ora.
     */
    public List<Prenotazione> getPrenotazioniInProgramma(LocalDateTime adesso) {

        //da implementare

    }

    /**
     * @brief Controlla che una prenotazione non si sovrapponga alle altre.
     * @param[in] p La prenotazione da controllare.
     * @pre La prenotazione ha già un'aula, una data e un orario impostati.
     */
    private void verificaConflitti(Prenotazione p) throws SovrapposizionePrenotazioneException {

        //da implementare

    }

    /**
     * @brief Controlla che le prenotazioni di una serie non si sovrappongano alle altre prenotazioni.
     * @param[in] occorrenze Le prenotazioni della serie da controllare.
     */
    private void verificaConflittiSerie(List<Prenotazione> occorrenze) throws SovrapposizionePrenotazioneException {

        //da implementare
    }

    /**
     * @brief Seleziona le prenotazioni future di una serie.
     * @param[in] p Una prenotazione della serie.
     * @param[in] adesso La data e l'ora attuali.
     * @return Le prenotazioni della serie non ancora iniziate, compresa p.
     */
    private List<Prenotazione> selezionaFuture(Prenotazione p, LocalDateTime adesso) {

        //da implementare

    }

    /**
     * @brief Controlla che i dati di una prenotazione siano validi.
     * @param[in] codiceAula Il codice dell'aula.
     * @param[in] emailDocente L'e-mail del docente.
     * @param[in] tipo Il tipo di attività.
     * @param[in] nome Il nome dell'attività.
     * @param[in] data Il giorno della prenotazione.
     * @param[in] oraInizio L'ora di inizio.
     * @param[in] oraFine L'ora di fine.
     * @param[in] adesso La data e l'ora attuali.
     * @pre I dati sono presenti, l'ora di inizio precede quella di fine e la prenotazione non è nel passato.
     */
    private void validaDati(String codiceAula, String emailDocente, TipoAttivita tipo, String nome, LocalDate data, LocalTime oraInizio, LocalTime oraFine, LocalDateTime adesso) throws DatiNonValidiException{

        //da implementare

    }

}
