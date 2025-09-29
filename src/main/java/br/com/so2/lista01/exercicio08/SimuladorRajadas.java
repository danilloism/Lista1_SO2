package br.com.so2.lista01.exercicio08;

import br.com.so2.lista01.exercicio02.BufferCircular;
import br.com.so2.lista01.exercicio02.Consumidor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class SimuladorRajadas {
    public static void executar() throws InterruptedException {
        final int TAMANHO_BUFFER = 50;
        BufferCircular<Integer> buffer = new BufferCircular<>(TAMANHO_BUFFER);

        ExecutorService executor = Executors.newFixedThreadPool(4);
        executor.submit(new ProdutorComRajada(buffer));
        executor.submit(new Consumidor(buffer)); // Reutilizando o consumidor do Ex 2
        executor.submit(new MonitorOcupacaoBuffer(buffer));

        System.out.println("Iniciando simulação de rajadas e backpressure...");

        // Deixa a simulação rodar por 15 segundos
        Thread.sleep(15000);
        executor.shutdownNow();
        executor.awaitTermination(2, TimeUnit.SECONDS);

        System.out.println("Simulação de rajadas finalizada.");
    }
}