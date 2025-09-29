package br.com.so2.lista01.exercicio03;

import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class SimuladorBancario {
    private static final int NUM_CONTAS = 10;
    private static final double SALDO_INICIAL = 1000.0;
    private static final int NUM_THREADS = 5;
    private static final double SOMA_INICIAL_ESPERADA = NUM_CONTAS * SALDO_INICIAL;

    public static void executar() throws InterruptedException {
        System.out.println("--- Iniciando Simulação SEM TRAVAS (Incorreta) ---");
        rodarSimulacao(false);

        System.out.println("\n--- Iniciando Simulação COM TRAVAS (Correta) ---");
        System.out.println("Lembre-se de executar com a flag da JVM: -ea");
        rodarSimulacao(true);
    }

    private static void rodarSimulacao(boolean comTrava) throws InterruptedException {
        Banco banco = new Banco(NUM_CONTAS, SALDO_INICIAL);
        ExecutorService executor = Executors.newFixedThreadPool(NUM_THREADS);

        for (int i = 0; i < NUM_THREADS; i++) {
            executor.submit(() -> {
                Random random = new Random();
                for (int j = 0; j < 10000; j++) {
                    int idOrigem = random.nextInt(NUM_CONTAS);
                    int idDestino = random.nextInt(NUM_CONTAS);
                    double valor = random.nextDouble() * 100;

                    if (comTrava) {
                        banco.transfer(idOrigem, idDestino, valor);
                    } else {
                        banco.transferSemTrava(idOrigem, idDestino, valor);
                    }
                }
            });
        }

        // Thread de verificação
        Thread verificador = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                try {
                    Thread.sleep(100);
                    double somaAtual = banco.getSomaTotal();
                    System.out.printf("Soma total atual: %.2f\n", somaAtual);
                    if (comTrava) {
                        // Verifica o invariante usando asserção
                        assert Math.abs(somaAtual - SOMA_INICIAL_ESPERADA) < 1e-9 : "Invariante violado!";
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });

        verificador.start();
        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);
        verificador.join();

        System.out.printf("Simulação finalizada. Soma total final: %.2f\n", banco.getSomaTotal());
        if (comTrava) {
            assert Math.abs(banco.getSomaTotal() - SOMA_INICIAL_ESPERADA) < 1e-9 : "Invariante violado no final!";
            System.out.println("Invariante mantido com sucesso.");
        } else {
            if (Math.abs(banco.getSomaTotal() - SOMA_INICIAL_ESPERADA) > 1e-9) {
                System.out.println("Invariante foi VIOLADO, como esperado.");
            }
        }
    }
}