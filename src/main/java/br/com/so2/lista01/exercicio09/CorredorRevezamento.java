package br.com.so2.lista01.exercicio09;

import java.util.Random;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.atomic.AtomicInteger;

public class CorredorRevezamento implements Runnable {
    private final int id;
    private final CyclicBarrier barreira;
    private final Random random = new Random();

    public CorredorRevezamento(int id, CyclicBarrier barreira) {
        this.id = id;
        this.barreira = barreira;
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                // Simula a "perna" da corrida
                System.out.println("Corredor " + id + " está correndo sua perna.");
                Thread.sleep(random.nextInt(500) + 100);
                System.out.println("Corredor " + id + " chegou à barreira.");

                // Aguarda todos os outros corredores
                barreira.await();
            }
        } catch (InterruptedException | BrokenBarrierException e) {
            System.out.println("Corredor " + id + " foi interrompido.");
            Thread.currentThread().interrupt();
        }
    }
}