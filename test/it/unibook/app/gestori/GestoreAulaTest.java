/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unibook.app.gestori;

import it.unibook.app.entita.Aula;
import it.unibook.app.archivio.GestoreDatiStub;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author andre
 */
public class GestoreAulaTest {
    
    public GestoreAulaTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of verificaInserimento method, of class GestoreAula.
     */
    @Test
    public void testVerificaInserimento() throws Exception {
        System.out.println("verificaInserimento");
        String codice = "";
        String nome = "";
        String edificio = "";
        int piano = 0;
        int capienza = 0;
        GestoreAula instance = null;
        instance.verificaInserimento(codice, nome, edificio, piano, capienza);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of inserisciAula method, of class GestoreAula.
     */
    @Test
    public void testInserisciAula() throws Exception {
        System.out.println("inserisciAula");
        String codice = "";
        String nome = "";
        String edificio = "";
        int piano = 0;
        int capienza = 0;
        GestoreAula instance = null;
        instance.inserisciAula(codice, nome, edificio, piano, capienza);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of verificaModifica method, of class GestoreAula.
     */
    @Test
    public void testVerificaModifica() throws Exception {
        System.out.println("verificaModifica");
        String codice = "";
        String nome = "";
        String edificio = "";
        int piano = 0;
        int capienza = 0;
        GestoreAula instance = null;
        instance.verificaModifica(codice, nome, edificio, piano, capienza);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of modificaAula method, of class GestoreAula.
     */
    @Test
    public void testModificaAula() throws Exception {
        System.out.println("modificaAula");
        String codice = "";
        String nome = "";
        String edificio = "";
        int piano = 0;
        int capienza = 0;
        GestoreAula instance = null;
        instance.modificaAula(codice, nome, edificio, piano, capienza);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of verificaEliminazione method, of class GestoreAula.
     */
    @Test
    public void testVerificaEliminazione() throws Exception {
        System.out.println("verificaEliminazione");
        String codice = "";
        LocalDateTime adesso = null;
        GestoreAula instance = null;
        instance.verificaEliminazione(codice, adesso);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of eliminaAula method, of class GestoreAula.
     */
    @Test
    public void testEliminaAula() throws Exception {
        System.out.println("eliminaAula");
        String codice = "";
        LocalDateTime adesso = null;
        GestoreAula instance = null;
        instance.eliminaAula(codice, adesso);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of ricercaPerNome method, of class GestoreAula.
     */
    @Test
    public void testRicercaPerNome() {
        System.out.println("ricercaPerNome");
        String testo = "";
        GestoreAula instance = null;
        List<Aula> expResult = null;
        List<Aula> result = instance.ricercaPerNome(testo);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of ricercaPerCodice method, of class GestoreAula.
     */
    @Test
    public void testRicercaPerCodice() {
        System.out.println("ricercaPerCodice");
        String testo = "";
        GestoreAula instance = null;
        List<Aula> expResult = null;
        List<Aula> result = instance.ricercaPerCodice(testo);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of ricercaPerCapienzaMinima method, of class GestoreAula.
     */
    @Test
    public void testRicercaPerCapienzaMinima() throws Exception {
        System.out.println("ricercaPerCapienzaMinima");
        int capienzaMinima = 0;
        GestoreAula instance = null;
        List<Aula> expResult = null;
        List<Aula> result = instance.ricercaPerCapienzaMinima(capienzaMinima);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of ricercaAuleDisponibili method, of class GestoreAula.
     */
    @Test
    public void testRicercaAuleDisponibili() throws Exception {
        System.out.println("ricercaAuleDisponibili");
        LocalDate data = null;
        LocalTime oraInizio = null;
        LocalTime oraFine = null;
        GestoreAula instance = null;
        List<Aula> expResult = null;
        List<Aula> result = instance.ricercaAuleDisponibili(data, oraInizio, oraFine);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getAuleTotali method, of class GestoreAula.
     */
    @Test
    public void testGetAuleTotali() {
        System.out.println("getAuleTotali");
        GestoreAula instance = null;
        List<Aula> expResult = null;
        List<Aula> result = instance.getAuleTotali();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getAuleLibereGiornata method, of class GestoreAula.
     */
    @Test
    public void testGetAuleLibereGiornata() {
        System.out.println("getAuleLibereGiornata");
        LocalDate data = null;
        GestoreAula instance = null;
        List<Aula> expResult = null;
        List<Aula> result = instance.getAuleLibereGiornata(data);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
