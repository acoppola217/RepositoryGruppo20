/**
 * @file Prenotazione.java
 *
 * @brief Classe che rappresenta una prenotazione di un'aula.
 *
 * @author gruppo20
 * @date 07 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.entita;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 * @brief Rappresenta la prenotazione di un'aula da parte di un docente.
 *
 * Più prenotazioni con lo stesso idSerie diverso da 0 fanno parte della stessa serie settimanale. 
 * Le prenotazioni vengono ordinate per data, ora di inizio, codice dell'aula e ID.
 *
 * @invariant id è un identificativo univoco e non può essere modificato.
 * @invariant aula, docente, tipo, nome, data, oraInizio e oraFine non sono null.
 * @invariant nome non è vuoto.
 * @invariant oraInizio precede oraFine.
 * @invariant idSerie è maggiore o uguale a 0.
 * @invariant idSerie è 0 se la prenotazione è singola; in tal caso dataTermineSerie è null.
 */
public class Prenotazione implements Serializable, Comparable<Prenotazione> {

    private final int id;                 ///< Identificativo univoco della prenotazione.
    private int idSerie;                  ///< Identificativo della serie; 0 se la prenotazione è singola.
    private Aula aula;                    ///< Aula prenotata.
    private Docente docente;              ///< Docente che ha effettuato la prenotazione.
    private TipoAttivita tipo;            ///< Tipo di attività prevista.
    private String nome;                  ///< Nome dell'attività.
    private LocalDate data;               ///< Giorno della prenotazione.
    private LocalDate dataTermineSerie;   ///< Ultimo giorno della serie; non utilizzato per le prenotazioni singole.
    private LocalTime oraInizio;          ///< Ora di inizio della prenotazione.
    private LocalTime oraFine;            ///< Ora di fine della prenotazione.

    /**
     * @brief Crea una nuova prenotazione.
     *
     * @param[in] id ID della prenotazione.
     * @param[in] idSerie ID della serie, 0 se singola.
     * @param[in] aula L'aula da prenotare.
     * @param[in] docente Il docente che effettua la prenotazione.
     * @param[in] tipo Il tipo di attività.
     * @param[in] nome Il nome dell'attività.
     * @param[in] data Il giorno della prenotazione.
     * @param[in] oraInizio L'ora di inizio.
     * @param[in] oraFine L'ora di fine.
     * @param[in] dataTermineSerie L'ultimo giorno della serie; null se la prenotazione è singola (idSerie = 0).
     *
     * @pre aula, docente, tipo, nome, data, oraInizio e oraFine non sono null.
     * @pre nome non è vuoto.
     * @pre idSerie >= 0.
     * @pre oraInizio precede oraFine.
     * @pre Se idSerie è diverso da 0, dataTermineSerie non è null e non precede data.
     * @post Viene creata una prenotazione con i dati specificati.
     */
    public Prenotazione(int id, int idSerie, Aula aula, Docente docente, TipoAttivita tipo, String nome, LocalDate data, LocalTime oraInizio, LocalTime oraFine, LocalDate dataTermineSerie) {

        this.id = id;
        this.idSerie = idSerie;
        this.aula = aula;
        this.docente = docente;
        this.tipo = tipo;
        this.nome = nome;
        this.data = data;
        this.oraInizio = oraInizio;
        this.oraFine = oraFine;
        this.dataTermineSerie = dataTermineSerie;

    }

    /**
     * @brief Restituisce l'ID della prenotazione.
     *
     * @return L'ID.
     */
    public int getId() {
        
        return id;
        
    }

    /**
     * @brief Restituisce l'ID della serie.
     *
     * @return L'ID della serie, 0 se la prenotazione è singola.
     */
    public int getIdSerie() {

        return idSerie;

    }

    /**
     * @brief Restituisce l'aula prenotata.
     *
     * @return L'aula.
     */
    public Aula getAula() {

        return aula;

    }

    /**
     * @brief Restituisce il docente che ha effettuato la prenotazione.
     *
     * @return Il docente.
     */
    public Docente getDocente() {

        return docente;

    }

    /**
     * @brief Restituisce il tipo di attività.
     *
     * @return Il tipo di attività.
     */
    public TipoAttivita getTipo() {

        return tipo;

    }

    /**
     * @brief Restituisce il nome dell'attività.
     *
     * @return Il nome.
     */
    public String getNome() {

        return nome;

    }

    /**
     * @brief Restituisce la data della prenotazione.
     *
     * @return La data.
     */
    public LocalDate getData() {

        return data;

    }

    /**
     * @brief Restituisce l'ultimo giorno della serie.
     *
     * @return La data di termine della serie.
     */
    public LocalDate getDataTermineSerie() {

        return dataTermineSerie;

    }

    /**
     * @brief Restituisce l'ora di inizio.
     *
     * @return L'ora di inizio.
     */
    public LocalTime getOraInizio() {

        return oraInizio;

    }

    /**
     * @brief Restituisce l'ora di fine.
     *
     * @return L'ora di fine.
     */
    public LocalTime getOraFine() {

        return oraFine;

    }
    
    /**
    * @brief Controlla se la prenotazione fa parte di una serie ricorrente.
    * @return true se idSerie è diverso da 0, false altrimenti.
    */
    public boolean isRicorrente() {
    
        if (idSerie != 0)
            return true;
        return false;
    
    }

    /**
     * @brief Modifica l'aula della prenotazione.
     *
     * @param[in] aula La nuova aula.
     *
     * @pre aula non è null.
     * @post L'aula associata alla prenotazione viene aggiornata.
     */
    public void setAula(Aula aula) {

        this.aula = aula;
    }

    /**
     * @brief Modifica il docente della prenotazione.
     *
     * @param[in] docente Il nuovo docente.
     *
     * @pre docente non è null.
     * @post Il docente associato alla prenotazione viene aggiornato.
     */
    public void setDocente(Docente docente) {

        this.docente = docente;

    }

    /**
     * @brief Modifica il tipo di attività.
     *
     * @param[in] tipo Il nuovo tipo.
     *
     * @pre tipo non è null.
     * @post Il tipo di attività viene aggiornato.
     */
    public void setTipo(TipoAttivita tipo) {

       this.tipo = tipo;

    }

    /**
     * @brief Modifica il nome dell'attività.
     *
     * @param[in] nome Il nuovo nome.
     *
     * @pre nome non è null né vuoto.
     * @post Il nome dell'attività viene aggiornato.
     */
    public void setNome(String nome) {

        this.nome = nome;
        
    }

    /**
     * @brief Modifica la data della prenotazione.
     *
     * @param[in] data La nuova data.
     *
     * @pre data non è null.
     * @post La data della prenotazione viene aggiornata.
     */
    public void setData(LocalDate data) {

        this.data = data;

    }

    /**
     * @brief Modifica l'ora di inizio.
     *
     * @param[in] oraInizio La nuova ora di inizio.
     *
     * @pre oraInizio non è null.
     * @pre oraInizio precede l'ora di fine attualmente impostata.
     * @post L'ora di inizio viene aggiornata.
     */
    public void setOraInizio(LocalTime oraInizio) {

        this.oraInizio = oraInizio;

    }

    /**
     * @brief Modifica l'ora di fine.
     *
     * @param[in] oraFine La nuova ora di fine.
     *
     * @pre oraFine non è null.
     * @pre oraFine è successiva all'ora di inizio attualmente impostata.
     * @post L'ora di fine viene aggiornata.
     */
    public void setOraFine(LocalTime oraFine) {

        this.oraFine = oraFine;

    }

    /**
     * @brief Confronta due prenotazioni in base al loro ID.
     *
     * @param[in] obj L'oggetto da confrontare.
     * @return true se obj è una prenotazione con lo stesso ID, false altrimenti.
     */
    @Override
    public boolean equals(Object obj) {

        if(this == obj)
            return true;
        
        if(obj == null || this.getClass() != obj.getClass())
            return false;
        
        Prenotazione p = (Prenotazione) obj;
        return (this.id == p.id);

    }

    /**
     * @brief Restituisce l'hash della prenotazione in base al suo ID.
     *
     * @return Il valore hash.
     */
    @Override
    public int hashCode() {

        return 7 + 31 * id;

    }

    /**
     * @brief Restituisce le informazioni della prenotazione sotto forma di stringa.
     *
     * @return Una stringa con prefisso PR/PS, ID prenotazione, tipo e nome dell'attività, ID aula, email docente, data, orario di inizio e di fine e, se la prenotazione è ricorrente, data di fine della serie.
     */
    @Override
    public String toString() {

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String prefisso = isRicorrente() ? "PR" : "PS";

        String s = prefisso + " | ID: " + id + " | Attività: " + tipo + " - " + nome + " | ID aula: " + aula.getId() + " | Email docente: " + docente.getEmail() + " " + " | Data: " + data.format(formato) + " | Orario: " + oraInizio + "-" + oraFine;

        if (isRicorrente())
            s += " | Fino al: " + dataTermineSerie.format(formato);

        return s;

    }

    /**
     * @brief Confronta due prenotazioni per stabilirne l'ordine.
     *
     * Il confronto avviene per data, ora di inizio, codice dell'aula e ID.
     *
     * @param[in] p La prenotazione da confrontare.
     * @return Un valore negativo, zero o positivo se questa prenotazione viene prima, è equivalente o viene dopo p.
     *
     * @pre p non è null.
     */
    @Override
    public int compareTo(Prenotazione p) {

        int val = data.compareTo(p.data);
        if (val != 0)
            return val;

        val = oraInizio.compareTo(p.oraInizio);
        if (val != 0)
            return val;

        val = aula.getId().compareTo(p.aula.getId());
        if (val != 0)
            return val;

        return Integer.compare(id, p.id);

    }

    /**
     * @brief Controlla se due prenotazioni fanno parte della stessa serie.
     *
     * @param[in] p La prenotazione da confrontare.
     * @return true se entrambe hanno lo stesso idSerie diverso da 0, false altrimenti.
     *
     * @pre p non è null.
     */
    public boolean appartieneSerie(Prenotazione p) {

        return idSerie != 0 && idSerie == p.idSerie;

    }

    /**
     * @brief Rende singola una prenotazione che fa parte di una serie.
     *
     * @post La prenotazione non appartiene più a una serie (idSerie è 0).
     * @post dataTermineSerie è null.
     */
    public void staccaDallaSerie() {

        idSerie = 0;
        dataTermineSerie = null;

    }

    /**
     * @brief Controlla se due prenotazioni si sovrappongono.
     *
     * Due prenotazioni si sovrappongono se riguardano la stessa aula o lo stesso docente, nello stesso giorno e hanno una parte di orario in comune.
     *
     * @param[in] p La prenotazione da confrontare.
     * @return true se le due prenotazioni si sovrappongono, false altrimenti.
     *
     * @pre p non è null.
     */
    public boolean siSovrappone(Prenotazione p) {

        return ((this.aula.equals(p.aula) || this.docente.equals(p.docente)) && this.data.equals(p.data) && this.oraInizio.isBefore(p.oraFine) && p.oraInizio.isBefore(this.oraFine));

    }

    /**
     * @brief Controlla se la prenotazione è già iniziata.
     *
     * @param[in] adesso La data e l'ora attuali.
     * @return true se la prenotazione è già iniziata, false altrimenti.
     *
     * @pre adesso non è null.
     */
    public boolean isIniziata(LocalDateTime adesso) {

        LocalDateTime dataOraInizio = LocalDateTime.of(data, oraInizio);
        return !adesso.isBefore(dataOraInizio);

    }

    /**
     * @brief Controlla se la prenotazione è già terminata.
     *
     * @param[in] adesso La data e l'ora attuali.
     * @return true se la prenotazione è terminata, false altrimenti.
     *
     * @pre adesso non è null.
     */
    public boolean isConclusa(LocalDateTime adesso) {

        LocalDateTime dataOraFine = LocalDateTime.of(data, oraInizio);
        return !adesso.isBefore(dataOraFine);

    }
}