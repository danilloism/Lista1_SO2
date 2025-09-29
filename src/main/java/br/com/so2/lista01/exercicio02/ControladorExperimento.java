package br.com.so2.lista01.exercicio02;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class ControladorExperimento {
    public static void executar() throws InterruptedException {
        int[] bufferSizes = new int[]{1, 10, 100, 1000};
        int numProdutores = 4;
        int numConsumidores = 4;
        long durationSeconds = 10;

        System.out.println("Iniciando experimento Produtor-Consumidor...");
        System.out.printf("Configuração: %d Produtores, %d Consumidores, Duração: %d segundos\n",
                numProdutores, numConsumidores, durationSeconds);
        System.out.println("-----------------------------------------------------------------------------------------");
        System.out.printf("%-15s | %-20s | %-25s | %-25s\n", "Tamanho Buffer", "Vazão (itens/s)", "Espera Média Prod. (μs)", "Espera Média Cons. (μs)");
        System.out.println("-----------------------------------------------------------------------------------------");

        for (int size : bufferSizes) {
            runExperiment(size, numProdutores, numConsumidores, durationSeconds);
        }
    }

    private static void runExperiment(int bufferSize, int numProdutores, int numConsumidores, long durationSeconds) throws InterruptedException {
        BufferCircular<Integer> buffer = new BufferCircular<>(bufferSize);
        List<Produtor> produtores = new ArrayList<>();
        List<Consumidor> consumidores = new ArrayList<>();
        List<Thread> threads = new ArrayList<>();

        for (int i = 0; i < numProdutores; i++) {
            Produtor p = new Produtor(buffer);
            produtores.add(p);
            threads.add(new Thread(p));
        }

        for (int i = 0; i < numConsumidores; i++) {
            Consumidor c = new Consumidor(buffer);
            consumidores.add(c);
            threads.add(new Thread(c));
        }

        for (Thread t : threads) {
            t.start();
        }

        TimeUnit.SECONDS.sleep(durationSeconds);

        for (Thread t : threads) {
            t.interrupt();
        }
        for (Thread t : threads) {
            t.join();
        }

        long totalItemsProduced = produtores.stream().mapToLong(p -> p.itemsProduced.get()).sum();
        long totalItemsConsumed = consumidores.stream().mapToLong(c -> c.itemsConsumed.get()).sum();

        long totalProducerWaitNanos = produtores.stream().mapToLong(p -> p.totalWaitTime.get()).sum();
        long totalConsumerWaitNanos = consumidores.stream().mapToLong(c -> c.totalWaitTime.get()).sum();

        double throughput = (double) totalItemsConsumed / durationSeconds;
        double avgProducerWaitMicros = (totalItemsProduced == 0)? 0 : (double) totalProducerWaitNanos / totalItemsProduced / 1000.0;
        double avgConsumerWaitMicros = (totalItemsConsumed == 0)? 0 : (double) totalConsumerWaitNanos / totalItemsConsumed / 1000.0;

        System.out.printf("%-15d | %-20.2f | %-25.2f | %-25.2f\n",
                bufferSize, throughput, avgProducerWaitMicros, avgConsumerWaitMicros);
    }
}
// A classe Consumidor seria simétrica à classe Produtor.