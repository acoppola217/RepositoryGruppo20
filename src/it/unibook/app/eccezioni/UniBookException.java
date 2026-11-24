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
public class UniBookException extends Exception{

    /**
     * Creates a new instance of <code>UniBookException</code> without detail
     * message.
     */
    public UniBookException() {
    }

    /**
     * Constructs an instance of <code>UniBookException</code> with the
     * specified detail message.
     *
     * @param msg the detail message.
     */
    public UniBookException(String msg) {
        super(msg);
    }
}
