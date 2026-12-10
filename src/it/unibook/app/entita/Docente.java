/**
 * @file Docente.java
 *
 * @brief Classe che rappresenta un docente.
 *
 * @author gruppo20
 * @date 07 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.entita;

import java.io.Serializable;

/**
 * @brief Rappresenta un docente che può prenotare le aule.
 *
 * Ogni docente è identificato dalla propria e-mail.
 * I docenti vengono ordinati per cognome, nome e infine e-mail.
 *
 * @invariant email non è null né vuota e non cambia dopo la creazione.
 * @invariant nome e cognome non sono null né vuoti.
 */
public class Docente implements Serializable, Comparable<Docente> {

    private final String email;  ///< E-mail univoca del docente.
    private String nome;         ///<  Nome del docente.
    private String cognome;      ///< Cognome del docente.
    private boolean eliminato;   ///< true se il docente è stato eliminato.

    /**
     * @brief Crea un nuovo docente.
     *
     * @param[in] email E-mail univoca del docente (viene memorizzata in minuscolo). 
     * @param[in] nome Nome del docente.
     * @param[in] cognome Cognome del docente.
     *
     * @pre email, nome e cognome non sono null né vuoti.
     * @post Il docente viene creato con stato di eliminazione false.
     */
    public Docente(String email, String nome, String cognome) {

        this.email = email;
        this.nome = nome;
        this.cognome = cognome;
        this.eliminato = false;

    }

    /**
     * @brief Restituisce l'e-mail del docente.
     * @return L'e-mail del docente.
     */
    public String getEmail() {

        return email;

    }

    /**
     * @brief Restituisce il nome del docente.
     * @return Il nome del docente.
     */
    public String getNome() {

        return nome;

    }

    /**
     * @brief Restituisce il cognome del docente.
     * @return Il cognome del docente.
     */
    public String getCognome() {

        return cognome;

    }

    /**
     * @brief Controlla se il docente è stato eliminato.
     * @return true se il docente è eliminato, false altrimenti.
     */
    public boolean isEliminato() {

        return eliminato;

    }

    /**
     * @brief Modifica il nome del docente.
     * @param[in] nome Il nuovo nome.
     * @pre nome non è null né vuoto.
     */
    public void setNome(String nome) {

        this.nome = nome;

    }

    /**
     * @brief Modifica il cognome del docente.
     * @param[in] cognome Il nuovo cognome.
     * @pre cognome non è null né vuoto.
     */
    public void setCognome(String cognome) {

        this.cognome = cognome;

    }

    /**
     * @brief Imposta lo stato di eliminazione del docente.
     *
     * L'eliminazione è logica: il docente resta nell'archivio per conservare
     * lo storico delle prenotazioni concluse, ma non può più prenotare.
     *
     * @param[in] eliminato true per indicare che il docente è stato eliminato.
     * @see in GestoreDocente eliminaDocente(String email, LocalDateTime adesso)
     */
    public void setEliminato(boolean eliminato) {

        this.eliminato = eliminato;

    }

    /**
     * @brief Confronta due docenti in base alla loro e-mail.
     *
     * Due docenti sono considerati uguali se hanno la stessa e-mail.
     *
     * @param[in] obj Oggetto da confrontare.
     * @return true se obj è un docente con la stessa e-mail, false altrimenti.
     */
    @Override
    public boolean equals(Object obj) {

        if(this == obj)
            return true;
        
        if(obj == null || this.getClass() != obj.getClass())
            return false;
        
        Docente d = (Docente) obj;
        return this.email.equals(d.email);
    }

    /**
     * @brief Calcola il valore hash del docente usando la sua e-mail.
     * @return Il valore hash del docente.
     */
    @Override
    public int hashCode() {

        return 7 + 31 * email.hashCode();

    }

    /**
     * @brief Confronta due docenti per stabilire il loro ordine.
     *
     * Il confronto avviene prima per cognome, poi per nome e infine per e-mail.
     *
     * @param[in] d Il docente con cui effettuare il confronto.
     * @return Un valore negativo, zero o positivo se questo docente precede, è uguale o segue d.
     */
    @Override
    public int compareTo(Docente d) {

        int val = cognome.compareToIgnoreCase(d.cognome);
        if (val != 0)
            return val;
        val = nome.compareToIgnoreCase(d.nome);
        if (val != 0)
            return val;
        
        return email.compareTo(d.email);

    }

    /**
     * @brief Restituisce una descrizione del docente.
     * @return Una stringa contenente cognome, nome ed e-mail.
     */
    @Override
    public String toString() {

        return "Cognome: " + cognome + " | Nome: " + nome + " | Email: " + email;

    }

}