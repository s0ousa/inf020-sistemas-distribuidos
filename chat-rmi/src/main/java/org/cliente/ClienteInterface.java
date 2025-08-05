package org.cliente;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface ClienteInterface extends Remote {
    void receberMensagem(String mensagem) throws RemoteException;
}
