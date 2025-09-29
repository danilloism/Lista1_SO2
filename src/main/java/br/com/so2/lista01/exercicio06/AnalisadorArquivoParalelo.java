package br.com.so2.lista01.exercicio06;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.*;

public class AnalisadorArquivoParalelo {

    private static final String NOME_ARQUIVO = "large_integers.txt";
    private static final int NUM_INTEIROS = 10_000_000; // 10 milhões

    // Método para criar um arquivo de teste grande
    private static void criarArquivoDeTeste() throws IOException {
        System.out.println("Criando arquivo de teste com " + NUM_INTEIROS + " inteiros...");
        Random random = new Random();
        try (PrintWriter writer = new PrintWriter(NOME_ARQUIVO)) {
            for (int i = 0; i < NUM_INTEIROS; i++) {
                writer.println(random.nextInt(1000)); // Números entre 0 e 999
            }
        }
        System.out.println("Arquivo de teste criado.");
    }

    public static void executar() throws Exception {
        criarArquivoDeTeste();
        File arquivo = new File(NOME_ARQUIVO);
        long tamanhoArquivo = arquivo.length();

        int[] numThreadsArray = new int[]{1, 2, 4, 8};

        for (int p : numThreadsArray) {
            System.out.println("\n--- Executando com P = " + p + " threads ---");
            long startTime = System.nanoTime();

            ExecutorService executor = Executors.newFixedThreadPool(p);
            List<Future<ResultadoParcial>> futuros = new ArrayList<>();
            long tamanhoBloco = tamanhoArquivo / p;

            for (int i = 0; i < p; i++) {
                long inicio = i * tamanhoBloco;
                long tamanho = (i == p - 1)? (tamanhoArquivo - inicio) : tamanhoBloco;
                Callable<ResultadoParcial> tarefa = new ProcessadorBloco(NOME_ARQUIVO, inicio, tamanho);
                futuros.add(executor.submit(tarefa));
            }

            // Fase de Reduce
            long somaTotal = 0;
            Map<Integer, Integer> histogramaFinal = new HashMap<>();
            for (Future<ResultadoParcial> futuro : futuros) {
                ResultadoParcial resultado = futuro.get();
                somaTotal += resultado.getSoma();
                resultado.getHistograma().forEach((num, count) ->
                        histogramaFinal.merge(num, count, Integer::sum));
            }

            executor.shutdown();
            long endTime = System.nanoTime();
            long durationMs = TimeUnit.NANOSECONDS.toMillis(endTime - startTime);

            System.out.println("Tempo de execução: " + durationMs + " ms");
            System.out.println("Soma total: " + somaTotal);
            // System.out.println("Histograma (primeiros 10): " +
            //     histogramaFinal.entrySet().stream().limit(10).collect(Collectors.toList()));
        }
    }
}