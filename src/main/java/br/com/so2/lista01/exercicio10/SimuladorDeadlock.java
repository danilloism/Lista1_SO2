package br.com.so2.lista01.exercicio10;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SimuladorDeadlock {
    public static void executar() {
        RecursosComDeadlock recursos = new RecursosComDeadlock();
        ExecutorService executor = Executors.newFixedThreadPool(3);

        // Inicia o watchdog
        executor.submit(new WatchdogDeadlock());

        // Inicia as threads que causarão o deadlock
        executor.submit(recursos::metodoA);
        executor.submit(recursos::metodoB);

        System.out.println("Simulação de deadlock iniciada. O sistema deve travar em breve...");
        System.out.println("O watchdog irá detectar e reportar o deadlock em alguns segundos.");

        // A correção seria aplicar a mesma lógica de ordenação de locks do Exercício 7,
        // garantindo que tanto o metodoA quanto o metodoB adquiram os locks na mesma ordem.
        // Como o objetivo aqui é demonstrar a detecção, a versão corrigida não é executada.
    }
}