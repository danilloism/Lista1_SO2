package br.com.so2.lista01.exercicio04;

import java.util.concurrent.BlockingQueue;

public class Capturador implements Runnable {
    private final BlockingQueue<Item> saida;
    private final int totalItens;
    public static final Item POISON_PILL = new Item(-1, "POISON");

    public Capturador(BlockingQueue<Item> saida, int totalItens) {
        this.saida = saida;
        this.totalItens = totalItens;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < totalItens; i++) {
                Item item = new Item(i, "Dado Original " + i);
                System.out.println("Capturador: Produziu " + item);
                saida.put(item);
                Thread.sleep(50); // Simula trabalho de captura
            }
            // Envia a "poison pill" para sinalizar o fim da produção
            System.out.println("Capturador: Fim da produção. Enviando poison pill.");
            saida.put(POISON_PILL);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}