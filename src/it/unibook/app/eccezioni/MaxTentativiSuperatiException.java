/**
 * @file MaxTentativiSuperatiException.java
 *
 * @brief Eccezione per il superamento del numero massimo di tentativi di accesso.
 *
 * @author gruppo20
 * @date 07 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.eccezioni;

/**
 * @brief Segnala che è stato raggiunto il terzo tentativo di accesso errato consecutivo.
 *
 * Quando viene lanciata, l'applicazione deve essere chiusa.
 */
public class MaxTentativiSuperatiException extends UniBookException{

    /**
     * @brief Crea l'eccezione senza messaggio.
     */
    public MaxTentativiSuperatiException() {
    }
    
    /**
     * @brief Crea l'eccezione con un messaggio che descrive l'errore.
     *
     * @param[in] msg Il messaggio da mostrare all'operatore.
     */
    public MaxTentativiSuperatiException(String msg) {
        super(msg);
    }
}
