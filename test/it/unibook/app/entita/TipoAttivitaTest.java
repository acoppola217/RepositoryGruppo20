/**
 * @file TipoAttivitaTest.java
 * @brief Unit test dell'enumerazione TipoAttivita.
 *
 * @author gruppo20
 * @date 12 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.entita;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * @brief Casi di test UTC8.x per TipoAttivita.
 */
public class TipoAttivitaTest {
    @Test
    @DisplayName("UTC8.1 – Quattro tipi di attività, ciascuno mostrato con la propria etichetta")
    public void testEtichette() {
        assertEquals(4, TipoAttivita.values().length);
        assertEquals("Lezione", TipoAttivita.LEZIONE.toString());
        assertEquals("Esame", TipoAttivita.ESAME.toString());
        assertEquals("Seminario", TipoAttivita.SEMINARIO.toString());
        assertEquals("Altro", TipoAttivita.ALTRO.toString());
    }
}
