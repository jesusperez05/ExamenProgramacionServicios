package org.example.Ejercicio01;

import java.util.Scanner;

public class ConversionDecimalBinario extends Thread {

    private int numero;
    private String binario;

    public ConversionDecimalBinario(int numero) {
        this.numero = numero;
        this.binario = "";
    }

    @Override
    public void run() {
        if (numero >= 0) {
            if (numero < 2) {
                binario = String.valueOf(numero);
            } else {
                ConversionDecimalBinario hilo = new ConversionDecimalBinario(numero / 2);
                hilo.start();
                try {
                    hilo.join();
                    binario = hilo.getBinario() + numero % 2;
                } catch (InterruptedException e) {
                    System.out.println("Hilo interrumpido al convertir " + numero);
                    Thread.currentThread().interrupt();
                }
            }
        } else  {
            binario = "número no válido, debe ser positivo";
        }
    }

    public String getBinario() {
        return binario;
    }
}