/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cola;

/**
 *
 * @author leonel
 */

public class PruebaCola {

   
    public static void main(String[] args) {
        Cola cola = new Cola();
        
        System.setOut(new java.io.PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        System.out.println("=== PRUEBA DE ESTRUCTURA DE DATOS DINÁMICA: COLA (FIFO) ===\n");

        
        System.out.println("1. Verificación inicial:");
        System.out.println("¿La cola está vacía? " + cola.isEmpty());
        System.out.println("Tamaño inicial: " + cola.size());
        cola.mostrarCola();

        
        System.out.println("\n2. Encolando elementos (10, 20, 30, 40) por el final:");
        int[] elementos = {10, 20, 30, 40};
        for (int elemento : elementos) {
            System.out.println("-> enqueue(" + elemento + ")");
            cola.enqueue(elemento);
            cola.mostrarCola();
        }

   
        System.out.println("\n3. Consultando el frente sin eliminar (peek):");
        System.out.println("Elemento en el frente: " + cola.peek());
        System.out.println("Tamaño después de peek(): " + cola.size());

        
        System.out.println("\n4. Desencolando elementos en orden FIFO (primero en entrar, primero en salir):");
        while (!cola.isEmpty()) {
            int atendido = cola.dequeue();
            System.out.println("<- dequeue() atendió a: " + atendido);
            cola.mostrarCola();
        }

    
        System.out.println("\n5. Validación de excepciones en cola vacía:");
        System.out.println("¿La cola está vacía ahora? " + cola.isEmpty());
        try {
            cola.peek();
        } catch (RuntimeException e) {
            System.out.println("Excepción capturada en peek(): " + e.getMessage());
        }

        try {
            cola.dequeue();
        } catch (RuntimeException e) {
            System.out.println("Excepción capturada en dequeue(): " + e.getMessage());
        }

        System.out.println("\n=== PRUEBAS FINALIZADAS EXITOSAMENTE ===");
    }
}