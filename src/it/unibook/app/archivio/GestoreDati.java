/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unibook.app.archivio;

import it.unibook.app.eccezioni.ArchivioException;
import it.unibook.app.eccezioni.CredenzialiFileException;
import it.unibook.app.entita.Credenziali;
import java.io.File;

/**
 *
 * @author acer
 */
public class GestoreDati {
    
    private File fileDati;
    private File fileCredenziali;
    private Archivio archivio;
    
    public GestoreDati(File fileDati, File fileCredenziali){}
    
    public Archivio getArchivio(){}
    
    public void caricaArchivio() throws ArchivioException{}
    
    public void salvaArchivio() throws ArchivioException{}

    public Credenziali leggiCredenziali() throws CredenzialiFileException{}
}
