package com.uthh.edd.unidad2.colas;

/**
 * Nodo de una cola generica.
 * Guarda un dato de tipo T y un enlace al nodo que esta detras de el.
 *
 * @param <T> tipo de dato que almacena el nodo
 * @author Jonathan Aldair De la Cruz Hernandez
 */
public class nodoCola<T> {
    private T dato;
    private nodoCola<T> siguiente;

    /** Crea un nodo sin enlace (siguiente en null). */
    public nodoCola(T x) {
        dato = x;
        siguiente = null;
    }

    /**
     * @return the dato
     */
    public T getDato() {
        return dato;
    }

    /**
     * @param dato the dato to set
     */
    public void setDato(T dato) {
        this.dato = dato;
    }

    /**
     * @return the siguiente
     */
    public nodoCola<T> getSiguiente() {
        return siguiente;
    }

    /**
     * @param siguiente the siguiente to set
     */
    public void setSiguiente(nodoCola<T> siguiente) {
        this.siguiente = siguiente;
    }
}
