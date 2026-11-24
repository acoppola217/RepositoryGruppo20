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
public class ElementoNonTrovatoException extends UniBookException{

    /**
     * Creates a new instance of <code>ElementoNonTrovatoException</code>
     * without detail message.
     */
    public ElementoNonTrovatoException() {
    }

    /**
     * Constructs an instance of <code>ElementoNonTrovatoException</code> with
     * the specified detail message.
     *
     * @param msg the detail message.
     */
    public ElementoNonTrovatoException(String msg) {
        super(msg);
    }
}
