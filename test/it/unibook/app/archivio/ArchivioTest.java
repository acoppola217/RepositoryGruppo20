/**
 * @file ArchivioTest.java
 * @brief Unit test della classe Archivio.
 *
 * @author gruppo20
 * @date 12 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.archivio;

import static org.junit.jupiter.api.Assertions.*;

import it.unibook.app.entita.Aula;
import it.unibook.app.entita.Docente;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * @brief Casi di test UTC10.x per Archivio.
 */
public class ArchivioTest {
    private Archivio archivio;

    @BeforeEach
    public void setUp() {
        archivio = new Archivio();
    }

    @Test
    @DisplayName("UTC10.1 – Costruttore: docenti, aule e prenotazioni vuoti ma non null")
    public void testCostruttore() {
        assertNotNull(archivio.getDocenti());
        assertNotNull(archivio.getAule());
        assertNotNull(archivio.getPrenotazioni());
        assertTrue(archivio.getDocenti().isEmpty());
        assertTrue(archivio.getAule().isEmpty());
        assertTrue(archivio.getPrenotazioni().isEmpty());
    }

    @Test
    @DisplayName("UTC10.2 – nuovoIDPrenotazione: ID consecutivi a partire da 1")
    public void testNuovoIDPrenotazione() {
        assertEquals(1, archivio.nuovoIDPrenotazione());
        assertEquals(2, archivio.nuovoIDPrenotazione());
        assertEquals(3, archivio.nuovoIDPrenotazione());
    }

    @Test
    @DisplayName("UTC10.3 – nuovoIDSerie: ID consecutivi a partire da 1, indipendenti da quelli delle prenotazioni")
    public void testNuovoIDSerie() {
        archivio.nuovoIDPrenotazione();
        archivio.nuovoIDPrenotazione();
        assertEquals(1, archivio.nuovoIDSerie());
        assertEquals(2, archivio.nuovoIDSerie());
        assertEquals(3, archivio.nuovoIDPrenotazione());
    }

    @Test
    @DisplayName("UTC10.4 – I getter restituiscono le mappe interne: le modifiche si riflettono sull'archivio")
    public void testMappeInterne() {
        archivio.getDocenti().put("m.rossi@unisa.it", new Docente("m.rossi@unisa.it", "Mario", "Rossi"));
        archivio.getAule().put("AL01", new Aula("AL01", "Aula 1", "E1", 0, 50));
        assertEquals(1, archivio.getDocenti().size());
        assertEquals(1, archivio.getAule().size());
        assertEquals("Mario", archivio.getDocenti().get("m.rossi@unisa.it").getNome());
    }

    @Test
    @DisplayName("UTC10.5 – Le aule restano ordinate per codice")
    public void testAuleOrdinate() {
        archivio.getAule().put("AL03", new Aula("AL03", "Aula 3", "E1", 0, 50));
        archivio.getAule().put("AL01", new Aula("AL01", "Aula 1", "E1", 0, 50));
        archivio.getAule().put("AL02", new Aula("AL02", "Aula 2", "E1", 0, 50));
        assertEquals("AL01", archivio.getAule().firstKey());
        assertEquals("AL03", archivio.getAule().lastKey());
    }
}
