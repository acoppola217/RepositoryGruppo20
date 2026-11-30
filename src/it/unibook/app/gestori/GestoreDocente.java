/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unibook.app.gestori;

import it.unibook.app.archivio.GestoreDati;
import it.unibook.app.entita.Docente;
import it.unibook.app.entita.Prenotazione;
import it.unibook.app.eccezioni.*;
import java.time.LocalDateTime;

import java.util.List;
import java.util.ArrayList;

/**
 *
 * @author chicc
 */
public class GestoreDocente {
    
    private GestoreDati gestoreDati;

    public GestoreDocente(GestoreDati gestoreDati) {

        //da implementare

    }

    public void inserisciDocente(String email, String nome, String cognome) throws DatiNonValidiException, ElementoDuplicatoException, ArchivioException {

        //da implementare

    }

    public void modificaDocente(String email, String nome, String cognome) throws DatiNonValidiException, ElementoNonTrovatoException, ArchivioException {

        //da implementare

    }

    public void eliminaDocente(String email, LocalDateTime adesso) throws ElementoNonTrovatoException, CancellazioneNegataException, ArchivioException {

        //da implementare

    }

    public List<Docente> ricercaDocente(String testo) {

        //da implementare

    }


    public List<Docente> getDocentiTotali() {

        //da implementare

    }

}
