/**
 * @file ModificaNegataException.java
 *
 * @brief Eccezione per una modifica non consentita.
 *
 * @author gruppo20
 * @date 07 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.eccezioni;

/**
 * @brief Segnala che la prenotazione selezionata non può essere modificata.
 *
 * Viene lanciata se si prova a modificare una prenotazione già iniziata,
 * cioè in corso o conclusa.
 */
public class ModificaNegataException extends UniBookException{
    
    /**
     * @brief Crea l'eccezione senza messaggio.
     */
    public ModificaNegataException() {
    }
    
    /**
     * @brief Crea l'eccezione con un messaggio che descrive l'errore.
     *
     * @param[in] msg Il messaggio da mostrare all'operatore.
     */
    public ModificaNegataException(String msg) {
        super(msg);
    }
}
