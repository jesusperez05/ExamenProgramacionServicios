package org.example.Ejercicio03;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Optional;
import java.util.Scanner;

public class AgendaClient implements Runnable {

    public static final String HOST_SERVIDOR = "localhost";
    public static final int PUERTO_SERVIDOR = AgendaServer.PUERTO;

    private Socket socket;
    private AgendaServer agenda;

    public AgendaClient(Socket socket, AgendaServer agenda) {
        this.socket = socket;
        this.agenda = agenda;
    }

    @Override
    public void run() {
        try (Socket s = socket;
             BufferedReader entrada = new BufferedReader(new InputStreamReader(s.getInputStream()));
             PrintWriter salida = new PrintWriter(s.getOutputStream(), true)) {
            boolean salir = false;
            while (!salir) {
                String linea = entrada.readLine();
                if (linea == null) {
                    salir = true;
                } else {
                    System.out.println("[SERVIDOR] " + s.getInetAddress() + ":" + s.getPort() + " -> " + linea);
                    salida.println(procesarComando(linea.trim()));
                    salir = linea.trim().equals("EXIT");
                }
            }
        } catch (IOException e) {
            System.err.println("[SERVIDOR] Error con el cliente: " + e.getMessage());
        }
    }

    private String procesarComando(String linea) {
        String[] partes = linea.split(" ");
        String respuesta;
        if (partes[0].equals("ADD") && partes.length == 3) {
            agenda.guardar(partes[1], partes[2]);
            respuesta = "OK_GUARDADO";
        } else if (partes[0].equals("SEARCH") && partes.length == 2) {
            respuesta = buscar(partes[1]);
        } else if (linea.equals("LIST")) {
            respuesta = agenda.estaVacia() ? "AGENDA_VACIA" : agenda.listar();
        } else if (linea.equals("EXIT")) {
            respuesta = "ADIOS";
        } else {
            respuesta = "COMANDO_NO_VALIDO";
        }
        return respuesta;
    }

    private String buscar(String nombre) {
        Optional<String> telefono = agenda.buscar(nombre);
        String respuesta = "NO_ENCONTRADO";
        if (telefono.isPresent()) {
            respuesta = "TELEFONO: " + telefono.get();
        }
        return respuesta;
    }

    public static void main(String[] args) {
        try (Socket socket = new Socket(HOST_SERVIDOR, PUERTO_SERVIDOR);
             BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);
             Scanner teclado = new Scanner(System.in)) {
            System.out.println("Comandos ADD <Nombre> <Telefono> | SEARCH <Nombre> | LIST | EXIT");
            boolean salir = false;
            while (!salir) {
                String comando = teclado.nextLine().trim();
                salida.println(comando);
                String respuesta = entrada.readLine();
                if (respuesta == null) {
                    System.out.println("[CLIENTE] El servidor ha cerrado la conexión");
                    salir = true;
                } else {
                    System.out.println("Servidor -> " + respuesta);
                    salir = comando.equals("EXIT");
                }
            }
        } catch (IOException e) {
            System.err.println("[CLIENTE] Error de conexión: " + e.getMessage());
        }
    }
}
