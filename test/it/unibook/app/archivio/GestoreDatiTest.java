/**
 * @file GestoreDatiTest.java
 * @brief Unit test della classe GestoreDati.
 *
 * @author gruppo20
 * @date 12 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.archivio;

import static org.junit.jupiter.api.Assertions.*;

import it.unibook.app.eccezioni.ArchivioException;
import it.unibook.app.eccezioni.CredenzialiFileException;
import it.unibook.app.entita.Aula;
import it.unibook.app.entita.Credenziali;
import it.unibook.app.entita.Docente;
import it.unibook.app.entita.Prenotazione;
import it.unibook.app.entita.TipoAttivita;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * @brief Casi di test UTC11.x per GestoreDati.
 *
 * Ogni test lavora in una cartella temporanea nuova, cancellata alla fine,
 * così i file veri dell'applicazione non vengono mai toccati.
 */
public class GestoreDatiTest {

    private File cartella;
    private File fileDati;
    private File fileCredenziali;
    private GestoreDati gestore;

    @BeforeEach
    public void setUp() throws IOException {
        cartella = Files.createTempDirectory("unibook-test").toFile();
        fileDati = new File(cartella, "archivio.dat");
        fileCredenziali = new File(cartella, "credenziali.txt");
        gestore = new GestoreDati(fileDati, fileCredenziali);
    }

    @AfterEach
    public void tearDown() {
        cancella(cartella);
    }

    /** Cancella una cartella con tutto il suo contenuto. */
    private void cancella(File f) {
        File[] figli = f.listFiles();
        if (figli != null) {
            for (File figlio : figli) {
                cancella(figlio);
            }
        }
        f.delete();
    }

    /** Scrive il file delle credenziali con le righe indicate. */
    private void scriviCredenziali(String... righe) throws IOException {
        Files.write(fileCredenziali.toPath(), Arrays.asList(righe), StandardCharsets.UTF_8);
    }

    @Test
    @DisplayName("UTC11.1 – Costruttore: l'archivio non è ancora caricato")
    public void testCostruttore() {
        assertNull(gestore.getArchivio());
    }

    @Test
    @DisplayName("UTC11.2 – Caricamento senza file dei dati: archivio vuoto e nuovo file creato")
    public void testCaricamentoFileAssente() throws Exception {
        gestore.caricaArchivio();
        assertNotNull(gestore.getArchivio());
        assertTrue(gestore.getArchivio().getAule().isEmpty());
        assertTrue(fileDati.exists());
    }

    @Test
    @DisplayName("UTC11.3 – Salvataggio e nuovo caricamento: dati e contatori degli ID conservati")
    public void testSalvaECarica() throws Exception {
        gestore.caricaArchivio();
        Archivio a = gestore.getArchivio();
        Aula aula = new Aula("AL01", "Aula 1", "E1", 0, 50);
        Docente docente = new Docente("m.rossi@unisa.it", "Mario", "Rossi");
        int id = a.nuovoIDPrenotazione();
        a.getAule().put("AL01", aula);
        a.getDocenti().put("m.rossi@unisa.it", docente);
        a.getPrenotazioni().put(id, new Prenotazione(id, 0, aula, docente, TipoAttivita.LEZIONE, "Analisi",
                LocalDate.of(2026, 12, 15), LocalTime.of(9, 0), LocalTime.of(11, 0), null));
        gestore.salvaArchivio();

        GestoreDati nuovo = new GestoreDati(fileDati, fileCredenziali);
        nuovo.caricaArchivio();
        Archivio letto = nuovo.getArchivio();
        assertEquals("Aula 1", letto.getAule().get("AL01").getNome());
        assertEquals("Mario", letto.getDocenti().get("m.rossi@unisa.it").getNome());
        assertEquals("Analisi", letto.getPrenotazioni().get(1).getNome());
        assertEquals(2, letto.nuovoIDPrenotazione());
    }

    @Test
    @DisplayName("UTC11.4 – File dei dati non leggibile: errore e file non sovrascritto")
    public void testFileCorrotto() throws Exception {
        byte[] contenuto = "contenuto non valido".getBytes(StandardCharsets.UTF_8);
        Files.write(fileDati.toPath(), contenuto);
        assertThrows(ArchivioException.class, () -> gestore.caricaArchivio());
        assertArrayEquals(contenuto, Files.readAllBytes(fileDati.toPath()));
    }

    @Test
    @DisplayName("UTC11.5 – Impossibile creare il file dei dati: errore e archivio non caricato")
    public void testCreazioneFileImpossibile() {
        GestoreDati g = new GestoreDati(new File(cartella, "inesistente/archivio.dat"), fileCredenziali);
        assertThrows(ArchivioException.class, () -> g.caricaArchivio());
        assertNull(g.getArchivio());
    }

    @Test
    @DisplayName("UTC11.6 – Salvataggio fallito: errore e il file conserva l'ultimo stato salvato")
    public void testSalvataggioFallito() throws Exception {
        gestore.caricaArchivio();
        byte[] salvato = Files.readAllBytes(fileDati.toPath());
        new File(cartella, "archivio.dat.tmp").mkdir();
        gestore.getArchivio().getAule().put("AL01", new Aula("AL01", "Aula 1", "E1", 0, 50));
        assertThrows(ArchivioException.class, () -> gestore.salvaArchivio());
        assertArrayEquals(salvato, Files.readAllBytes(fileDati.toPath()));
    }

    @Test
    @DisplayName("UTC11.7 – Credenziali valide: e-mail e password lette senza spazi esterni")
    public void testCredenzialiValide() throws Exception {
        scriviCredenziali("email = operatore@unisa.it ", "password= segreta", "riga senza uguale");
        Credenziali c = gestore.leggiCredenziali();
        assertEquals("operatore@unisa.it", c.getEmail());
        assertEquals("segreta", c.getPassword());
    }

    @Test
    @DisplayName("UTC11.8 – Password che contiene '=': viene letta per intero")
    public void testPasswordConUguale() throws Exception {
        scriviCredenziali("email=operatore@unisa.it", "password=a=b");
        assertEquals("a=b", gestore.leggiCredenziali().getPassword());
    }

    @Test
    @DisplayName("UTC11.9 – File delle credenziali assente: errore")
    public void testCredenzialiFileAssente() {
        assertThrows(CredenzialiFileException.class, () -> gestore.leggiCredenziali());
    }

    @Test
    @DisplayName("UTC11.10 – E-mail o password mancanti o vuote: errore")
    public void testCredenzialiIncomplete() throws Exception {
        scriviCredenziali("email=operatore@unisa.it");
        assertThrows(CredenzialiFileException.class, () -> gestore.leggiCredenziali());
        scriviCredenziali("email=operatore@unisa.it", "password=");
        assertThrows(CredenzialiFileException.class, () -> gestore.leggiCredenziali());
        scriviCredenziali("password=segreta");
        assertThrows(CredenzialiFileException.class, () -> gestore.leggiCredenziali());
    }

    @Test
    @DisplayName("UTC11.11 – E-mail senza formato valido: errore")
    public void testCredenzialiEmailNonValida() throws Exception {
        scriviCredenziali("email=operatore", "password=segreta");
        assertThrows(CredenzialiFileException.class, () -> gestore.leggiCredenziali());
    }
}
