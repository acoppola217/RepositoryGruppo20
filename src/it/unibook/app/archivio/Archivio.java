/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unibook.app.archivio;

import it.unibook.app.entita.Aula;
import it.unibook.app.entita.Docente;
import it.unibook.app.entita.Prenotazione;
import java.io.Serializable;
import java.util.Map;
import java.util.TreeMap;

/**
 *
 * @author acer
 */
public class Archivio  implements Serializable{
    
    private int ultimoID;
    private int ultimoSerie;
    
    private Map<String, Docente> docenti;
    private TreeMap<String, Aula> aule;
    private Map<Integer, Prenotazione> prenotazioni;
    
    public Archivio(int ultimoID, int ultimoSerie){}
    
    public String nuovoIDPrenotazione(){}
    
    public String nuovoIDSerie(){}
}
