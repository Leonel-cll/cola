/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.cola;

/**
 *
 * @author leonel
 */
public class Cola {

    private Nodo frente;
    private Nodo fin;
    private int tamanio;

    
    public Cola() {
        this.frente = null;
        this.fin = null;
        this.tamanio = 0;
    }

    
    public void enqueue(int dato) {
        Nodo nuevo = new Nodo(dato);
        if (isEmpty()) {
            frente = nuevo;
            fin = nuevo;
        } else {
            fin.setSiguiente(nuevo);
            fin = nuevo;
        }
        tamanio++;
    }

    
    public int dequeue() {
        if (isEmpty()) {
            throw new RuntimeException("Cola vacía: no es posible desencolar elementos.");
        }
        int valor = frente.getDato();
        frente = frente.getSiguiente();
        if (frente == null) {
            fin = null;
        }
        tamanio--;
        return valor;
    }

  
    public int peek() {
        if (isEmpty()) {
            throw new RuntimeException("Cola vacía: no hay elementos para consultar en el frente.");
        }
        return frente.getDato();
    }

    
    public boolean isEmpty() {
        return frente == null;
    }

    
    public int size() {
        return tamanio;
    }

    
    public void mostrarCola() {
        if (isEmpty()) {
            System.out.println("Estado de la cola: [VACÍA] -> null");
            return;
        }
        System.out.print("Estado de la cola (frente -> fin): ");
        Nodo actual = frente;
        while (actual != null) {
            System.out.print(actual.getDato() + " -> ");
            actual = actual.getSiguiente();
        }
        System.out.println("null | Tamaño: " + tamanio);
    }
}
