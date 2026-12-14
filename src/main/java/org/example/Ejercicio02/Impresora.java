package org.example.Ejercicio02;

public class Impresora {

    private boolean ocupada = false;

    public synchronized void imprimirDocumento(String usuario, String documento) throws InterruptedException {
        while (ocupada) {
            wait();
        }
        ocupada = true;
        try {
            System.out.println(usuario + " imprimiendo " + documento + "...");
            Thread.sleep(700);
            System.out.println("Fin de impresión: " + documento + " (" + usuario + ")");
        } finally {
            ocupada = false;
            notifyAll();
        }
    }
}