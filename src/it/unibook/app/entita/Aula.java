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
     * @pre capienza > 0.
     * @post L'aula viene creata con stato di eliminazione false.
     */
    public Aula(String id, String nome, String edificio, int piano, int capienza) {

        //da implementare

    }

    /**
     * @brief Restituisce il codice dell'aula.
     * @return Il codice dell'aula.
     */
    public String getId() {

        //da implementare

    }

    /**
     * @brief Restituisce il nome dell'aula.
     * @return Il nome dell'aula.
     */
    public String getNome() {

        //da implementare

    }

    /**
     * @brief Restituisce l'edificio in cui si trova l'aula.
     * @return Il nome dell'edificio.
     */
    public String getEdificio() {

        //da implementare

    }

    /**
     * @brief Restituisce il piano dell'aula.
     * @return Il numero del piano.
     */
    public int getPiano() {

        //da implementare

    }

    /**
     * @brief Restituisce la capienza dell'aula.
     * @return Il numero di posti disponibili.
     */
    public int getCapienza() {

        //da implementare

    }

    /**
     * @brief Controlla se l'aula è stata eliminata.
     * @return true se l'aula è eliminata, false altrimenti.
     */
    public boolean isEliminato() {

        //da implementare

    }

    /**
     * @brief Modifica il nome dell'aula.
     * @param[in] nome Il nuovo nome.
     * @pre nome non è null né vuoto.
     */
    public void setNome(String nome) {

        //da implementare

    }

    /**
     * @brief Modifica l'edificio in cui si trova l'aula.
     * @param[in] edificio Il nuovo edificio.
     * @pre edificio non è null né vuoto.
     */
    public void setEdificio(String edificio) {

        //da implementare

    }

    /**
     * @brief Modifica il piano dell'aula.
     * @param[in] piano Il nuovo piano.
     */
    public void setPiano(int piano) {

        //da implementare

    }

    /**
     * @brief Modifica la capienza dell'aula.
     * @param[in] capienza Il nuovo numero di posti.
     * @pre capienza > 0.
     */
    public void setCapienza(int capienza) {

        //da implementare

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

        //da implementare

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

        //da implementare

    }

    /**
     * @brief Calcola il valore hash dell'aula usando il suo codice.
     * @return Il valore hash dell'aula.
     */
    @Override
    public int hashCode() {

        //da implementare

    }

    /**
     * @brief Restituisce una descrizione dell'aula.
     * @return Una stringa contenente il codice e il nome dell'aula.
     */
    @Override
    public String toString() {

        //da implementare

    }
}