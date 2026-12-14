package org.example.Ejercicio01;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Introduzca el número que desea convertir a binario: ");
            int numero = sc.nextInt();
            ConversionDecimalBinario conversion = new ConversionDecimalBinario(numero);
            conversion.start();
            conversion.join();
            System.out.println("El número " + numero + " en binario es " + conversion.getBinario());
        }
    }
}