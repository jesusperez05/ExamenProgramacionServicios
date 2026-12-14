package org.example.Ejercicio02;

public class Trabajador implements Runnable {

    private String nombre;
    private Impresora impresora;

    public Trabajador(String nombre, Impresora impresora) {
        this.nombre = nombre;
        this.impresora = impresora;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= 2; i++) {
                impresora.imprimirDocumento(nombre, "Doc_" + nombre + "_" + i + ".pdf");
            }
        } catch (InterruptedException e) {
            System.out.println(nombre + " interrumpido");
            Thread.currentThread().interrupt();
        }
    }
}