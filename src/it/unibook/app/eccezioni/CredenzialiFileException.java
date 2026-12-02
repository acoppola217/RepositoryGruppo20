/**
 * @file CredenzialiFileException.java
 *
 * @brief Eccezione per gli errori di lettura del file delle credenziali.
 *
 * @author gruppo20
 * @date 07 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.eccezioni;

/**
 * @brief Segnala che il file con le credenziali dell'operatore non esiste o non è leggibile.
 *
 * Quando viene lanciata, l'applicazione mostra un messaggio che invita
 * a contattare il personale tecnico e poi viene chiusa.
 */
public class CredenzialiFileException extends UniBookException{

    /**
     * @brief Crea l'eccezione senza messaggio.
     */
    public CredenzialiFileException() {
    }
    
    /**
     * @brief Crea l'eccezione con un messaggio che descrive l'errore.
     *
     * @param[in] msg Il messaggio da mostrare all'operatore.
     */
    public CredenzialiFileException(String msg) {
        super(msg);
    }
}
