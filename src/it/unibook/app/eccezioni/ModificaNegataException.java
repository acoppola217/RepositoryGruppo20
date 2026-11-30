/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unibook.app.eccezioni;

/**
 *
 * @author Acer
 */
public class ModificaNegataException extends UniBookException{

    /**
     * Creates a new instance of <code>ModificaNegataException</code> without
     * detail message.
     */
    public ModificaNegataException() {
    }

    /**
     * Constructs an instance of <code>ModificaNegataException</code> with the
     * specified detail message.
     *
     * @param msg the detail message.
     */
    public ModificaNegataException(String msg) {
        super(msg);
    }
}
