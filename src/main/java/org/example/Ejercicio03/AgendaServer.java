package org.example.Ejercicio03;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

public class AgendaServer {

    public static final int PUERTO = 5150;

    private Map<String, String> contactos = new LinkedHashMap<>();

    public synchronized void guardar(String nombre, String telefono) {
        contactos.put(nombre, telefono);
    }

    public synchronized Optional<String> buscar(String nombre) {
        return Optional.ofNullable(contactos.get(nombre));
    }

    public synchronized String listar() {
        StringBuilder lista = new StringBuilder();
        for (Map.Entry<String, String> contacto : contactos.entrySet()) {
            if (lista.length() > 0) {
                lista.append("; ");
            }
            lista.append(contacto.getKey()).append(": ").append(contacto.getValue());
        }
        return lista.toString();
    }

    public synchronized boolean estaVacia() {
        return contactos.isEmpty();
    }

    public static void main(String[] args) {
        AgendaServer agenda = new AgendaServer();
        try (ServerSocket servidor = new ServerSocket(PUERTO)) {
            System.out.println("AgendaServer TCP escuchando en puerto " + PUERTO);
            while (!servidor.isClosed()) {
                Socket cliente = servidor.accept();
                new Thread(new AgendaClient(cliente, agenda)).start();
            }
        } catch (IOException e) {
            System.err.println("[SERVIDOR] Error: " + e.getMessage());
        }
    }
}