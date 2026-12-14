package org.example.Ejercicio02;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Impresora impresora = new Impresora();
        Thread[] hilos = new Thread[5];
        for (int i = 0; i < hilos.length; i++) {
            hilos[i] = new Thread(new Trabajador("Empleado-" + (i + 1), impresora));
            hilos[i].start();
        }
        for (Thread hilo : hilos) {
            hilo.join();
        }
        System.out.println("Todos los trabajos de impresión han finalizado.");
    }
}