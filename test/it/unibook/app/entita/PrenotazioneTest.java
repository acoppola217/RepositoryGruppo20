/**
 * @file PrenotazioneTest.java
 * @brief Unit test della classe Prenotazione.
 *
 * @author gruppo20
 * @date 11 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.entita;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * @brief Casi di test UTC9.x per Prenotazione.
 */
public class PrenotazioneTest {

    private static final LocalDate DATA = LocalDate.of(2026, 12, 15);
    private static final LocalTime INIZIO = LocalTime.of(9, 0);
    private static final LocalTime FINE = LocalTime.of(11, 0);

    private Aula al01;
    private Aula al02;
    private Docente rossi;
    private Docente bianchi;
    private Prenotazione singola;

    @BeforeEach
    public void setUp() {
        al01 = new Aula("AL01", "Aula 1", "E1", 0, 50);
        al02 = new Aula("AL02", "Aula 2", "E1", 0, 50);
        rossi = new Docente("m.rossi@unisa.it", "Mario", "Rossi");
        bianchi = new Docente("l.bianchi@unisa.it", "Luca", "Bianchi");
        singola = new Prenotazione(1, 0, al01, rossi, TipoAttivita.LEZIONE, "Analisi", DATA, INIZIO, FINE, null);
    }

    /** Crea una prenotazione singola con i dati indicati. */
    private Prenotazione crea(int id, Aula aula, Docente docente, LocalDate data, LocalTime inizio, LocalTime fine) {
        return new Prenotazione(id, 0, aula, docente, TipoAttivita.ESAME, "Altro corso", data, inizio, fine, null);
    }

    @Test
    @DisplayName("UTC9.1 – Costruttore di una prenotazione singola: dati memorizzati, non ricorrente")
    public void testCostruttoreSingola() {
        assertEquals(1, singola.getId());
        assertEquals(0, singola.getIdSerie());
        assertEquals(al01, singola.getAula());
        assertEquals(rossi, singola.getDocente());
        assertEquals(TipoAttivita.LEZIONE, singola.getTipo());
        assertEquals("Analisi", singola.getNome());
        assertEquals(DATA, singola.getData());
        assertEquals(INIZIO, singola.getOraInizio());
        assertEquals(FINE, singola.getOraFine());
        assertNull(singola.getDataTermineSerie());
        assertFalse(singola.isRicorrente());
    }

    @Test
    @DisplayName("UTC9.2 – Costruttore di una prenotazione di una serie: ricorrente con data di termine")
    public void testCostruttoreSerie() {
        LocalDate termine = DATA.plusWeeks(3);
        Prenotazione p = new Prenotazione(2, 5, al01, rossi, TipoAttivita.LEZIONE, "Analisi", DATA, INIZIO, FINE, termine);
        assertEquals(5, p.getIdSerie());
        assertEquals(termine, p.getDataTermineSerie());
        assertTrue(p.isRicorrente());
    }

    @Test
    @DisplayName("UTC9.3 – Setter: tutti i dati modificabili vengono aggiornati, ID invariato")
    public void testSetter() {
        LocalDate nuovaData = DATA.plusDays(1);
        singola.setAula(al02);
        singola.setDocente(bianchi);
        singola.setTipo(TipoAttivita.SEMINARIO);
        singola.setNome("Fisica");
        singola.setData(nuovaData);
        singola.setOraInizio(LocalTime.of(10, 0));
        singola.setOraFine(LocalTime.of(12, 0));
        assertEquals(al02, singola.getAula());
        assertEquals(bianchi, singola.getDocente());
        assertEquals(TipoAttivita.SEMINARIO, singola.getTipo());
        assertEquals("Fisica", singola.getNome());
        assertEquals(nuovaData, singola.getData());
        assertEquals(LocalTime.of(10, 0), singola.getOraInizio());
        assertEquals(LocalTime.of(12, 0), singola.getOraFine());
        assertEquals(1, singola.getId());
    }

    @Test
    @DisplayName("UTC9.4 – equals e hashCode: uguali solo le prenotazioni con lo stesso ID")
    public void testEqualsHashCode() {
        Prenotazione stessoId = crea(1, al02, bianchi, DATA.plusDays(1), LocalTime.of(14, 0), LocalTime.of(15, 0));
        Prenotazione altroId = crea(2, al01, rossi, DATA, INIZIO, FINE);
        assertEquals(singola, singola);
        assertEquals(singola, stessoId);
        assertEquals(singola.hashCode(), stessoId.hashCode());
        assertNotEquals(singola, altroId);
        assertNotEquals(singola, null);
        assertNotEquals(singola, "1");
    }

    @Test
    @DisplayName("UTC9.5 – compareTo: ordine prima per data, poi per ora di inizio")
    public void testCompareToDataOra() {
        Prenotazione giornoDopo = crea(2, al01, rossi, DATA.plusDays(1), LocalTime.of(8, 0), LocalTime.of(9, 0));
        Prenotazione oraDopo = crea(3, al01, rossi, DATA, LocalTime.of(9, 30), LocalTime.of(10, 0));
        assertTrue(singola.compareTo(giornoDopo) < 0);
        assertTrue(giornoDopo.compareTo(singola) > 0);
        assertTrue(singola.compareTo(oraDopo) < 0);
        assertTrue(oraDopo.compareTo(singola) > 0);
    }

    @Test
    @DisplayName("UTC9.6 – compareTo: a parità di data e ora conta il codice dell'aula, poi l'ID")
    public void testCompareToAulaId() {
        Prenotazione altraAula = crea(0, al02, bianchi, DATA, INIZIO, FINE);
        Prenotazione stessaAula = crea(7, al01, bianchi, DATA, INIZIO, FINE);
        assertTrue(singola.compareTo(altraAula) < 0);
        assertTrue(singola.compareTo(stessaAula) < 0);
        assertTrue(stessaAula.compareTo(singola) > 0);
        assertEquals(0, singola.compareTo(crea(1, al01, rossi, DATA, INIZIO, FINE)));
    }

    @Test
    @DisplayName("UTC9.7 – appartieneSerie: vero solo per lo stesso idSerie diverso da 0")
    public void testAppartieneSerie() {
        LocalDate termine = DATA.plusWeeks(3);
        Prenotazione a = new Prenotazione(2, 5, al01, rossi, TipoAttivita.LEZIONE, "Analisi", DATA, INIZIO, FINE, termine);
        Prenotazione b = new Prenotazione(3, 5, al01, rossi, TipoAttivita.LEZIONE, "Analisi", DATA.plusWeeks(1), INIZIO, FINE, termine);
        Prenotazione c = new Prenotazione(4, 6, al01, rossi, TipoAttivita.LEZIONE, "Analisi", DATA, INIZIO, FINE, termine);
        assertTrue(a.appartieneSerie(b));
        assertFalse(a.appartieneSerie(c));
        assertFalse(singola.appartieneSerie(crea(9, al01, rossi, DATA, INIZIO, FINE)));
    }

    @Test
    @DisplayName("UTC9.8 – staccaDallaSerie: la prenotazione diventa singola")
    public void testStaccaDallaSerie() {
        Prenotazione p = new Prenotazione(2, 5, al01, rossi, TipoAttivita.LEZIONE, "Analisi", DATA, INIZIO, FINE, DATA.plusWeeks(3));
        p.staccaDallaSerie();
        assertEquals(0, p.getIdSerie());
        assertNull(p.getDataTermineSerie());
        assertFalse(p.isRicorrente());
    }

    @Test
    @DisplayName("UTC9.9 – siSovrappone: stessa aula o stesso docente con orari sovrapposti")
    public void testSovrapposizione() {
        assertTrue(singola.siSovrappone(crea(2, al01, bianchi, DATA, LocalTime.of(10, 0), LocalTime.of(12, 0))));
        assertTrue(singola.siSovrappone(crea(3, al02, rossi, DATA, LocalTime.of(8, 0), LocalTime.of(9, 30))));
        assertTrue(singola.siSovrappone(crea(4, al01, rossi, DATA, LocalTime.of(9, 30), LocalTime.of(10, 30))));
    }

    @Test
    @DisplayName("UTC9.10 – siSovrappone: nessuna sovrapposizione con aula e docente diversi, altro giorno o orari adiacenti")
    public void testNessunaSovrapposizione() {
        assertFalse(singola.siSovrappone(crea(2, al02, bianchi, DATA, INIZIO, FINE)));
        assertFalse(singola.siSovrappone(crea(3, al01, rossi, DATA.plusDays(1), INIZIO, FINE)));
        assertFalse(singola.siSovrappone(crea(4, al01, rossi, DATA, FINE, LocalTime.of(13, 0))));
        assertFalse(singola.siSovrappone(crea(5, al01, rossi, DATA, LocalTime.of(7, 0), INIZIO)));
    }

    @Test
    @DisplayName("UTC9.11 – isIniziata: falsa un minuto prima dell'inizio, vera all'ora di inizio (valore limite)")
    public void testIsIniziata() {
        assertFalse(singola.isIniziata(LocalDateTime.of(DATA, LocalTime.of(8, 59))));
        assertTrue(singola.isIniziata(LocalDateTime.of(DATA, INIZIO)));
        assertTrue(singola.isIniziata(LocalDateTime.of(DATA.plusDays(1), LocalTime.of(0, 0))));
    }

    @Test
    @DisplayName("UTC9.12 – isConclusa: falsa un minuto prima della fine, vera all'ora di fine (valore limite)")
    public void testIsConclusa() {
        assertFalse(singola.isConclusa(LocalDateTime.of(DATA, LocalTime.of(10, 59))));
        assertTrue(singola.isConclusa(LocalDateTime.of(DATA, FINE)));
        assertFalse(singola.isConclusa(LocalDateTime.of(DATA.minusDays(1), LocalTime.of(23, 0))));
    }

    @Test
    @DisplayName("UTC9.13 – toString di una prenotazione singola: prefisso PS, senza data di termine")
    public void testToStringSingola() {
        assertEquals("PS | ID: 1 | Attività: Lezione - Analisi | ID aula: AL01 | Email docente: m.rossi@unisa.it"
                + " | Data: 15/12/2026 | Orario: 09:00-11:00", singola.toString());
    }

    @Test
    @DisplayName("UTC9.14 – toString di una prenotazione di una serie: prefisso PR e data di termine")
    public void testToStringSerie() {
        Prenotazione p = new Prenotazione(2, 5, al01, rossi, TipoAttivita.LEZIONE, "Analisi", DATA, INIZIO, FINE, LocalDate.of(2027, 1, 5));
        assertEquals("PR | ID: 2 | Attività: Lezione - Analisi | ID aula: AL01 | Email docente: m.rossi@unisa.it"
                + " | Data: 15/12/2026 | Orario: 09:00-11:00 | Fino al: 05/01/2027", p.toString());
    }
}