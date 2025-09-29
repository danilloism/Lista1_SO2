package br.com.so2.lista01.exercicio04;

import java.util.concurrent.BlockingQueue;

public class Processador implements Runnable {
    private final BlockingQueue<Item> entrada;
    private final BlockingQueue<Item> saida;

    public Processador(BlockingQueue<Item> entrada, BlockingQueue<Item> saida) {
        this.entrada = entrada;
        this.saida = saida;
    }

    @Override
    public void run() {
        try {
            while (true) {
                Item item = entrada.take();
                // Se receber a "poison pill", repassa e termina
                if (item == Capturador.POISON_PILL) {
                    System.out.println("Processador: Poison pill recebida. Repassando e terminando.");
                    saida.put(item);
                    break;
                }
                System.out.println("Processador: Processando " + item);
                item.setData(item.getData().toUpperCase()); // Simula processamento
                saida.put(item);
                Thread.sleep(100); // Simula trabalho de processamento
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}