package com.uthh.edd.unidad2.colas;

/**
 * Clase de prueba: demuestra cada operacion de la cola y el orden FIFO.
 *
 * @author Jonathan Aldair De la Cruz Hernandez
 */
public class Main {

    public static void main(String[] args) {
        cola<Integer> c = new cola<>();

        System.out.println("1. Cola recien creada");
        System.out.println("estaVacia: " + c.estaVacia());
        System.out.println(c + "   tamanio: " + c.getTamanio());
        System.out.println();

        System.out.println("2. enqueue");
        int[] datos = {10, 20, 30, 40};
        for (int d : datos) {
            c.enqueue(d);
            System.out.println("enqueue(" + d + ") -> " + c);
        }
        System.out.println("tamanio: " + c.getTamanio());
        System.out.println();

        System.out.println("3. peek (no quita el elemento)");
        System.out.println("peek() -> " + c.peek());
        System.out.println(c + "   tamanio: " + c.getTamanio());
        System.out.println();

        System.out.println("4. dequeue (orden FIFO)");
        while (!c.estaVacia()) {
            System.out.println("dequeue() -> " + c.dequeue() + "   " + c);
        }
        System.out.println("estaVacia: " + c.estaVacia());
        System.out.println();

        System.out.println("5. Cola vacia: manejo de excepciones");
        try {
            c.dequeue();
        } catch (IllegalStateException e) {
            System.out.println("dequeue() -> " + e.getMessage());
        }
        try {
            c.peek();
        } catch (IllegalStateException e) {
            System.out.println("peek() -> " + e.getMessage());
        }
        System.out.println();

        System.out.println("6. Reutilizar la cola tras vaciarla (frente y fin se reinician)");
        c.enqueue(1);
        c.enqueue(2);
        c.enqueue(3);
        System.out.println(c + "   frente: " + c.peek());
        System.out.println("dequeue() -> " + c.dequeue());
        c.enqueue(4);
        System.out.println(c + "   tamanio: " + c.getTamanio());
        System.out.println();

        System.out.println("7. Cola generica con String (turnos de atencion)");
        cola<String> turnos = new cola<>();
        turnos.enqueue("Ana");
        turnos.enqueue("Luis");
        turnos.enqueue("Maria");
        while (!turnos.estaVacia()) {
            System.out.println("Atendiendo a: " + turnos.dequeue());
        }
    }
}
