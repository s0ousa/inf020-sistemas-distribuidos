package org.cliente;

import org.servidor.ServidorInterface;

import java.rmi.Naming;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Seu nome: ");
            String nome = scanner.nextLine();

            Cliente cliente = new Cliente(nome);
            ServidorInterface chat = (ServidorInterface) Naming.lookup("rmi://localhost/ChatService");

            chat.registrarCliente(cliente);

            System.out.println("Digite mensagens (ou 'sair' para encerrar):");
            while (true) {
                String texto = scanner.nextLine();
                if (texto.equalsIgnoreCase("sair")) break;
                chat.enviarMensagem(nome, texto);
            }

            System.exit(0);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
