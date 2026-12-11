/**
 * @file AulaTest.java
 * @brief Unit test della classe Aula.
 *
 * @author gruppo20
 * @date 11 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.entita;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;

/**
 * @brief Casi di test UTC5.x per Aula.
 */
public class AulaTest {
    
    private Aula aula;
    
    @BeforeEach
    public void setUp() {
        aula = new Aula("AL01", "Aula 1", "E1", 0, 50);
    }
    
    @Test
    @DisplayName("UTC5.1 – Costruttore: dati memorizzati e aula non eliminata")
    public void testCostruttore() {
        assertEquals("AL01", aula.getId());
        assertEquals("Aula 1", aula.getNome());
        assertEquals("E1", aula.getEdificio());
        assertEquals(0, aula.getPiano());
        assertEquals(50, aula.getCapienza());
        assertFalse(aula.isEliminato());
    }

    @Test
    @DisplayName("UTC5.2 – Setter: nome, edificio, piano e capienza aggiornati, codice invariato")
    public void testSetter() {
        aula.setNome("Aula Magna");
        aula.setEdificio("E2");
        aula.setPiano(3);
        aula.setCapienza(1);
        assertEquals("Aula Magna", aula.getNome());
        assertEquals("E2", aula.getEdificio());
        assertEquals(3, aula.getPiano());
        assertEquals(1, aula.getCapienza());
        assertEquals("AL01", aula.getId());
    }

    @Test
    @DisplayName("UTC5.3 – Eliminazione logica: lo stato si imposta e si ripristina")
    public void testSetEliminato() {
        aula.setEliminato(true);
        assertTrue(aula.isEliminato());
        aula.setEliminato(false);
        assertFalse(aula.isEliminato());
    }

    @Test
    @DisplayName("UTC5.4 – equals: uguali solo le aule con lo stesso codice")
    public void testEquals() {
        Aula stessoCodice = new Aula("AL01", "Altro nome", "E9", 2, 10);
        Aula altroCodice = new Aula("AL02", "Aula 1", "E1", 0, 50);
        assertEquals(aula, aula);
        assertEquals(aula, stessoCodice);
        assertEquals(stessoCodice, aula);
        assertNotEquals(aula, altroCodice);
        assertNotEquals(aula, null);
        assertNotEquals(aula, "AL01");
    }

    @Test
    @DisplayName("UTC5.5 – hashCode: uguale per aule uguali")
    public void testHashCode() {
        Aula stessoCodice = new Aula("AL01", "Altro nome", "E9", 2, 10);
        assertEquals(aula.hashCode(), stessoCodice.hashCode());
    }

    @Test
    @DisplayName("UTC5.6 – toString: contiene tutti i dati con le etichette")
    public void testToString() {
        assertEquals("Codice: AL01 | Nome: Aula 1 | Edificio: E1 | Piano: 0 | Capienza: 50", aula.toString());
    }
    
}
