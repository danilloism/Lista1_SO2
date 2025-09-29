package br.com.so2.lista01.exercicio05;

import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class GerenciadorPool {
    public static void executar() {
        final int NUM_THREADS = 4;
        ExecutorService executor = Executors.newFixedThreadPool(NUM_THREADS);
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite números para calcular o Fibonacci (um por linha).");
        System.out.println("Digite um valor não numérico ou pressione Ctrl+D (Unix) / Ctrl+Z (Windows) para encerrar.");

        while (scanner.hasNextInt()) {
            int numero = scanner.nextInt();
            if (numero < 0) {
                System.out.println("Por favor, digite um número não negativo.");
                continue;
            }
            executor.submit(new TarefaFibonacci(numero));
        }

        System.out.println("Nenhuma nova tarefa será aceita. Aguardando a finalização das tarefas atuais...");
        executor.shutdown(); // Inicia o encerramento gracioso

        try {
            // Aguarda a finalização de todas as tarefas por até 1 hora
            if (!executor.awaitTermination(1, TimeUnit.HOURS)) {
                System.err.println("Tempo de espera esgotado. Forçando o encerramento.");
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            System.err.println("Thread principal interrompida. Forçando o encerramento.");
            executor.shutdownNow();
        }

        System.out.println("Todas as tarefas foram concluídas.");
        scanner.close();
    }
}