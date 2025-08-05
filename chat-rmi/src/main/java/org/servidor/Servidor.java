package org.servidor;

import org.cliente.ClienteInterface;

import java.rmi.*;
import java.rmi.server.*;
import java.util.*;

public class Servidor extends UnicastRemoteObject implements ServidorInterface {

    private List<ClienteInterface> clientes;

    public Servidor() throws RemoteException {
        super();
        clientes = new ArrayList<>();
    }

    @Override
    public synchronized void registrarCliente(ClienteInterface cliente) throws RemoteException {
        clientes.add(cliente);
        System.out.println("Novo cliente conectado.");
    }

    @Override
    public synchronized void enviarMensagem(String nome, String mensagem) throws RemoteException {
        String texto = nome + ": " + mensagem;
        System.out.println(texto);

        for (ClienteInterface cliente : clientes) {
            try {
                cliente.receberMensagem(texto);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
