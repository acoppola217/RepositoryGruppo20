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
 * @brief Gestore delle prenotazioni.
 *
 * Si occupa di inserire, modificare, eliminare e cercare le prenotazioni.
 * Controlla che i dati siano corretti e che non ci siano sovrapposizioni tra prenotazioni della stessa aula.
 * Gestisce anche le serie di prenotazioni settimanali.
 * Dopo ogni modifica salva i dati nell'archivio.
 */
public class GestorePrenotazione {

    private GestoreDati gestoreDati;  /// Gestore usato per accedere all'archivio.

    /**
     * @brief Crea un nuovo gestore delle prenotazioni.
     *
     * @param[in] gestoreDati Il gestore dei dati da utilizzare.
     *
     * @pre gestoreDati non è null.
     */
    public GestorePrenotazione(GestoreDati gestoreDati) {

        //da implementare

    }

    /**
     * @brief Inserisce una nuova prenotazione singola.
     *
     * @param[in] codiceAula Il codice dell'aula.
     * @param[in] emailDocente L'e-mail del docente.
     * @param[in] tipo Il tipo di attività.
     * @param[in] nome Il nome dell'attività.
     * @param[in] data Il giorno della prenotazione.
     * @param[in] oraInizio L'ora di inizio.
     * @param[in] oraFine L'ora di fine.
     * @param[in] adesso La data e l'ora attuali.
     *
     * @pre codiceAula ed emailDocente non sono null né vuoti.
     * @pre tipo, nome, data, oraInizio, oraFine e adesso non sono null.
     * @pre nome non è vuoto.
     * @pre oraInizio precede oraFine.
     * @pre La prenotazione non è nel passato.
     * @pre L'aula e il docente esistono e non sono eliminati.
     * @pre Non ci sono altre prenotazioni sovrapposte nella stessa aula.
     *
     * @post La nuova prenotazione viene aggiunta all'archivio.
     * @post Le modifiche vengono salvate su file.
     * @post Se il salvataggio su file non va a buon fine, i dati in memoria tornano allo stato precedente l'operazione.
     */
    public void inserisciPrenotazione(String codiceAula, String emailDocente, TipoAttivita tipo, String nome, LocalDate data, LocalTime oraInizio, LocalTime oraFine, LocalDateTime adesso) throws DatiNonValidiException, ElementoNonTrovatoException, SovrapposizionePrenotazioneException, ArchivioException {

        //da implementare

    }

    /**
     * @brief Inserisce una serie di prenotazioni settimanali.
     *
     * Crea una prenotazione ogni settimana, dalla data iniziale fino alla data di termine compresa.
     *
     * Se anche una sola occorrenza presenta un problema, nessuna prenotazione della serie viene aggiunta all'archivio.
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
     *
     * @pre codiceAula ed emailDocente non sono null né vuoti.
     * @pre tipo, nome, data, dataTermineSerie, oraInizio, oraFine e adesso non sono null.
     * @pre nome non è vuoto.
     * @pre oraInizio precede oraFine.
     * @pre dataTermineSerie non precede data.
     * @pre La prima prenotazione non è nel passato.
     * @pre L'aula e il docente esistono e non sono eliminati.
     * @pre Nessuna prenotazione della serie si sovrappone alle altre.
     *
     * @post Tutte le prenotazioni della serie vengono aggiunte all'archivio, oppure non ne viene aggiunta nessuna.
     * @post Le modifiche vengono salvate su file.
     * @post Se il salvataggio su file non va a buon fine, i dati in memoria tornano allo stato precedente l'operazione.
     */
    public void inserisciPrenotazione(String codiceAula, String emailDocente, TipoAttivita tipo, String nome, LocalDate data, LocalDate dataTermineSerie, LocalTime oraInizio, LocalTime oraFine, LocalDateTime adesso) throws DatiNonValidiException, ElementoNonTrovatoException, SovrapposizionePrenotazioneException, ArchivioException {

        //da implementare

    }

    /**
     * @brief Modifica una prenotazione.
     *
     * Se la prenotazione fa parte di una serie, viene separata dalle altre prenotazioni della serie e diventa singola.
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
     *
     * @pre La prenotazione esiste e non è ancora iniziata.
     * @pre I nuovi dati sono validi.
     * @pre La nuova aula e il nuovo docente esistono e non sono eliminati.
     * @pre Non ci sono sovrapposizioni con altre prenotazioni.
     *
     * @post I dati della prenotazione vengono aggiornati.
     * @post Se apparteneva a una serie, la prenotazione diventa singola.
     * @post Le modifiche vengono salvate su file.
     * @post Se il salvataggio su file non va a buon fine, i dati in memoria tornano allo stato precedente l'operazione.
     */
    public void modificaPrenotazione(int id, String codiceAula, String emailDocente, TipoAttivita tipo, String nome, LocalDate data, LocalTime oraInizio, LocalTime oraFine, LocalDateTime adesso) throws DatiNonValidiException, ElementoNonTrovatoException, ModificaNegataException, SovrapposizionePrenotazioneException, ArchivioException {

        //da implementare

    }

    /**
     * @brief Modifica la prenotazione scelta e tutte le successive della serie.
     *
     * Le date delle prenotazioni rimangono invariate.
     * Vengono modificate solo le occorrenze della serie che non sono ancora iniziate, compresa quella identificata dall'ID.
     *
     * Se una delle modifiche provoca una sovrapposizione o un altro problema, nessuna prenotazione viene modificata.
     *
     * @param[in] id L'ID di una prenotazione della serie.
     * @param[in] codiceAula Il nuovo codice dell'aula.
     * @param[in] emailDocente La nuova e-mail del docente.
     * @param[in] tipo Il nuovo tipo di attività.
     * @param[in] nome Il nuovo nome dell'attività.
     * @param[in] oraInizio La nuova ora di inizio.
     * @param[in] oraFine La nuova ora di fine.
     * @param[in] adesso La data e l'ora attuali.
     *
     * @pre La prenotazione esiste e appartiene a una serie.
     * @pre La prenotazione scelta e le occorrenze da modificare non sono iniziate.
     * @pre I nuovi dati sono validi.
     * @pre La nuova aula e il nuovo docente esistono e non sono eliminati.
     * @pre Non ci sono sovrapposizioni con altre prenotazioni.
     *
     * @post Le prenotazioni future della serie vengono aggiornate, oppure nessuna viene modificata.
     * @post Le date delle prenotazioni rimangono invariate.
     * @post Le modifiche vengono salvate su file.
     * @post Se il salvataggio su file non va a buon fine, i dati in memoria tornano allo stato precedente l'operazione.
     */
    public void modificaSerieFutura(int id, String codiceAula, String emailDocente, TipoAttivita tipo, String nome, LocalTime oraInizio, LocalTime oraFine, LocalDateTime adesso) throws DatiNonValidiException, ElementoNonTrovatoException, ModificaNegataException, SovrapposizionePrenotazioneException, ArchivioException {

        //da implementare

    }

    /**
     * @brief Elimina una prenotazione singola.
     *
     * @param[in] id L'ID della prenotazione da eliminare.
     * @param[in] adesso La data e l'ora attuali.
     *
     * @pre La prenotazione esiste e non è ancora iniziata.
     *
     * @post La prenotazione viene rimossa dall'archivio.
     * @post Le modifiche vengono salvate su file.
     * @post Se il salvataggio su file non va a buon fine, i dati in memoria tornano allo stato precedente l'operazione.
     */
    public void eliminaPrenotazione(int id, LocalDateTime adesso) throws ElementoNonTrovatoException, CancellazioneNegataException, ArchivioException {

        //da implementare

    }

    /**
     * @brief Elimina la prenotazione scelta e tutte le successive della serie.
     *
     * Vengono eliminate la prenotazione selezionata e tutte le occorrenze successive appartenenti alla stessa serie.
     *
     * @param[in] id L'ID di una prenotazione della serie.
     * @param[in] adesso La data e l'ora attuali.
     *
     * @pre La prenotazione esiste e appartiene a una serie.
     * @pre La prenotazione scelta e le occorrenze da eliminare non sono iniziate.
     *
     * @post Le prenotazioni future della serie vengono rimosse dall'archivio.
     * @post Le modifiche vengono salvate su file.
     * @post Se il salvataggio su file non va a buon fine, i dati in memoria tornano allo stato precedente l'operazione.
     */
    public void eliminaSerieFutura(int id, LocalDateTime adesso) throws ElementoNonTrovatoException, CancellazioneNegataException, ArchivioException {

        //da implementare

    }

    /**
     * @brief Cerca le prenotazioni di un'aula.
     *
     * @param[in] codiceAula Il codice dell'aula.
     * @return Le prenotazioni dell'aula, ordinate per data e ora.
     */
    public List<Prenotazione> ricercaPerAula(String codiceAula) {

        //da implementare

    }

    /**
     * @brief Cerca le prenotazioni di un docente.
     *
     * @param[in] emailDocente L'e-mail del docente.
     * @return Le prenotazioni del docente, ordinate per data e ora.
     */
    public List<Prenotazione> ricercaPerDocente(String emailDocente) {

        //da implementare

    }

    /**
     * @brief Restituisce tutte le prenotazioni presenti nell'archivio.
     *
     * @return Tutte le prenotazioni, ordinate per data e ora.
     */
    public List<Prenotazione> getPrenotazioniTotali() {

        //da implementare

    }

    /**
     * @brief Restituisce le prenotazioni di un determinato giorno.
     *
     * @param[in] data Il giorno da cercare.
     * @return Le prenotazioni del giorno, ordinate per ora.
     */
    public List<Prenotazione> getPrenotazioniGiornata(LocalDate data) {

        //da implementare

    }

    /**
     * @brief Restituisce le prenotazioni non ancora terminate.
     *
     * @param[in] adesso La data e l'ora attuali.
     * @return Le prenotazioni non ancora concluse, ordinate per data e ora.
     */
    public List<Prenotazione> getPrenotazioniInProgramma(LocalDateTime adesso) {

        //da implementare

    }

    /**
     * @brief Controlla che una prenotazione non si sovrapponga alle altre.
     *
     * Verifica che non esistano altre prenotazioni relative alla stessa aula, nello stesso giorno e con una fascia oraria sovrapposta.
     *
     * @param[in] p La prenotazione da controllare.
     *
     * @pre p non è null.
     * @pre La prenotazione ha già un'aula, una data e un orario impostati.
     */
    private void verificaConflitti(Prenotazione p) throws SovrapposizionePrenotazioneException {

        //da implementare

    }

    /**
     * @brief Controlla che le prenotazioni di una serie non si sovrappongano alle altre prenotazioni.
     *
     * Verifica anche che non ci siano sovrapposizioni tra le occorrenze della serie che si sta inserendo.
     *
     * @param[in] occorrenze Le prenotazioni della serie da controllare.
     *
     * @pre occorrenze non è null.
     * @pre La lista contiene le prenotazioni da verificare.
     */
    private void verificaConflittiSerie(List<Prenotazione> occorrenze) throws SovrapposizionePrenotazioneException {

        //da implementare

    }

    /**
     * @brief Seleziona le prenotazioni future di una serie.
     *
     * Seleziona le occorrenze della stessa serie che non sono ancora iniziate, a partire dalla prenotazione indicata.
     *
     * @param[in] p Una prenotazione della serie.
     * @param[in] adesso La data e l'ora attuali.
     * @return Le prenotazioni della serie non ancora iniziate, compresa p.
     *
     * @pre p non è null.
     * @pre adesso non è null.
     */
    private List<Prenotazione> selezionaFuture(Prenotazione p, LocalDateTime adesso) {

        //da implementare

    }

    /**
     * @brief Controlla che i dati di una prenotazione siano validi.
     *
     * Verifica che i dati obbligatori siano presenti, che l'orario sia corretto e che la prenotazione non sia nel passato.
     *
     * @param[in] codiceAula Il codice dell'aula.
     * @param[in] emailDocente L'e-mail del docente.
     * @param[in] tipo Il tipo di attività.
     * @param[in] nome Il nome dell'attività.
     * @param[in] data Il giorno della prenotazione.
     * @param[in] oraInizio L'ora di inizio.
     * @param[in] oraFine L'ora di fine.
     * @param[in] adesso La data e l'ora attuali.
     *
     * @pre codiceAula ed emailDocente non sono null né vuoti.
     * @pre tipo, nome, data, oraInizio, oraFine e adesso non sono null.
     * @pre nome non è vuoto.
     * @pre oraInizio precede oraFine.
     * @pre La prenotazione non è nel passato.
     */
    private void validaDati(String codiceAula, String emailDocente, TipoAttivita tipo, String nome, LocalDate data, LocalTime oraInizio, LocalTime oraFine, LocalDateTime adesso) throws DatiNonValidiException {

        //da implementare

    }

}