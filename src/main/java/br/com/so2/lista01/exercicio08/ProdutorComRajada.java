package br.com.so2.lista01.exercicio08;

import br.com.so2.lista01.exercicio02.BufferCircular;
import java.util.Random;

public class ProdutorComRajada implements Runnable {
    private final BufferCircular<Integer> buffer;
    private final Random random = new Random();

    public ProdutorComRajada(BufferCircular<Integer> buffer) {
        this.buffer = buffer;
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                // Fase de Rajada (Burst)
                System.out.println("Produtor em modo RAJADA.");
                for (int i = 0; i < 20; i++) {
                    buffer.put(random.nextInt(1000));
                    Thread.sleep(10); // Produção rápida
                }

                // Fase de Ociosidade
                System.out.println("Produtor em modo OCIOSO.");
                Thread.sleep(2000); // Pausa longa
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}