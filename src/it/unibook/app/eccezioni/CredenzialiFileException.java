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
public class CredenzialiFileException extends UniBookException{

    /**
     * Creates a new instance of <code>CredenzialiFileException</code> without
     * detail message.
     */
    public CredenzialiFileException() {
    }

    /**
     * Constructs an instance of <code>CredenzialiFileException</code> with the
     * specified detail message.
     *
     * @param msg the detail message.
     */
    public CredenzialiFileException(String msg) {
        super(msg);
    }
}
