/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package osorioespinoza_20102025;

/**
 *
 * @author yesspc
 */
public class Main {
    public static void main(String[] args) {
        Pila miPila = new Pila();

        // Pruebas de los metodos
        miPila.push(10);
        miPila.push(20);
        miPila.push(30);

        miPila.mostrar();     // Muestra todos los elementos
        miPila.peek();        // Muestra el elemento en la cima
        miPila.pop();         // Elimina el último elemento
        miPila.mostrar();     // Muestra la pila actualizada
    }
}
