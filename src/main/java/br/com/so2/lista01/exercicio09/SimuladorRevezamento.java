package br.com.so2.lista01.exercicio09;

import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class SimuladorRevezamento {
    public static void executar() throws InterruptedException {
        final int TAMANHO_EQUIPE = 5; // K = 5
        final AtomicInteger rodadasCompletas = new AtomicInteger(0);

        // A ação da barreira é executada quando todos os corredores chegam
        Runnable acaoBarreira = () -> {
            int rodada = rodadasCompletas.incrementAndGet();
            System.out.println(">>> Equipe completou a rodada " + rodada + "! Próxima perna... <<<");
        };

        CyclicBarrier barreira = new CyclicBarrier(TAMANHO_EQUIPE, acaoBarreira);
        ExecutorService executor = Executors.newFixedThreadPool(TAMANHO_EQUIPE);

        System.out.println("Iniciando a corrida de revezamento por 10 segundos...");
        for (int i = 0; i < TAMANHO_EQUIPE; i++) {
            executor.submit(new CorredorRevezamento(i, barreira));
        }

        TimeUnit.SECONDS.sleep(10);
        executor.shutdownNow();
        executor.awaitTermination(2, TimeUnit.SECONDS);

        System.out.println("\n--- Fim da Corrida ---");
        System.out.println("Total de rodadas completas: " + rodadasCompletas.get());
    }
}