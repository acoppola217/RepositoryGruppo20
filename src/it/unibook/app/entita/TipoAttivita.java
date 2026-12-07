/**
 * @file TipoAttivita.java
 *
 * @brief Tipi di attività per cui è possibile prenotare un'aula.
 *
 * @author gruppo20
 * @date 07 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.entita;

/**
 * @brief Indica il tipo di attività associata a una prenotazione.
 */
public enum TipoAttivita {

    /** @brief Lezione. */
    LEZIONE("Lezione"),

    /** @brief Esame. */
    ESAME("Esame"),

    /** @brief Seminario. */
    SEMINARIO("Seminario"),

    /** @brief Altro tipo di attività. */
    ALTRO("Altro");

    private final String etichetta;  ///< Testo mostrato all'utente.

    /**
     * @brief Crea un tipo di attività con la relativa etichetta.
     * @param[in] etichetta Testo da mostrare all'utente.
     * @pre etichetta non è null né vuota.
     */
    TipoAttivita(String etichetta) {

        this.etichetta = etichetta;

    }

    /**
     * @brief Restituisce il testo associato al tipo di attività.
     * @return L'etichetta da mostrare all'utente.
     */
    @Override
    public String toString() {

        return etichetta;

    }
}