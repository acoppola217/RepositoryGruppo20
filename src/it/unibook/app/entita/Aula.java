/**
 * @file Aula.java
 *
 * @brief Classe che rappresenta un'aula dell'università.
 *
 * @author gruppo20
 * @date 07 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.entita;

import java.io.Serializable;

/**
 * @brief Rappresenta un'aula che può essere prenotata.
 *
 * Il codice identifica in modo univoco ogni aula.
 *
 * @invariant id non è null né vuoto e non cambia dopo la creazione.
 * @invariant nome ed edificio non sono null né vuoti.
 * @invariant capienza > 0.
 * @invariant piano >= 0.
 */
public class Aula implements Serializable {

    private final String id;    ///< Codice univoco dell'aula.
    private String nome;        ///< Nome dell'aula.
    private String edificio;    ///< Edificio in cui si trova l'aula.
    private int piano;          ///< Piano in cui si trova l'aula.
    private int capienza;       ///< Numero di posti disponibili.
    private boolean eliminato;  ///< true se l'aula è stata eliminata logicamente.

    /**
     * @brief Crea una nuova aula.
     *
     * @param[in] id Codice univoco dell'aula.
     * @param[in] nome Nome dell'aula.
     * @param[in] edificio Edificio in cui si trova.
     * @param[in] piano Piano in cui si trova.
     * @param[in] capienza Numero di posti disponibili.
     *
     * @pre id, nome ed edificio non sono null né vuoti.
     * @pre piano >= 0.
     * @pre capienza > 0.
     * @post L'aula viene creata con stato di eliminazione false.
     */
    public Aula(String id, String nome, String edificio, int piano, int capienza) {

        this.id = id;
        this.nome = nome;
        this.edificio = edificio;
        this.piano = piano;
        this.capienza = capienza;
        this.eliminato = false;

    }

    /**
     * @brief Restituisce il codice dell'aula.
     * @return Il codice dell'aula.
     */
    public String getId() {

        return id;

    }

    /**
     * @brief Restituisce il nome dell'aula.
     * @return Il nome dell'aula.
     */
    public String getNome() {

        return nome;

    }

    /**
     * @brief Restituisce l'edificio in cui si trova l'aula.
     * @return Il nome dell'edificio.
     */
    public String getEdificio() {

        return edificio;

    }

    /**
     * @brief Restituisce il piano dell'aula.
     * @return Il numero del piano.
     */
    public int getPiano() {

        return piano;

    }

    /**
     * @brief Restituisce la capienza dell'aula.
     * @return Il numero di posti disponibili.
     */
    public int getCapienza() {

        return capienza;

    }

    /**
     * @brief Controlla se l'aula è stata eliminata.
     * @return true se l'aula è eliminata, false altrimenti.
     */
    public boolean isEliminato() {

        return eliminato;

    }

    /**
     * @brief Modifica il nome dell'aula.
     * @param[in] nome Il nuovo nome.
     * @pre nome non è null né vuoto.
     */
    public void setNome(String nome) {

        this.nome = nome;

    }

    /**
     * @brief Modifica l'edificio in cui si trova l'aula.
     * @param[in] edificio Il nuovo edificio.
     * @pre edificio non è null né vuoto.
     */
    public void setEdificio(String edificio) {

        this.edificio = edificio;

    }

    /**
     * @brief Modifica il piano dell'aula.
     * @param[in] piano Il nuovo piano.
     * @pre piano >= 0.
     */
    public void setPiano(int piano) {

        this.piano = piano;

    }

    /**
     * @brief Modifica la capienza dell'aula.
     * @param[in] capienza Il nuovo numero di posti.
     * @pre capienza > 0.
     */
    public void setCapienza(int capienza) {

        this.capienza = capienza;

    }

    /**
     * @brief Imposta lo stato di eliminazione dell'aula.
     *
     * L'aula resta nell'archivio per conservare
     * lo storico delle prenotazioni concluse, ma non può più essere prenotata.
     *
     * @param[in] eliminato true per indicare che l'aula è stata eliminata.
     * @see in GestoreAula eliminaAula(String codice, LocalDateTime adesso)
     */
    public void setEliminato(boolean eliminato) {

        this.eliminato = eliminato;

    }

    /**
     * @brief Confronta due aule in base al loro codice.
     *
     * Due aule sono considerate uguali se hanno lo stesso codice.
     *
     * @param[in] obj Oggetto da confrontare.
     * @return true se obj è un'aula con lo stesso codice, false altrimenti.
     */
    @Override
    public boolean equals(Object obj) {

        if(this == obj)
            return true;
        
        if(obj == null || this.getClass() != obj.getClass())
            return false;
        
        Aula a = (Aula) obj;
        return this.id.equals(a.id);

    }

    /**
     * @brief Calcola il valore hash dell'aula usando il suo codice.
     * @return Il valore hash dell'aula.
     */
    @Override
    public int hashCode() {

        return 7 + 31 * id.hashCode();

    }

    /**
     * @brief Restituisce una descrizione dell'aula.
     * @return Una stringa con codice, nome, edificio, piano e capienza, ciascuno con la propria etichetta e separati da " | ".
     */
    @Override
    public String toString() {

        return "Codice: " + id + " | Nome: " + nome + " | Edificio: " + edificio + " | Piano: " + piano + " | Capienza: " + capienza;

    }
}