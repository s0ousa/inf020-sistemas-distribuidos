package org.cliente;

import org.servidor.ServidorInterface;

import java.rmi.*;
import java.rmi.server.*;
import java.util.Scanner;

public class Cliente extends UnicastRemoteObject implements ClienteInterface {

    private String nome;

    public Cliente(String nome) throws RemoteException {
        super();
        this.nome = nome;
    }

    @Override
    public void receberMensagem(String mensagem) throws RemoteException {
        System.out.println(mensagem);
    }

}
