/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unibook.app.archivio;

import it.unibook.app.entita.Credenziali;
import java.io.File;
import java.io.IOException;
/**
 *
 * @author acer
 */
public class GestoreDati {
    
    private File fileDati;
    private File fileCredenziali;
    
    public GestoreDati(File fileDati, File fileCredenziali){}
    
    public Archivio getArchivio(){}
    
    public Archivio caricaArchivio(File file){}
    
    public void salvaArchivio(Archivio archivio){}

    public Credenziali leggiCredenziali() throws IOException{}
}
