/**
 * @file CredenzialiTest.java
 * @brief Unit test della classe Credenziali.
 *
 * @author gruppo20
 * @date 11 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.entita;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * @brief Casi di test UTC7.x per Credenziali.
 */
public class CredenzialiTest {

    @Test
    @DisplayName("UTC7.1 – Costruttore: e-mail e password memorizzate senza modifiche")
    public void testCostruttore() {
        Credenziali c = new Credenziali("operatore@unisa.it", "Segreta1");
        assertEquals("operatore@unisa.it", c.getEmail());
        assertEquals("Segreta1", c.getPassword());
    }
}