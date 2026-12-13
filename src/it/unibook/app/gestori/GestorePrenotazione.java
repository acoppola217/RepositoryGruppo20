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
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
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
        
        this.gestoreDati = gestoreDati;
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
     * 
     * @post L'archivio non viene modificato. 
     *
     * @throws DatiNonValidiException Se un campo obbligatorio è vuoto, l'orario di fine non è successivo a quello di inizio o la prenotazione è nel passato.
     * @throws ElementoNonTrovatoException Se l'aula o il docente indicati non esistono o sono eliminati.
     * @throws SovrapposizionePrenotazioneException Se la prenotazione si sovrappone a un'altra della stessa aula o dello stesso docente.
     */
    public void verificaInserimento(String codiceAula, String emailDocente, TipoAttivita tipo, String nome, LocalDate data, LocalTime oraInizio, LocalTime oraFine, LocalDateTime adesso) throws DatiNonValidiException, ElementoNonTrovatoException, SovrapposizionePrenotazioneException {
        
        validaDati(codiceAula, emailDocente, tipo, nome, data, oraInizio, oraFine, adesso);
        
        Aula aula = this.gestoreDati.getArchivio().getAule().get(codiceAula.trim().toUpperCase());
        if (aula == null || aula.isEliminato()) {
            throw new ElementoNonTrovatoException("Nessuna aula trovata con questo codice");
        }
        
        Docente docente = this.gestoreDati.getArchivio().getDocenti().get(emailDocente.trim().toLowerCase());
        if (docente == null || docente.isEliminato()) {
            throw new ElementoNonTrovatoException("Nessun docente trovato con questa e-mail");
        }
        
        Prenotazione candidata = new Prenotazione(0, 0, aula, docente, tipo, nome.trim(), data, oraInizio, oraFine, null);
        verificaConflitti(Collections.singletonList(candidata), Collections.emptySet());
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
     * @throws DatiNonValidiException Se un campo obbligatorio è vuoto, l'orario di fine non è successivo a quello di inizio o la prenotazione è nel passato.
     * @throws ElementoNonTrovatoException Se l'aula o il docente indicati non esistono o sono eliminati.
     * @throws SovrapposizionePrenotazioneException Se la prenotazione si sovrappone a un'altra della stessa aula o dello stesso docente.
     * @throws ArchivioException Se il salvataggio su file non va a buon fine; l'operazione viene annullata.
     */
    public void inserisciPrenotazione(String codiceAula, String emailDocente, TipoAttivita tipo, String nome, LocalDate data, LocalTime oraInizio, LocalTime oraFine, LocalDateTime adesso) throws DatiNonValidiException, ElementoNonTrovatoException, SovrapposizionePrenotazioneException, ArchivioException {
        
        verificaInserimento(codiceAula, emailDocente, tipo, nome, data, oraInizio, oraFine, adesso);
        
        Aula aula = this.gestoreDati.getArchivio().getAule().get(codiceAula.trim().toUpperCase());
        Docente docente = this.gestoreDati.getArchivio().getDocenti().get(emailDocente.trim().toLowerCase());
        
        int id = this.gestoreDati.getArchivio().nuovoIDPrenotazione();
        Map<Integer, Prenotazione> prenotazioni = this.gestoreDati.getArchivio().getPrenotazioni();
        prenotazioni.put(id, new Prenotazione(id, 0, aula, docente, tipo, nome.trim(), data, oraInizio, oraFine, null));
        
        try {
            this.gestoreDati.salvaArchivio();
        } catch (ArchivioException ex) {
            prenotazioni.remove(id);
            throw ex;
        }
    }
    
    /**
     * @brief Verifica i dati di una nuova serie di prenotazioni settimanali senza modificare l'archivio.
     *
     * Va chiamato dal controller prima di chiedere la conferma all'operatore.
     * Esegue gli stessi controlli di inserisciPrenotazione per le serie: valida i dati
     * e la data di termine, genera le occorrenze settimanali dalla data iniziale fino
     * alla data di termine compresa e verifica che nessuna di esse si sovrapponga
     * ad altre prenotazioni della stessa aula o dello stesso docente.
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
     * @post L'archivio non viene modificato.
     *
     * @throws DatiNonValidiException Se un campo obbligatorio è vuoto, l'orario di fine non è successivo a quello di inizio, la data di termine precede quella iniziale o è successiva di oltre un anno, oppure la prima prenotazione è nel passato.
     * @throws ElementoNonTrovatoException Se l'aula o il docente indicati non esistono o sono eliminati.
     * @throws SovrapposizionePrenotazioneException Se almeno un'occorrenza si sovrappone a un'altra prenotazione della stessa aula o dello stesso docente.
     */
    public void verificaInserimento(String codiceAula, String emailDocente, TipoAttivita tipo, String nome, LocalDate data, LocalDate dataTermineSerie, LocalTime oraInizio, LocalTime oraFine, LocalDateTime adesso) throws DatiNonValidiException, ElementoNonTrovatoException, SovrapposizionePrenotazioneException {
        
        validaDati(codiceAula, emailDocente, tipo, nome, data, oraInizio, oraFine, adesso);
        validaDataTermine(data, dataTermineSerie);
        
        Aula aula = this.gestoreDati.getArchivio().getAule().get(codiceAula.trim().toUpperCase());
        if (aula == null || aula.isEliminato()) {
            throw new ElementoNonTrovatoException("Nessuna aula trovata con questo codice");
        }
        
        Docente docente = this.gestoreDati.getArchivio().getDocenti().get(emailDocente.trim().toLowerCase());
        if (docente == null || docente.isEliminato()) {
            throw new ElementoNonTrovatoException("Nessun docente trovato con questa e-mail");
        }
        
        List<Prenotazione> candidate = generaOccorrenze(aula, docente, tipo, nome.trim(), data, dataTermineSerie, oraInizio, oraFine, 1);
        verificaConflitti(candidate, new HashSet<Integer>());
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
     * @throws DatiNonValidiException Se un campo obbligatorio è vuoto, l'orario di fine non è successivo a quello di inizio, la data di termine precede quella iniziale o è successiva di oltre un anno, oppure la prima prenotazione è nel passato.
     * @throws ElementoNonTrovatoException Se l'aula o il docente indicati non esistono o sono eliminati.
     * @throws SovrapposizionePrenotazioneException Se almeno un'occorrenza si sovrappone a un'altra prenotazione della stessa aula o dello stesso docente; non viene inserita nessuna occorrenza.
     * @throws ArchivioException Se il salvataggio su file non va a buon fine; l'operazione viene annullata.
     */
    public void inserisciPrenotazione(String codiceAula, String emailDocente, TipoAttivita tipo, String nome, LocalDate data, LocalDate dataTermineSerie, LocalTime oraInizio, LocalTime oraFine, LocalDateTime adesso) throws DatiNonValidiException, ElementoNonTrovatoException, SovrapposizionePrenotazioneException, ArchivioException {
        
        verificaInserimento(codiceAula, emailDocente, tipo, nome, data, dataTermineSerie, oraInizio, oraFine, adesso);
        
        Aula aula = this.gestoreDati.getArchivio().getAule().get(codiceAula.trim().toUpperCase());
        Docente docente = this.gestoreDati.getArchivio().getDocenti().get(emailDocente.trim().toLowerCase());
        
        int idSerie = this.gestoreDati.getArchivio().nuovoIDSerie();
        List<Prenotazione> occorrenze = generaOccorrenze(aula, docente, tipo, nome.trim(), data, dataTermineSerie, oraInizio, oraFine, idSerie);
        
        Map<Integer, Prenotazione> prenotazioni = this.gestoreDati.getArchivio().getPrenotazioni();
        List<Integer> inseriti = new ArrayList<>();
        for (Prenotazione o : occorrenze) {
            int id = this.gestoreDati.getArchivio().nuovoIDPrenotazione();
            prenotazioni.put(id, new Prenotazione(id, idSerie, aula, docente, tipo, o.getNome(), o.getData(), oraInizio, oraFine, dataTermineSerie));
            inseriti.add(id);
        }
        
        try {
            this.gestoreDati.salvaArchivio();
        } catch (ArchivioException ex) {
            for (int id : inseriti) {
                prenotazioni.remove(id);
            }
            throw ex;
        }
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
     * 
     * @post L'archivio non viene modificato.
     *
     * @throws DatiNonValidiException Se un campo obbligatorio è vuoto, l'orario di fine non è successivo a quello di inizio o la prenotazione è spostata nel passato.
     * @throws ElementoNonTrovatoException Se la prenotazione non esiste, oppure se l'aula o il docente indicati non esistono o sono eliminati.
     * @throws ModificaNegataException Se la prenotazione è già iniziata, cioè in corso o conclusa.
     * @throws SovrapposizionePrenotazioneException Se la modifica crea una sovrapposizione per la stessa aula o lo stesso docente.
     */
    public void verificaModifica(int id, String codiceAula, String emailDocente, TipoAttivita tipo, String nome, LocalDate data, LocalTime oraInizio, LocalTime oraFine, LocalDateTime adesso) throws DatiNonValidiException, ElementoNonTrovatoException, ModificaNegataException, SovrapposizionePrenotazioneException {
        
        Prenotazione originale = this.gestoreDati.getArchivio().getPrenotazioni().get(id);
        if (originale == null ) {
            throw new ElementoNonTrovatoException("Nessuna prenotazione trovata con questo ID");
        }
        
        if (originale.isIniziata(adesso)) {
            throw new ModificaNegataException("La prenotazione è già iniziata e non può essere modificata");
        }
        
        validaDati(codiceAula, emailDocente, tipo, nome, data, oraInizio, oraFine, adesso);
        
        Aula aula = this.gestoreDati.getArchivio().getAule().get(codiceAula.trim().toUpperCase());
        if (aula == null || aula.isEliminato()) {
            throw new ElementoNonTrovatoException("Nessuna aula trovata con questo codice");
        }
        
        Docente docente = this.gestoreDati.getArchivio().getDocenti().get(emailDocente.trim().toLowerCase());
        if (docente == null || docente.isEliminato()) {
            throw new ElementoNonTrovatoException("Nessun docente trovato con questa e-mail");
        }
        
        Prenotazione candidata = new Prenotazione(0, 0 , aula, docente, tipo, nome.trim(), data, oraInizio, oraFine, null);
        List<Prenotazione> candidate = new ArrayList<>();
        candidate.add(candidata);
        Set<Integer> idEsclusi = new HashSet<>();
        idEsclusi.add(id);
        verificaConflitti(candidate, idEsclusi);
        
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
     *
     * @post I dati della prenotazione vengono aggiornati.
     * @post Se apparteneva a una serie, la prenotazione diventa singola.
     * @post Le modifiche vengono salvate su file.
     * @post Se il salvataggio su file non va a buon fine, i dati in memoria tornano allo stato precedente l'operazione.
     *
     * @throws DatiNonValidiException Se un campo obbligatorio è vuoto, l'orario di fine non è successivo a quello di inizio o la prenotazione è spostata nel passato.
     * @throws ElementoNonTrovatoException Se la prenotazione non esiste, oppure se l'aula o il docente indicati non esistono o sono eliminati.
     * @throws ModificaNegataException Se la prenotazione è già iniziata, cioè in corso o conclusa.
     * @throws SovrapposizionePrenotazioneException Se la modifica crea una sovrapposizione per la stessa aula o lo stesso docente.
     * @throws ArchivioException Se il salvataggio su file non va a buon fine; l'operazione viene annullata.
     */
    public void modificaPrenotazione(int id, String codiceAula, String emailDocente, TipoAttivita tipo, String nome, LocalDate data, LocalTime oraInizio, LocalTime oraFine, LocalDateTime adesso) throws DatiNonValidiException, ElementoNonTrovatoException, ModificaNegataException, SovrapposizionePrenotazioneException, ArchivioException {
        
        verificaModifica(id, codiceAula, emailDocente, tipo, nome, data, oraInizio, oraFine, adesso );
        
        Aula aula = this.gestoreDati.getArchivio().getAule().get(codiceAula.trim().toUpperCase());
        Docente docente = this.gestoreDati.getArchivio().getDocenti().get(emailDocente.trim().toLowerCase());
        
        Map<Integer, Prenotazione> prenotazioni = this.gestoreDati.getArchivio().getPrenotazioni();
        Prenotazione p = prenotazioni.get(id);
        Prenotazione copia = new Prenotazione(p.getId(), p.getIdSerie(), p.getAula(), p.getDocente(), p.getTipo(), p.getNome(), p.getData(), p.getOraInizio(), p.getOraFine(), p.getDataTermineSerie());
        
        p.setAula(aula);
        p.setDocente(docente);
        p.setTipo(tipo);
        p.setNome(nome.trim());
        p.setData(data);
        p.setOraInizio(oraInizio);
        p.setOraFine(oraFine);
        
        if (p.isRicorrente()) {
            p.staccaDallaSerie();
        }

        try {
            this.gestoreDati.salvaArchivio();
        } catch (ArchivioException ex) {
            prenotazioni.put(id, copia);
            throw ex;
        }

    }

    /**
     * @brief Verifica le modifiche a tutte le occorrenze future di una serie senza modificare l'archivio.
     *
     * Va chiamato dal controller prima di chiedere la conferma all'operatore.
     * Esegue gli stessi controlli di modificaSerieFutura: la prenotazione deve esistere,
     * appartenere a una serie e non essere ancora iniziata; i nuovi dati devono essere validi
     * per ciascuna occorrenza futura e nessuna di esse deve sovrapporsi ad altre prenotazioni.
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
     * @pre La prenotazione appartiene a una serie.
     * @pre adesso non è null.
     * 
     * @post L'archivio non viene modificato.
     *
     * @throws DatiNonValidiException Se un campo obbligatorio è vuoto, l'orario di fine non è successivo a quello di inizio, oppure con la nuova ora di inizio una delle occorrenze da modificare risulterebbe precedente ad adesso. 
     * @throws ElementoNonTrovatoException Se la prenotazione non esiste, oppure se l'aula o il docente indicati non esistono o sono eliminati.
     * @throws ModificaNegataException Se la prenotazione selezionata è già iniziata, cioè in corso o conclusa.
     * @throws SovrapposizionePrenotazioneException Se almeno un'occorrenza futura modificata si sovrappone a un'altra prenotazione della stessa aula o dello stesso docente.
     */
    public void verificaModificaSerie(int id, String codiceAula, String emailDocente, TipoAttivita tipo, String nome, LocalTime oraInizio, LocalTime oraFine, LocalDateTime adesso) throws DatiNonValidiException, ElementoNonTrovatoException, ModificaNegataException, SovrapposizionePrenotazioneException {
        
        Prenotazione selezionata = this.gestoreDati.getArchivio().getPrenotazioni().get(id);
        if (selezionata == null) {
            throw new ElementoNonTrovatoException("Nessuna prenotazione trovata con questo ID");
        }
        
        if (selezionata.isIniziata(adesso)) {
            throw new ModificaNegataException("La prenotazione è già iniziata e non può essere modificata");
        }
        
        List<Prenotazione> future = selezionaFuture(selezionata, adesso);
        for (Prenotazione f : future) {
            validaDati(codiceAula, emailDocente, tipo, nome, f.getData(), oraInizio, oraFine, adesso);
        }

        Aula aula = this.gestoreDati.getArchivio().getAule().get(codiceAula.trim().toUpperCase());
        if (aula == null || aula.isEliminato()) {
            throw new ElementoNonTrovatoException("Nessuna aula trovata con questo codice");
        }

        Docente docente = this.gestoreDati.getArchivio().getDocenti().get(emailDocente.trim().toLowerCase());
        if (docente == null || docente.isEliminato()) {
            throw new ElementoNonTrovatoException("Nessun docente trovato con questa e-mail");
        }

        List<Prenotazione> candidate = new ArrayList<>();
        Set<Integer> idEsclusi = new HashSet<>();
        for (Prenotazione f : future) {
            candidate.add(new Prenotazione(f.getId(), f.getIdSerie(), aula, docente, tipo, nome.trim(), f.getData(), oraInizio, oraFine, f.getDataTermineSerie()));
            idEsclusi.add(f.getId());
        }
        verificaConflitti(candidate, idEsclusi);

    }

    /**
     * @brief Modifica tutte le occorrenze future della serie a cui appartiene la prenotazione indicata.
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
     * @pre La prenotazione appartiene a una serie.
     * @pre adesso non è null.
     * 
     * @post Le prenotazioni future della serie vengono aggiornate, oppure nessuna viene modificata.
     * @post Le date delle prenotazioni rimangono invariate.
     * @post Le modifiche vengono salvate su file.
     * @post Se il salvataggio su file non va a buon fine, i dati in memoria tornano allo stato precedente l'operazione.
     *
     * @throws DatiNonValidiException Se un campo obbligatorio è vuoto, l'orario di fine non è successivo a quello di inizio, oppure con la nuova ora di inizio una delle occorrenze da modificare risulterebbe precedente ad adesso.
     * @throws ElementoNonTrovatoException Se la prenotazione non esiste, oppure se l'aula o il docente indicati non esistono o sono eliminati.
     * @throws ModificaNegataException Se la prenotazione selezionata è già iniziata, cioè in corso o conclusa.
     * @throws SovrapposizionePrenotazioneException Se almeno una modifica crea una sovrapposizione per la stessa aula o lo stesso docente; non viene modificata nessuna prenotazione.
     * @throws ArchivioException Se il salvataggio su file non va a buon fine; l'operazione viene annullata.
     */
    public void modificaSerieFutura(int id, String codiceAula, String emailDocente, TipoAttivita tipo, String nome, LocalTime oraInizio, LocalTime oraFine, LocalDateTime adesso) throws DatiNonValidiException, ElementoNonTrovatoException, ModificaNegataException, SovrapposizionePrenotazioneException, ArchivioException {
        
        verificaModificaSerie(id, codiceAula, emailDocente, tipo, nome, oraInizio, oraFine, adesso);

        Aula aula = this.gestoreDati.getArchivio().getAule().get(codiceAula.trim().toUpperCase());
        Docente docente = this.gestoreDati.getArchivio().getDocenti().get(emailDocente.trim().toLowerCase());

        Map<Integer, Prenotazione> prenotazioni = this.gestoreDati.getArchivio().getPrenotazioni();
        List<Prenotazione> future = selezionaFuture(prenotazioni.get(id), adesso);
        List<Prenotazione> copie = new ArrayList<>();
        
        for (Prenotazione f : future) {
            copie.add(new Prenotazione(f.getId(), f.getIdSerie(), f.getAula(), f.getDocente(), f.getTipo(), f.getNome(), f.getData(), f.getOraInizio(), f.getOraFine(), f.getDataTermineSerie()));
            f.setAula(aula);
            f.setDocente(docente);
            f.setTipo(tipo);
            f.setNome(nome.trim());
            f.setOraInizio(oraInizio);
            f.setOraFine(oraFine);
        }

        try {
            this.gestoreDati.salvaArchivio();
        } catch (ArchivioException ex) {
            for (Prenotazione c : copie) {
                prenotazioni.put(c.getId(), c);
            }
            throw ex;
        }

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
     * @post Le modifiche vengono salvate su file.
     * @post Se il salvataggio su file non va a buon fine, i dati in memoria tornano allo stato precedente l'operazione.
     *
     * @throws ElementoNonTrovatoException Se la prenotazione non esiste.
     * @throws CancellazioneNegataException Se la prenotazione selezionata è in corso o conclusa.
     * @throws ArchivioException Se il salvataggio su file non va a buon fine; l'operazione viene annullata.
     */
    public void eliminaPrenotazione(int id, LocalDateTime adesso) throws ElementoNonTrovatoException, CancellazioneNegataException, ArchivioException {
        
        Map<Integer, Prenotazione> prenotazioni = this.gestoreDati.getArchivio().getPrenotazioni();
        Prenotazione p = prenotazioni.get(id);
        if (p == null) {
            throw new ElementoNonTrovatoException("Nessuna prenotazione trovata con questo ID");
        }

        if (p.isIniziata(adesso)) {
            throw new CancellazioneNegataException("La prenotazione è in corso o conclusa e non può essere eliminata");
        }

        prenotazioni.remove(id);

        try {
            this.gestoreDati.salvaArchivio();
        } catch (ArchivioException ex) {
            prenotazioni.put(id, p);
            throw ex;
        }

    }

    /**
     * @brief Elimina tutte le occorrenze future della serie a cui appartiene la prenotazione indicata.
     *
     * Vengono eliminate tutte le occorrenze della serie che non sono ancora iniziate, compresa quella identificata dall'ID.
     *
     * @param[in] id L'ID di una prenotazione della serie.
     * @param[in] adesso La data e l'ora attuali.
     *
     * @pre La prenotazione appartiene a una serie.
     * @pre adesso non è null.
     *
     * @post Le prenotazioni future della serie vengono rimosse dall'archivio.
     * @post Le modifiche vengono salvate su file.
     * @post Se il salvataggio su file non va a buon fine, i dati in memoria tornano allo stato precedente l'operazione.
     *
     * @throws ElementoNonTrovatoException Se la prenotazione non esiste.
     * @throws CancellazioneNegataException Se la prenotazione selezionata è in corso o conclusa.
     * @throws ArchivioException Se il salvataggio su file non va a buon fine; l'operazione viene annullata.
     */
    public void eliminaSerieFutura(int id, LocalDateTime adesso) throws ElementoNonTrovatoException, CancellazioneNegataException, ArchivioException {
        
        Map<Integer, Prenotazione> prenotazioni = this.gestoreDati.getArchivio().getPrenotazioni();
        Prenotazione p = prenotazioni.get(id);
        if (p == null) {
            throw new ElementoNonTrovatoException("Nessuna prenotazione trovata con questo ID");
        }

        if (p.isIniziata(adesso)) {
            throw new CancellazioneNegataException("La prenotazione è in corso o conclusa e non può essere eliminata");
        }

        List<Prenotazione> future = selezionaFuture(p, adesso);
        for (Prenotazione f : future) {
            prenotazioni.remove(f.getId());
        }

        try {
            this.gestoreDati.salvaArchivio();
        } catch (ArchivioException ex) {
            for (Prenotazione f : future) {
                prenotazioni.put(f.getId(), f);
            }
            throw ex;
        }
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
        
        String cercato = codiceAula.trim().toLowerCase();
        List<Prenotazione> risultato = new ArrayList<>();

        for (Prenotazione p : getPrenotazioniInProgramma(LocalDateTime.now())) {
            if (p.getAula().getId().toLowerCase().contains(cercato)) {
                risultato.add(p);
            }
        }
        return risultato;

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
        
        String cercato = emailDocente.trim().toLowerCase();
        List<Prenotazione> risultato = new ArrayList<>();

        for (Prenotazione p : getPrenotazioniInProgramma(LocalDateTime.now())) {
            if (p.getDocente().getEmail().contains(cercato)) {
                risultato.add(p);
            }
        }
        return risultato;

    }

    /**
     * @brief Restituisce tutte le prenotazioni presenti nell'archivio.
     *
     * @return Tutte le prenotazioni, ordinate per data e ora.
     */
    public List<Prenotazione> getPrenotazioniTotali() {
        
        List<Prenotazione> risultato = new ArrayList<>(this.gestoreDati.getArchivio().getPrenotazioni().values());
        Collections.sort(risultato);
        return risultato;

    }

    /**
     * @brief Restituisce le prenotazioni di un determinato giorno.
     *
     * @param[in] data Il giorno da cercare.
     * @return Le prenotazioni del giorno, ordinate per ora.
     */
    public List<Prenotazione> getPrenotazioniGiornata(LocalDate data) {
        
        List<Prenotazione> risultato = new ArrayList<>();

        for (Prenotazione p : getPrenotazioniTotali()) {
            if (p.getData().equals(data)) {
                risultato.add(p);
            }
        }
        return risultato;

    }

    /**
     * @brief Restituisce le prenotazioni non ancora terminate.
     *
     * @param[in] adesso La data e l'ora attuali.
     * @return Le prenotazioni non ancora concluse, ordinate per data e ora.
     */
    public List<Prenotazione> getPrenotazioniInProgramma(LocalDateTime adesso) {
        
        List<Prenotazione> risultato = new ArrayList<>();

        for (Prenotazione p : getPrenotazioniTotali()) {
            if (!p.isConclusa(adesso)) {
                risultato.add(p);
            }
        }
        return risultato;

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
     * @post Se esiste almeno una sovrapposizione viene lanciata SovrapposizionePrenotazioneException,
     *              il cui messaggio elenca tutte le prenotazioni in conflitto indicando per ciascuna
     *              data, orario, aula, docente e attività.
     *
     * @throws SovrapposizionePrenotazioneException Se almeno una candidata si sovrappone a un'altra candidata o a una prenotazione non esclusa dell'archivio, per la stessa aula o lo stesso docente.
     */
    private void verificaConflitti(List<Prenotazione> candidate, Set<Integer> idEsclusi) throws SovrapposizionePrenotazioneException {
        
        Set<String> conflitti = new LinkedHashSet<>();

        for (int i = 0; i < candidate.size(); i++) {
            Prenotazione c = candidate.get(i);

            for (Prenotazione p : this.gestoreDati.getArchivio().getPrenotazioni().values()) {
                if (!idEsclusi.contains(p.getId()) && c.siSovrappone(p)) {
                    conflitti.add(p.toString());
                }
            }

            for (int j = i + 1; j < candidate.size(); j++) {
                if (c.siSovrappone(candidate.get(j))) {
                    conflitti.add(c.toString());
                    conflitti.add(candidate.get(j).toString());
                }
            }
        }

        if (!conflitti.isEmpty()) {
            StringBuilder messaggio = new StringBuilder("La prenotazione si sovrappone a:");
            for (String s : conflitti) {
                messaggio.append("\n").append(s);
            }
            throw new SovrapposizionePrenotazioneException(messaggio.toString());
        }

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
        
        List<Prenotazione> occorrenze = new ArrayList<>();

        for (LocalDate giorno = data; !giorno.isAfter(dataTermineSerie); giorno = giorno.plusWeeks(1)) {
            occorrenze.add(new Prenotazione(0, idSerie, aula, docente, tipo, nome, giorno, oraInizio, oraFine, dataTermineSerie));
        }
        return occorrenze;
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
     * @pre data non è null.
     *
     * @throws DatiNonValidiException Se la data di termine precede quella iniziale o è successiva di oltre un anno.
     */
    private void validaDataTermine(LocalDate data, LocalDate dataTermineSerie) throws DatiNonValidiException {
        
        if (dataTermineSerie == null) {
            throw new DatiNonValidiException("La data di termine della serie è obbligatoria");
        }
        
        if (dataTermineSerie.isBefore(data)) {
            throw new DatiNonValidiException("La data di termine della serie non può precedere la data iniziale");
        }

        if (dataTermineSerie.isAfter(data.plusYears(1))) {
            throw new DatiNonValidiException("La serie non può durare più di un anno");
        }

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
        
        List<Prenotazione> future = new ArrayList<>();

        for (Prenotazione q : this.gestoreDati.getArchivio().getPrenotazioni().values()) {
            if ((q.equals(p) || p.appartieneSerie(q)) && !q.isIniziata(adesso)) {
                future.add(q);
            }
        }
        Collections.sort(future);
        return future;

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
     * @throws DatiNonValidiException Se un campo obbligatorio è vuoto, l'orario di fine non è successivo a quello di inizio o la prenotazione è nel passato.
     */
    private void validaDati(String codiceAula, String emailDocente, TipoAttivita tipo, String nome, LocalDate data, LocalTime oraInizio, LocalTime oraFine, LocalDateTime adesso) throws DatiNonValidiException {
        
        if (codiceAula == null || codiceAula.trim().isEmpty())
            
            throw new DatiNonValidiException("Il codice dell'aula è obbligatorio");
        
        if (emailDocente == null || emailDocente.trim().isEmpty())
            
            throw new DatiNonValidiException("L'e-mail del docente è obbligatoria");
        
        if (tipo == null)
            
            throw new DatiNonValidiException("Il tipo di attività è obbligatorio");
        
        if (nome == null || nome.trim().isEmpty())
            
            throw new DatiNonValidiException("La denominazione dell'attività è obbligatoria");
        
        if (data == null)
            
            throw new DatiNonValidiException("La data è obbligatoria");
        
        if (oraInizio == null)
            
            throw new DatiNonValidiException("L'ora di inizio è obbligatoria");
        
        if (oraFine == null)
            
            throw new DatiNonValidiException("L'ora di fine è obbligatoria");
        
        if (!oraFine.isAfter(oraInizio)) {
            throw new DatiNonValidiException("L'orario di fine deve essere successivo a quello di inizio");
        }
        
        if (LocalDateTime.of(data, oraInizio).isBefore(adesso)) {
            throw new DatiNonValidiException("Non è possibile prenotare nel passato");
        }

    }

}