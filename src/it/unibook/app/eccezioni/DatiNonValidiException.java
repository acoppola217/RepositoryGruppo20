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
public class DatiNonValidiException extends UniBookException{

    /**
     * Creates a new instance of <code>DatiNonValidiException</code> without
     * detail message.
     */
    public DatiNonValidiException() {
    }

    /**
     * Constructs an instance of <code>DatiNonValidiException</code> with the
     * specified detail message.
     *
     * @param msg the detail message.
     */
    public DatiNonValidiException(String msg) {
        super(msg);
    }
}
