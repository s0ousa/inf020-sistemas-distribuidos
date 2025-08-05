package org.servidor;

import org.cliente.ClienteInterface;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface ServidorInterface extends Remote {
    void registrarCliente(ClienteInterface cliente) throws RemoteException;
    void enviarMensagem(String nome, String mensagem) throws RemoteException;
}
