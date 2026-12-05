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
import it.unibook.app.entita.Aula;
import it.unibook.app.entita.Docente;
import it.unibook.app.entita.Prenotazione;
import it.unibook.app.entita.TipoAttivita;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Set;

/**
 * @brief Gestore delle prenotazioni.
 *
 * Si occupa di inserire, modificare, eliminare e cercare le prenotazioni.
 * Controlla che i dati siano corretti e che non ci siano sovrapposizioni tra prenotazioni della stessa aula o dello stesso docente.
 * Gestisce anche le serie di prenotazioni settimanali.
 * Dopo ogni modifica salva i dati nell'archivio.
 */
public class GestorePrenotazione {

    private GestoreDati gestoreDati;  ///< Gestore usato per accedere all'archivio.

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
     * @brief Verifica i dati di una nuova prenotazione singola senza modificare l'archivio.
     *
     * Va chiamato dal controller prima di chiedere la conferma all'operatore.
     * Esegue gli stessi controlli di inserisciPrenotazione, compresa la verifica delle sovrapposizioni.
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
     * @pre adesso non è null.
     * @post L'archivio non viene modificato.
     * 
     * @throws DatiNonValidiException Se un campo è null o vuoto, se oraFine non è successiva a oraInizio,
     *         oppure se data e oraInizio sono precedenti ad adesso.
     * @throws ElementoNonTrovatoException Se l'aula o il docente non esistono oppure sono eliminati.
     * @throws SovrapposizionePrenotazioneException Se nella stessa data esiste una prenotazione della stessa aula
     *         o dello stesso docente il cui intervallo [inizio, fine) si interseca con quello nuovo.
     *
     * @see inserisciPrenotazione(String, String, TipoAttivita, String, LocalDate, LocalTime, LocalTime, LocalDateTime)
     */
    public void verificaInserimento(String codiceAula, String emailDocente, TipoAttivita tipo, String nome, LocalDate data, LocalTime oraInizio, LocalTime oraFine, LocalDateTime adesso) throws DatiNonValidiException, ElementoNonTrovatoException, SovrapposizionePrenotazioneException {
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
     * @pre adesso non è null.
     *
     * @post La nuova prenotazione viene aggiunta all'archivio.
     * @post Le modifiche vengono salvate su file.
     * @post Se il salvataggio su file non va a buon fine, i dati in memoria tornano allo stato precedente l'operazione.
     * 
     * @throws DatiNonValidiException Se un campo è null o vuoto, se oraFine non è successiva a oraInizio,
     *         oppure se data e oraInizio sono precedenti ad adesso.
     * @throws ElementoNonTrovatoException Se l'aula o il docente non esistono oppure sono eliminati.
     * @throws SovrapposizionePrenotazioneException Se nella stessa data esiste una prenotazione della stessa aula
     *         o dello stesso docente il cui intervallo [inizio, fine) si interseca con quello nuovo.
     * @throws ArchivioException Se il salvataggio su file non va a buon fine.
     */
    public void inserisciPrenotazione(String codiceAula, String emailDocente, TipoAttivita tipo, String nome, LocalDate data, LocalTime oraInizio, LocalTime oraFine, LocalDateTime adesso) throws DatiNonValidiException, ElementoNonTrovatoException, SovrapposizionePrenotazioneException, ArchivioException {

        //da implementare

    }
    
    /**
     * @brief Verifica i dati di una nuova serie di prenotazioni settimanali senza modificare l'archivio.
     *
     * Va chiamato dal controller prima di chiedere la conferma all'operatore.
     * Esegue gli stessi controlli dell'inserimento della serie: genera le occorrenze
     * e verifica i dati, la data di termine (non precedente alla prima occorrenza e non oltre un anno)
     * e le sovrapposizioni di ciascuna occorrenza.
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
     * @pre adesso non è null.
     * @post L'archivio non viene modificato.
     * 
     * @throws DatiNonValidiException Se un campo è null o vuoto, se oraFine non è successiva a oraInizio,
     *         se data e oraInizio della prima occorrenza sono precedenti ad adesso,
     *         oppure se dataTermineSerie precede data o è successiva di oltre un anno a data.
     * @throws ElementoNonTrovatoException Se l'aula o il docente non esistono oppure sono eliminati.
     * @throws SovrapposizionePrenotazioneException Se anche una sola occorrenza della serie si sovrappone
     *         a una prenotazione della stessa aula o dello stesso docente.
     *
     * @see inserisciPrenotazione(String, String, TipoAttivita, String, LocalDate, LocalDate, LocalTime, LocalTime, LocalDateTime)
     */
    public void verificaInserimento(String codiceAula, String emailDocente, TipoAttivita tipo, String nome, LocalDate data, LocalDate dataTermineSerie, LocalTime oraInizio, LocalTime oraFine, LocalDateTime adesso) throws DatiNonValidiException, ElementoNonTrovatoException, SovrapposizionePrenotazioneException {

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
     * @pre adesso non è null.
     *
     * @post Tutte le prenotazioni della serie vengono aggiunte all'archivio, oppure non ne viene aggiunta nessuna.
     * @post Le modifiche vengono salvate su file.
     * @post Se il salvataggio su file non va a buon fine, i dati in memoria tornano allo stato precedente l'operazione.
     *
     * @throws DatiNonValidiException Se un campo è null o vuoto, se oraFine non è successiva a oraInizio,
     *         se data e oraInizio della prima occorrenza sono precedenti ad adesso,
     *         oppure se dataTermineSerie precede data o è successiva di oltre un anno a data.
     * @throws ElementoNonTrovatoException Se l'aula o il docente non esistono oppure sono eliminati.
     * @throws SovrapposizionePrenotazioneException Se anche una sola occorrenza della serie si sovrappone
     *         a una prenotazione della stessa aula o dello stesso docente.
     * @throws ArchivioException Se il salvataggio su file non va a buon fine.
     */
    public void inserisciPrenotazione(String codiceAula, String emailDocente, TipoAttivita tipo, String nome, LocalDate data, LocalDate dataTermineSerie, LocalTime oraInizio, LocalTime oraFine, LocalDateTime adesso) throws DatiNonValidiException, ElementoNonTrovatoException, SovrapposizionePrenotazioneException, ArchivioException {

        //da implementare

    }
    
    /**
     * @brief Verifica i nuovi dati di una prenotazione senza modificare l'archivio.
     *
     * Va chiamato dal controller prima di chiedere la conferma all'operatore.
     * Esegue gli stessi controlli di modificaPrenotazione: la prenotazione deve esistere
     * e non essere ancora iniziata, i nuovi dati devono essere validi e non devono esserci
     * sovrapposizioni. Nella verifica delle sovrapposizioni la prenotazione stessa
     * è esclusa dal confronto, perché verrà sostituita dalla nuova versione.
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
     * @pre adesso non è null.
     * @post L'archivio non viene modificato.
     *
     * @throws DatiNonValidiException Se un nuovo dato è null o vuoto, se oraFine non è successiva a oraInizio,
     *         oppure se la nuova data e oraInizio sono precedenti ad adesso.
     * @throws ElementoNonTrovatoException Se non esiste una prenotazione con l'ID indicato,
     *         oppure se la nuova aula o il nuovo docente non esistono o sono eliminati.
     * @throws ModificaNegataException Se la prenotazione è già iniziata, cioè la sua ora di inizio
     *         è precedente o uguale ad adesso.
     * @throws SovrapposizionePrenotazioneException Se i nuovi dati si sovrappongono a un'altra prenotazione
     *         della stessa aula o dello stesso docente.
     *
     * @see modificaPrenotazione
     */
    public void verificaModifica(int id, String codiceAula, String emailDocente, TipoAttivita tipo, String nome, LocalDate data, LocalTime oraInizio, LocalTime oraFine, LocalDateTime adesso) throws DatiNonValidiException, ElementoNonTrovatoException, ModificaNegataException, SovrapposizionePrenotazioneException {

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
     * @pre adesso non è null.
     * @post I dati della prenotazione vengono aggiornati.
     * @post Se apparteneva a una serie, la prenotazione diventa singola.
     * @post Le modifiche vengono salvate su file.
     * @post Se il salvataggio su file non va a buon fine, i dati in memoria tornano allo stato precedente l'operazione.
     *
     * @throws DatiNonValidiException Se un nuovo dato è null o vuoto, se oraFine non è successiva a oraInizio,
     *         oppure se la nuova data e oraInizio sono precedenti ad adesso.
     * @throws ElementoNonTrovatoException Se non esiste una prenotazione con l'ID indicato,
     *         oppure se la nuova aula o il nuovo docente non esistono o sono eliminati.
     * @throws ModificaNegataException Se la prenotazione è già iniziata, cioè la sua ora di inizio
     *         è precedente o uguale ad adesso.
     * @throws SovrapposizionePrenotazioneException Se i nuovi dati si sovrappongono a un'altra prenotazione
     *         della stessa aula o dello stesso docente; la prenotazione stessa è esclusa dal confronto.
     * @throws ArchivioException Se il salvataggio su file non va a buon fine.
     */
    public void modificaPrenotazione(int id, String codiceAula, String emailDocente, TipoAttivita tipo, String nome, LocalDate data, LocalTime oraInizio, LocalTime oraFine, LocalDateTime adesso) throws DatiNonValidiException, ElementoNonTrovatoException, ModificaNegataException, SovrapposizionePrenotazioneException, ArchivioException {

        //da implementare

    }
    
    /**
     * @brief Verifica le modifiche a tutte le occorrenze future di una serie senza modificare l'archivio.
     *
     * Va chiamato dal controller prima di chiedere la conferma all'operatore.
     * Esegue gli stessi controlli di modificaSerieFutura.
     * Nella verifica delle sovrapposizioni le occorrenze future della serie sono escluse
     * dal confronto, perché verranno sostituite dalla nuova versione.
     * Il giorno della settimana delle occorrenze non cambia.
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
     * @pre adesso non è null.
     * @pre Se la prenotazione con l'ID indicato esiste, appartiene a una serie.
     * @post L'archivio non viene modificato.
     * 
     * @throws DatiNonValidiException Se un nuovo dato è null o vuoto, se oraFine non è successiva a oraInizio,
     *         oppure se con il nuovo orario un'occorrenza futura inizierebbe prima di adesso.
     * @throws ElementoNonTrovatoException Se non esiste una prenotazione con l'ID indicato,
     *         oppure se la nuova aula o il nuovo docente non esistono o sono eliminati.
     * @throws ModificaNegataException Se la prenotazione indicata è già iniziata.
     * @throws SovrapposizionePrenotazioneException Se anche una sola occorrenza futura, con i nuovi dati,
     *         si sovrappone a un'altra prenotazione della stessa aula o dello stesso docente.
     *
     * @see modificaSerieFutura
     */
    public void verificaModificaSerie(int id, String codiceAula, String emailDocente, TipoAttivita tipo, String nome, LocalTime oraInizio, LocalTime oraFine, LocalDateTime adesso) throws DatiNonValidiException, ElementoNonTrovatoException, ModificaNegataException, SovrapposizionePrenotazioneException {

        //da implementare

    }

    /**
     * @brief Modifica tutte le occorrenze future della serie a cui appartiene la prenotazione indicata.
     *
     * Le date delle prenotazioni rimangono invariate.
     * Vengono modificate solo le occorrenze della serie che non sono ancora iniziate, compresa quella identificata dall'ID;
     * le occorenze in corso e concluse restano invariate.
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
     * @pre adesso non è null.
     * @pre Se la prenotazione con l'ID indicato esiste, appartiene a una serie.
     *
     * @post Le prenotazioni future della serie vengono aggiornate, oppure nessuna viene modificata.
     * @post Le date delle prenotazioni rimangono invariate.
     * @post Le modifiche vengono salvate su file.
     * @post Se il salvataggio su file non va a buon fine, i dati in memoria tornano allo stato precedente l'operazione.
     * 
     * @throws DatiNonValidiException Se un nuovo dato è null o vuoto, se oraFine non è successiva a oraInizio,
     *         oppure se con il nuovo orario un'occorrenza futura inizierebbe prima di adesso.
     * @throws ElementoNonTrovatoException Se non esiste una prenotazione con l'ID indicato,
     *         oppure se la nuova aula o il nuovo docente non esistono o sono eliminati.
     * @throws ModificaNegataException Se la prenotazione indicata è già iniziata.
     * @throws SovrapposizionePrenotazioneException Se anche una sola occorrenza futura, con i nuovi dati,
     *         si sovrappone a un'altra prenotazione della stessa aula o dello stesso docente;
     *         le occorrenze future della serie sono escluse dal confronto.
     * @throws ArchivioException Se il salvataggio su file non va a buon fine.
     */
    public void modificaSerieFutura(int id, String codiceAula, String emailDocente, TipoAttivita tipo, String nome, LocalTime oraInizio, LocalTime oraFine, LocalDateTime adesso) throws DatiNonValidiException, ElementoNonTrovatoException, ModificaNegataException, SovrapposizionePrenotazioneException, ArchivioException {

        //da implementare

    }

    /**
     * @brief Elimina una singola prenotazione futura.
     *
     * @param[in] id L'ID della prenotazione da eliminare.
     * @param[in] adesso La data e l'ora attuali.
     *
     * @pre adesso non è null.
     *
     * @post La prenotazione viene rimossa dall'archivio.
     * @post Se la prenotazione apparteneva a una serie, le altre occorrenze restano invariate.
     * @post Le modifiche vengono salvate su file.
     * @post Se il salvataggio su file non va a buon fine, i dati in memoria tornano allo stato precedente l'operazione.
     * 
     * @throws ElementoNonTrovatoException Se non esiste una prenotazione con l'ID indicato.
     * @throws CancellazioneNegataException Se la prenotazione è in corso o conclusa, cioè la sua ora di inizio
     *         è precedente o uguale ad adesso.
     * @throws ArchivioException Se il salvataggio su file non va a buon fine.
     */
    public void eliminaPrenotazione(int id, LocalDateTime adesso) throws ElementoNonTrovatoException, CancellazioneNegataException, ArchivioException {

        //da implementare

    }

    /**
     * @brief Elimina  tutte le occorrenze future della serie a cui appartiene la prenotazione indicata.
     *
     * Vengono eliminate la prenotazione selezionata e tutte le occorrenze successive appartenenti alla stessa serie.
     *
     * @param[in] id L'ID di una prenotazione della serie.
     * @param[in] adesso La data e l'ora attuali.
     *
     * @pre adesso non è null.
     * @pre Se la prenotazione con l'ID indicato esiste, appartiene a una serie.
     * @post Le occorrenze future della serie vengono rimosse dall'archivio.
     * @post Le occorrenze in corso e concluse restano invariate
     * @post Le modifiche vengono salvate su file.
     * @post Se il salvataggio su file non va a buon fine, i dati in memoria tornano allo stato precedente l'operazione.
     * 
     * @throws ElementoNonTrovatoException Se non esiste una prenotazione con l'ID indicato.
     * @throws CancellazioneNegataException Se la prenotazione indicata è in corso o conclusa.
     * @throws ArchivioException Se il salvataggio su file non va a buon fine.
     */
    public void eliminaSerieFutura(int id, LocalDateTime adesso) throws ElementoNonTrovatoException, CancellazioneNegataException, ArchivioException {

        //da implementare

    }

    /**
     * @brief Cerca le prenotazioni di un'aula il cui codice contiene il testo indicato.
     *
     * La ricerca è parziale e non distingue tra lettere maiuscole e minuscole.
     * 
     * @param[in] codiceAula Il testo da cercare nel codice dell'aula.
     * @return Le prenotazioni dell'aula, ordinate per data e ora.
     */
    public List<Prenotazione> ricercaPerAula(String codiceAula) {

        //da implementare

    }

    /**
     * @brief Cerca le prenotazioni di un docente la cui e-mail contiene il testo indicato.
     *
     * La ricerca è parziale e non distingue tra lettere maiuscole e minuscole.
     * 
     * @param[in] emailDocente Il testo da cercare nell'e-mail del docente.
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
     * @brief Controlla che nessuna delle prenotazioni candidate si sovrapponga ad altre prenotazioni.
     *
     * Due prenotazioni si sovrappongono se riguardano la stessa aula o lo stesso docente,
     * nello stesso giorno, e i loro intervalli [inizio, fine) si intersecano.
     * Le candidate vengono confrontate con le prenotazioni dell'archivio e tra loro.
     *
     * Le prenotazioni il cui ID è in idEsclusi non vengono considerate nel confronto,
     * perché verranno sostituite dalla nuova versione:
     * - inserimento singolo o di una serie: idEsclusi è vuoto;
     * - modifica di una prenotazione: idEsclusi contiene il suo ID;
     * - modifica di una serie: idEsclusi contiene gli ID delle occorrenze future.
     *
     * @param[in] candidate Le prenotazioni da inserire, oppure la nuova versione di quelle da modificare.
     * @param[in] idEsclusi Gli ID delle prenotazioni da escludere dal confronto.
     *
     * @pre candidate e idEsclusi non sono null.
     * @pre Ogni prenotazione candidata ha aula, docente, data e orario impostati.
     * @post L'archivio non viene modificato.
     * @throws  SovrapposizionePrenotazioneException Se almeno una candidata si sovrappone a una prenotazione
     *         dell'archivio non esclusa o a un'altra candidata; il messaggio elenca tutte le prenotazioni
     *         in conflitto, con data, orario, aula, docente e attività.
     */
    private void verificaConflitti(List<Prenotazione> candidate, Set<Integer> idEsclusi) throws SovrapposizionePrenotazioneException {

        //da implementare

    }
    
    /**
     * @brief Genera le occorrenze settimanali di una serie.
     *
     * Crea una prenotazione per ogni settimana, a partire dalla data della prima occorrenza
     * fino alla data di termine compresa. Tutte le occorrenze hanno lo stesso idSerie,
     * lo stesso orario e la stessa dataTermineSerie, e ognuna è una prenotazione distinta.
     *
     * @param[in] aula L'aula prenotata.
     * @param[in] docente Il docente responsabile.
     * @param[in] tipo Il tipo di attività.
     * @param[in] nome Il nome dell'attività.
     * @param[in] data Il giorno della prima occorrenza.
     * @param[in] dataTermineSerie L'ultimo giorno della serie.
     * @param[in] oraInizio L'ora di inizio.
     * @param[in] oraFine L'ora di fine.
     * @param[in] idSerie L'identificativo della serie, diverso da 0.
     * @return Le occorrenze della serie, ordinate per data.
     *
     * @pre Tutti i parametri non sono null e idSerie è maggiore di 0.
     * @pre dataTermineSerie non precede data.
     * @post L'archivio non viene modificato.
     */
    private List<Prenotazione> generaOccorrenze(Aula aula, Docente docente, TipoAttivita tipo, String nome, LocalDate data, LocalDate dataTermineSerie, LocalTime oraInizio, LocalTime oraFine, int idSerie) {

        //da implementare

    }

    /**
     * @brief Controlla che la data di termine di una serie sia valida.
     *
     * La data di termine non può precedere la data della prima occorrenza
     * né essere successiva di oltre un anno a tale data.
     *
     * @param[in] data Il giorno della prima occorrenza.
     * @param[in] dataTermineSerie L'ultimo giorno della serie.
     *
     * @pre data e dataTermineSerie non sono null.
     * 
     *  @throws DatiNonValidiException Se dataTermineSerie precede data
     *         oppure è successiva di oltre un anno a data.
     */
    private void validaDataTermine(LocalDate data, LocalDate dataTermineSerie) throws DatiNonValidiException {

        //da implementare

    }

    /**
     * @brief Seleziona le prenotazioni future di una serie.
     *
     * Seleziona tutte le occorrenze della stessa serie di p che non sono ancora iniziate.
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
     * @pre adesso non è null.
     * 
     * @throws DatiNonValidiException Se codiceAula, emailDocente o nome sono null o vuoti,
     *         se tipo, data, oraInizio o oraFine sono null, se oraFine non è successiva a oraInizio,
     *         oppure se data e oraInizio sono precedenti ad adesso.
     */
    private void validaDati(String codiceAula, String emailDocente, TipoAttivita tipo, String nome, LocalDate data, LocalTime oraInizio, LocalTime oraFine, LocalDateTime adesso) throws DatiNonValidiException {

        //da implementare

    }

}