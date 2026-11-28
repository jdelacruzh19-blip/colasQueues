package com.uthh.edd.unidad2.colas;

/**
 * Cola generica (FIFO: primero en entrar, primero en salir) implementada
 * con nodos enlazados. El apuntador frente senala al elemento que sera
 * atendido primero y el apuntador fin al ultimo que se encolo.
 *
 * @param <T> tipo de dato que almacena la cola
 * @author Jonathan Aldair De la Cruz Hernandez
 */
public class cola<T> {
    private nodoCola<T> frente;
    private nodoCola<T> fin;
    private int tamanio;

    /** Crea una cola vacia. */
    public cola() {
        frente = null;
        fin = null;
        tamanio = 0;
    }

    /** @return numero de elementos que tiene la cola. */
    public int getTamanio() {
        return tamanio;
    }

    /** @return true si la cola no tiene elementos. */
    public boolean estaVacia() {
        if (frente == null) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * Agrega un elemento al final de la cola.
     *
     * @param valor dato a encolar
     */
    public void enqueue(T valor) {
        nodoCola<T> nuevo = new nodoCola<>(valor);
        if (estaVacia()) {
            frente = nuevo;            // primer elemento: es a la vez frente y fin
        } else {
            fin.setSiguiente(nuevo);   // se engancha despues del ultimo actual
        }
        fin = nuevo;
        tamanio++;
    }

    /**
     * Quita y devuelve el elemento del frente.
     *
     * @return dato que estaba en el frente
     * @throws IllegalStateException si la cola esta vacia
     */
    public T dequeue() {
        if (estaVacia()) {
            throw new IllegalStateException("No se puede desencolar con la cola vacia");
        }
        T valor = frente.getDato();
        frente = frente.getSiguiente(); // el segundo elemento pasa a ser el nuevo frente
        if (frente == null) {
            fin = null;                 // la cola quedo vacia: tambien se limpia el fin
        }
        tamanio--;
        return valor;
    }

    /**
     * Devuelve el elemento del frente sin quitarlo.
     *
     * @return dato que esta en el frente
     * @throws IllegalStateException si la cola esta vacia
     */
    public T peek() {
        if (estaVacia()) {
            throw new IllegalStateException("No hay frente con la cola vacia");
        }
        return frente.getDato();
    }

    /** Muestra la cola del frente al fin, p. ej. frente->[10]->[20]->[30]<-fin */
    @Override
    public String toString() {
        String res = "frente->";
        nodoCola<T> aux = frente;
        while (aux != null) {
            res += "[" + aux.getDato() + "]->";
            aux = aux.getSiguiente();
        }
        res += "null";
        return res;
    }
}
