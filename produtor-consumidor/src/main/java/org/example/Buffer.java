package org.example;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.Semaphore;

public class Buffer {
    private static final int TAMANHO_BUFFER = 5;
    private final Queue<Integer> fila = new LinkedList<>();

    private final Semaphore mutex = new Semaphore(1);
    private final Semaphore cheio = new Semaphore(0);
    private final Semaphore vazio = new Semaphore(TAMANHO_BUFFER);

    public void produzir(int item) throws InterruptedException {
        vazio.acquire();
        mutex.acquire();

        fila.add(item);
        System.out.println("Produtor produziu o item  " + item);

        mutex.release();
        cheio.release();
        System.out.println(fila);
    }

    public int consumir() throws InterruptedException {
        cheio.acquire();
        mutex.acquire();

        int item = fila.remove();
        System.out.println("Consumidor consumiu o item " + item);

        mutex.release();
        vazio.release();

        System.out.println(fila);
        return item;
    }
}

