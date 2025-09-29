package br.com.so2.lista01.exercicio04;

import java.util.concurrent.BlockingQueue;

public class Gravador implements Runnable {
    private final BlockingQueue<Item> entrada;

    public Gravador(BlockingQueue<Item> entrada) {
        this.entrada = entrada;
    }

    @Override
    public void run() {
        try {
            while (true) {
                Item item = entrada.take();
                // Se receber a "poison pill", termina
                if (item == Capturador.POISON_PILL) {
                    System.out.println("Gravador: Poison pill recebida. Terminando.");
                    break;
                }
                System.out.println("Gravador: Gravando " + item);
                Thread.sleep(20); // Simula trabalho de gravação
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}