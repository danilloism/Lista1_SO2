package br.com.so2.lista01.exercicio07;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class JantarDosFilosofos {
    public static void executar() throws InterruptedException {
        final int NUM_FILOSOFOS = 5;

        System.out.println("--- Solução com Ordenação de Garfos ---");
        rodarSimulacao(NUM_FILOSOFOS, true);

        System.out.println("\n--- Solução com Semáforo (Garçom) ---");
        rodarSimulacao(NUM_FILOSOFOS, false);
    }

    private static void rodarSimulacao(int numFilosofos, boolean usarOrdenacao) throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(numFilosofos);
        Lock[] garfos = new ReentrantLock[numFilosofos];
        for (int i = 0; i < numFilosofos; i++) {
            garfos[i] = new ReentrantLock();
        }

        if (usarOrdenacao) {
            for (int i = 0; i < numFilosofos; i++) {
                Lock garfoEsquerda = garfos[i];
                Lock garfoDireita = garfos[(i + 1) % numFilosofos];
                executor.submit(new FilosofoComOrdenacao(i, garfoEsquerda, garfoDireita));
            }
        } else {
            Semaphore garcom = new Semaphore(numFilosofos - 1);
            for (int i = 0; i < numFilosofos; i++) {
                Lock garfoEsquerda = garfos[i];
                Lock garfoDireita = garfos[(i + 1) % numFilosofos];
                executor.submit(new FilosofoComSemaforo(i, garfoEsquerda, garfoDireita, garcom));
            }
        }

        // Deixa a simulação rodar por 5 segundos
        Thread.sleep(5000);
        executor.shutdownNow(); // Interrompe todos os filósofos
        executor.awaitTermination(1, TimeUnit.SECONDS);
        System.out.println("Jantar encerrado.");
    }
}