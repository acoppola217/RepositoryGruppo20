/**
 * @file GestoreAula.java
 *
 * @brief Gestisce le operazioni sulle aule.
 *
 * @author gruppo20
 * @date 07 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.gestori;

import it.unibook.app.archivio.GestoreDati;
import it.unibook.app.entita.Aula;
import it.unibook.app.entita.Prenotazione;
import it.unibook.app.eccezioni.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import java.util.List;
import java.util.Set;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.TreeMap;

/**
 * @brief Gestore delle aule.
 *
 * Si occupa di inserire, modificare, eliminare e cercare le aule.
 * Controlla che i dati siano corretti e che le operazioni rispettino le regole del sistema. 
 * Dopo ogni modifica salva i dati nell'archivio.
 */
public class GestoreAula {

    private GestoreDati gestoreDati;  ///< Gestore usato per accedere all'archivio.

    /**
     * @brief Crea il gestore delle aule.
     *
     * @param[in] gestoreDati Gestore utilizzato per accedere all'archivio.
     *
     * @pre gestoreDati non è null.
     */
    public GestoreAula(GestoreDati gestoreDati) {
        this.gestoreDati = gestoreDati;
    }
    
    /**
     * @brief Verifica i dati di una nuova aula senza modificare l'archivio.
     *
     * Va chiamato dal controller prima di chiedere la conferma all'operatore.
     * Esegue gli stessi controlli di inserisciAula.
     *
     * @param[in] codice Codice univoco dell'aula.
     * @param[in] nome Nome dell'aula.
     * @param[in] edificio Edificio in cui si trova.
     * @param[in] piano Piano in cui si trova.
     * @param[in] capienza Numero di posti disponibili.
     *
     * @post L'archivio non viene modificato.
     *
     * @throws DatiNonValidiException Se un campo obbligatorio è vuoto, il codice non ha il formato AL seguito da cifre, 
     *         il piano è negativo o la capienza non è positiva.
     * @throws ElementoDuplicatoException Se esiste già un'aula con lo stesso codice, anche se eliminata.
     */
    public void verificaInserimento(String codice, String nome, String edificio, int piano, int capienza) throws DatiNonValidiException, ElementoDuplicatoException {
        if (codice == null || codice.trim().isEmpty())
            throw new DatiNonValidiException("Il codice è obbligatorio");
        if (nome == null || nome.trim().isEmpty())
            throw new DatiNonValidiException("Il nome è obbligatorio");
        if (edificio == null || edificio.trim().isEmpty())
            throw new DatiNonValidiException("L'edificio è obbligatorio");
        if (piano < 0)
            throw new DatiNonValidiException("Il piano non può essere negativo");
        if (capienza <= 0)
            throw new DatiNonValidiException("La capienza deve essere un numero intero maggiore di zero");
        
        if (!codice.trim().toUpperCase().matches("^AL\\d+$")){
            throw new DatiNonValidiException("Il codice dell'aula deve iniziare con 'AL' seguito da numeri (es. AL01)");
        }
            
        if (this.gestoreDati.getArchivio().getAule().containsKey(codice.trim().toUpperCase())) {
            throw new ElementoDuplicatoException("Esiste già un'aula con questo codice: " + codice);
        }
    }
    
    /**
     * @brief Inserisce una nuova aula nell'archivio.
     *
     * @param[in] codice Codice univoco dell'aula.
     * @param[in] nome Nome dell'aula.
     * @param[in] edificio Edificio in cui si trova.
     * @param[in] piano Piano in cui si trova.
     * @param[in] capienza Numero di posti disponibili.
     * 
     * @post La nuova aula viene aggiunta all'archivio.
     * @post Le modifiche vengono salvate su file.
     * @post Se il salvataggio su file non va a buon fine, i dati in memoria tornano allo stato precedente l'operazione.
     *
     * @throws DatiNonValidiException Se un campo obbligatorio è vuoto, il codice non ha il formato AL seguito da cifre, 
     *         il piano è negativo o la capienza non è positiva.
     * @throws ElementoDuplicatoException Se esiste già un'aula con lo stesso codice, anche se eliminata.
     * @throws ArchivioException Se il salvataggio su file non va a buon fine; l'operazione viene annullata.
     */
    public void inserisciAula(String codice, String nome, String edificio, int piano, int capienza) throws DatiNonValidiException, ElementoDuplicatoException, ArchivioException {
        verificaInserimento(codice,nome,edificio,piano,capienza);
        
        String chiave = codice.trim().toUpperCase();
        TreeMap<String,Aula> aule = this.gestoreDati.getArchivio().getAule();
        aule.put(chiave, new Aula(chiave, nome.trim(), edificio.trim(), piano, capienza));

        try {
            this.gestoreDati.salvaArchivio();
        } catch (ArchivioException ex) {
            aule.remove(chiave);
            throw ex;
        }
    }
    
    /**
     * @brief Verifica i nuovi dati di un'aula esistente senza modificare l'archivio.
     *
     * Va chiamato dal controller prima di chiedere la conferma all'operatore.
     * Esegue gli stessi controlli di modificaAula.
     *
     * @param[in] codice Codice dell'aula da modificare.
     * @param[in] nome Nuovo nome dell'aula.
     * @param[in] edificio Nuovo edificio.
     * @param[in] piano Nuovo piano.
     * @param[in] capienza Nuovo numero di posti.
     *
     * @post L'archivio non viene modificato.
     *
     * @throws DatiNonValidiException Se un campo obbligatorio è vuoto, il piano è negativo o la capienza non è positiva.
     * @throws ElementoNonTrovatoException Se l'aula con il codice specificato non esiste o è eliminata.
     */
    public void verificaModifica(String codice, String nome, String edificio, int piano, int capienza) throws DatiNonValidiException, ElementoNonTrovatoException {
        if (codice == null || codice.trim().isEmpty())
            throw new DatiNonValidiException("Il codice è obbligatorio");
        if (nome == null || nome.trim().isEmpty())
            throw new DatiNonValidiException("Il nome è obbligatorio");
        if (edificio == null || edificio.trim().isEmpty())
            throw new DatiNonValidiException("L'edificio è obbligatorio");
        if (piano < 0)
            throw new DatiNonValidiException("Il piano non può essere negativo");
        if (capienza <= 0)
            throw new DatiNonValidiException("La capienza deve essere un numero intero maggiore di zero");
        
        Aula a = this.gestoreDati.getArchivio().getAule().get(codice.trim().toUpperCase());
        
        if (a == null || a.isEliminato()) {
            throw new ElementoNonTrovatoException("Nessuna aula trovata con questo codice: " + codice);
        }
    }

    /**
     * @brief Modifica i dati di un'aula già presente nell'archivio.
     *
     * Il codice dell'aula non può essere modificato.
     *
     * @param[in] codice Codice dell'aula da modificare.
     * @param[in] nome Nuovo nome dell'aula.
     * @param[in] edificio Nuovo edificio.
     * @param[in] piano Nuovo piano.
     * @param[in] capienza Nuovo numero di posti.
     * 
     * @post I dati dell'aula vengono aggiornati.
     * @post Le modifiche vengono salvate su file.
     * @post Se il salvataggio su file non va a buon fine, i dati in memoria tornano allo stato precedente l'operazione.
     *
     * @throws DatiNonValidiException Se un campo obbligatorio è vuoto, il piano è negativo o la capienza non è positiva.
     * @throws ElementoNonTrovatoException Se l'aula con il codice specificato non esiste o è eliminata.
     * @throws ArchivioException Se il salvataggio su file non va a buon fine; l'operazione viene annullata.
     */
    public void modificaAula(String codice, String nome, String edificio, int piano, int capienza) throws DatiNonValidiException, ElementoNonTrovatoException, ArchivioException {
        verificaModifica(codice,nome,edificio,piano,capienza);
        
        Aula a = this.gestoreDati.getArchivio().getAule().get(codice.trim().toUpperCase());
        String vecchioNome = a.getNome();
        String vecchioEdificio = a.getEdificio();
        int vecchioPiano = a.getPiano();
        int vecchiaCapienza = a.getCapienza();
        
        a.setNome(nome.trim());
        a.setEdificio(edificio.trim());
        a.setPiano(piano);
        a.setCapienza(capienza);
        
        try {
            this.gestoreDati.salvaArchivio();
        } catch (ArchivioException ex) {
            a.setNome(vecchioNome);
            a.setEdificio(vecchioEdificio);
            a.setPiano(vecchioPiano);
            a.setCapienza(vecchiaCapienza);
            throw ex;
        }
    }
    
    /**
     * @brief Verifica che un'aula possa essere eliminata, senza modificare l'archivio.
     *
     * Va chiamato dal controller prima di chiedere la conferma all'operatore.
     * Esegue gli stessi controlli di eliminaAula.
     *
     * @param[in] codice Codice dell'aula da eliminare.
     * @param[in] adesso Data e ora attuali, usate per stabilire quali prenotazioni non sono concluse.
     *
     * @pre adesso non è null.
     * @post L'archivio non viene modificato.
     *
     * @throws ElementoNonTrovatoException Se l'aula con il codice specificato non esiste o è eliminata.
     * @throws CancellazioneNegataException Se l'aula ha prenotazioni in corso o future.
     */
    public void verificaEliminazione(String codice, LocalDateTime adesso) throws ElementoNonTrovatoException, CancellazioneNegataException {
        Aula a = this.gestoreDati.getArchivio().getAule().get(codice.trim().toUpperCase());
        
        if (a == null || a.isEliminato()) {
            throw new ElementoNonTrovatoException("Nessuna aula trovata con questo codice: " + codice);
        }
        
        for (Prenotazione p : this.gestoreDati.getArchivio().getPrenotazioni().values()) {
            if (p.getAula().equals(a) && !p.isConclusa(adesso)) {
                throw new CancellazioneNegataException("L'aula " + codice + " ha prenotazioni in corso o future e non può essere eliminata");
            }
        }
    }
    
    /**
     * @brief Elimina un'aula dall'archivio.
     *
     * L'eliminazione è logica: l'aula rimane nell'archivio per conservare
     * lo storico delle prenotazioni concluse, ma non può più essere prenotata.
     * L'operazione è possibile solo se non ci sono prenotazioni
     * che devono ancora concludersi.
     *
     * @param[in] codice Codice dell'aula da eliminare.
     * @param[in] adesso Data e ora attuali, usate per controllare lo stato delle prenotazioni.
     *
     * @pre codice non è null
     * @pre adesso non è null.
     * 
     * @post L'aula viene segnata come eliminata.
     * @post L'aula rimane nell'archivio per conservare lo storico.
     * @post Le modifiche vengono salvate su file.
     * @post Se il salvataggio su file non va a buon fine, i dati in memoria tornano allo stato precedente l'operazione.
     *
     * @throws ElementoNonTrovatoException Se l'aula con il codice specificato non esiste o è eliminata.
     * @throws CancellazioneNegataException Se l'aula ha prenotazioni in corso o future.
     * @throws ArchivioException Se il salvataggio su file non va a buon fine; l'operazione viene annullata.
     */
    public void eliminaAula(String codice, LocalDateTime adesso) throws ElementoNonTrovatoException, CancellazioneNegataException, ArchivioException {
        verificaEliminazione(codice, adesso);
        
        Aula a = this.gestoreDati.getArchivio().getAule().get(codice.trim().toUpperCase());
        a.setEliminato(true);
        
        try {
            this.gestoreDati.salvaArchivio();
        } catch (ArchivioException ex) {
            a.setEliminato(false);
            throw ex;
        }
    }
    
    /**
     * @brief Cerca le aule il cui nome contiene il testo indicato.
     *
     * La ricerca è parziale e non distingue tra lettere maiuscole e minuscole.
     * Le aule eliminate non vengono restituite.
     *
     * @param[in] testo Testo da cercare; se è vuoto vengono restituite tutte le aule non eliminate.
     * @return La lista delle aule trovate, ordinata per codice; vuota se nessuna aula corrisponde.
     *
     * @pre testo non è null.
     */
    public List<Aula> ricercaPerNome(String testo) {
        String cercato = testo.trim().toLowerCase();
        List<Aula> risultato = new ArrayList<>();

        for (Aula a : getAuleTotali()) {
            if (a.getNome().toLowerCase().contains(cercato)) {
                risultato.add(a);
            }
        }
        return risultato;
    }
    
    /**
     * @brief Cerca le aule il cui codice contiene il testo indicato.
     *
     * La ricerca è parziale e non distingue tra lettere maiuscole e minuscole.
     * Le aule eliminate non vengono restituite.
     *
     * @param[in] testo Testo da cercare; se è vuoto vengono restituite tutte le aule non eliminate.
     * @return La lista delle aule trovate, ordinata per codice; vuota se nessuna aula corrisponde.
     *
     * @pre testo non è null.
     */
    public List<Aula> ricercaPerCodice(String testo) {
        String cercato = testo.trim().toUpperCase();
        List<Aula> risultato = new ArrayList<>();

        for (Aula a : getAuleTotali()) {
            if (a.getId().toUpperCase().contains(cercato)) {
                risultato.add(a);
            }
        }
        return risultato;
    }

    /**
     * @brief Cerca le aule con capienza maggiore o uguale al valore indicato.
     *
     * Le aule eliminate non vengono restituite.
     *
     * @param[in] capienzaMinima Capienza minima richiesta.
     * @return La lista delle aule trovate, ordinata per codice; vuota se nessuna aula corrisponde.
     *
     * @throws DatiNonValidiException Se capienzaMinima non è maggiore di 0.
     */
    public List<Aula> ricercaPerCapienzaMinima(int capienzaMinima) throws DatiNonValidiException {
        List<Aula> risultato = new ArrayList<>();
        if(capienzaMinima<=0){
            throw new DatiNonValidiException("Il valore di capienza minima deve essere un numero maggiore di zero.");
        }

        for (Aula a : getAuleTotali()) {
            if (a.getCapienza()>=capienzaMinima) {
                risultato.add(a);
            }
        }
        return risultato;
    }

    /**
     * @brief Cerca le aule disponibili in una determinata fascia oraria.
     *
     * Un'aula è disponibile se non ha prenotazioni che si sovrappongono alla fascia richiesta. 
     * Le aule eliminate non possono essere prenotate.
     *
     * @param[in] data Giorno in cui cercare le aule.
     * @param[in] oraInizio Ora di inizio della fascia.
     * @param[in] oraFine Ora di fine della fascia.
     *
     * @pre data, oraInizio e oraFine non sono null.
     * 
     * @return La lista delle aule disponibili nella fascia indicata, ordinata per codice.
     *
     * @throws DatiNonValidiException Se un campo obbligatorio è mancante o l'orario di fine non è successivo a quello di inizio.
     */
    public List<Aula> ricercaAuleDisponibili(LocalDate data, LocalTime oraInizio, LocalTime oraFine) throws DatiNonValidiException {
        if (data == null || oraInizio == null || oraFine == null) {
            throw new DatiNonValidiException("Data, ora di inizio e ora di fine sono obbligatori.");
        }
        if (!oraFine.isAfter(oraInizio)) {
            throw new DatiNonValidiException("L'orario di fine deve essere successivo all'orario di inizio.");
        }
        
        List<Aula> disponibili = new ArrayList<>();
        for (Aula a : getAuleTotali()) {
            boolean occupata = false;
            for (Prenotazione p : this.gestoreDati.getArchivio().getPrenotazioni().values()) {
                if (p.getAula().equals(a) && p.getData().equals(data)
                        && oraInizio.isBefore(p.getOraFine()) && p.getOraInizio().isBefore(oraFine)) {
                    occupata = true;
                    break;
                }
            }   
            if (!occupata) {
                disponibili.add(a);
            }
        }
        return disponibili;
    }

    /**
     * @brief Restituisce tutte le aule non eliminate.
     * 
     * Le aule eliminate logicamente restano nell'archivio ma non vengono restituite.
     *
     * @return La lista delle aule non eliminate, ordinata per codice.
     */
    public List<Aula> getAuleTotali() {
        List<Aula> risultato = new ArrayList<>();
        for (Aula a : this.gestoreDati.getArchivio().getAule().values()) {
            if (!a.isEliminato()) {
                risultato.add(a);
            }
        }
        return risultato;
    }

    /**
     * @brief Restituisce le aule che non hanno prenotazioni in un determinato giorno.
     *
     * Le aule eliminate non vengono considerate disponibili.
     *
     * @param[in] data Giorno da controllare.
     *
     * @pre data non è null.
     * @return La lista delle aule libere per tutta la giornata, ordinata per codice.
     */
    public List<Aula> getAuleLibereGiornata(LocalDate data) {
        Set<Aula> auleOccupate = new HashSet<>();
        for (Prenotazione p : this.gestoreDati.getArchivio().getPrenotazioni().values()) {
            if (p.getData().equals(data)) {
                auleOccupate.add(p.getAula());
            }
        }

        List<Aula> libere = new ArrayList<>();
        for (Aula a : getAuleTotali()) {
            if (!auleOccupate.contains(a)) {
                libere.add(a);
            }
        }
        return libere;
    }

}