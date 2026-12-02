/**
 * @file UniBookException.java
 *
 * @brief Eccezione base di tutte le eccezioni dell'applicazione.
 *
 * @author gruppo20
 * @date 07 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.eccezioni;

/**
 * @brief Classe base delle eccezioni di UniBook.
 *
 * Tutte le altre eccezioni dell'applicazione derivano da questa classe,
 * quindi con un solo catch di UniBookException si possono gestire tutte.
 * Il messaggio dell'eccezione descrive l'errore e viene mostrato all'operatore.
 */
public class UniBookException extends Exception{

    
    /**
     * @brief Crea l'eccezione senza messaggio.
     */
    public UniBookException() {
    }

    /**
     * @brief Crea l'eccezione con un messaggio che descrive l'errore.
     *
     * @param[in] msg Il messaggio da mostrare all'operatore.
     */
    public UniBookException(String msg) {
        super(msg);
    }
}
