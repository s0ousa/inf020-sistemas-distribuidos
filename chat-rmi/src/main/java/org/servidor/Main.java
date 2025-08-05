package org.servidor;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class Main {
    public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(1099); // Porta padrão do RMI
            Servidor servidor = new Servidor();
            Naming.rebind("rmi://localhost/ChatService", servidor);
            System.out.println("Servidor de chat pronto...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
