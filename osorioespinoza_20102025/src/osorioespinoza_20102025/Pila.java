/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package osorioespinoza_20102025;

/**
 *
 * @author yesspc
 */
import java.util.ArrayList;

public class Pila {
    private ArrayList<Integer> elementos;

    public Pila() {
        elementos = new ArrayList<>();
    }

    // Agrega un elemento a la pila
    public void push(int valor) {
        elementos.add(valor);
        System.out.println("Agregado: " + valor);
    }

    // Elimina el ultimo elemento de la pila
    public int pop() {
        if (!elementos.isEmpty()) {
            int eliminado = elementos.remove(elementos.size() - 1);
            System.out.println("Eliminado: " + eliminado);
            return eliminado;
        } else {
            System.out.println("La pila está vacía.");
            return -1;
        }
    }

    // Muestra el elemento en la cima de la pila
    public int peek() {
        if (!elementos.isEmpty()) {
            int cima = elementos.get(elementos.size() - 1);
            System.out.println("Elemento en la cima: " + cima);
            return cima;
        } else {
            System.out.println("La pila está vacía.");
            return -1;
        }
    }

    // Muestra todos los elementos de la pila
    public void mostrar() {
        System.out.println("Contenido de la pila: " + elementos);
    }
}
