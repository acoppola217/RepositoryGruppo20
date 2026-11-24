/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unibook.app.eccezioni;

/**
 *
 * @author chicc
 */
public class ArchivioException extends UniBookException{

    /**
     * Creates a new instance of <code>ArchivioException</code> without detail
     * message.
     */
    public ArchivioException() { 
    }

    /**
     * Constructs an instance of <code>ArchivioException</code> with the
     * specified detail message.
     *
     * @param msg the detail message.
     */
    public ArchivioException(String msg) {
        super(msg);
    }
}
//...
