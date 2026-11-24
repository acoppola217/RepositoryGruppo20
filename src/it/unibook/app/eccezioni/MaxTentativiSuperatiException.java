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
public class MaxTentativiSuperatiException extends UniBookException{

    /**
     * Creates a new instance of <code>MaxTentativiSuperatiException</code>
     * without detail message.
     */
    public MaxTentativiSuperatiException() {
    }

    /**
     * Constructs an instance of <code>MaxTentativiSuperatiException</code> with
     * the specified detail message.
     *
     * @param msg the detail message.
     */
    public MaxTentativiSuperatiException(String msg) {
        super(msg);
    }
}
