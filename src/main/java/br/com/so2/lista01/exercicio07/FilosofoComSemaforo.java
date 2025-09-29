package br.com.so2.lista01.exercicio07;

import java.util.Random;
import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.Lock;

public class FilosofoComSemaforo implements Runnable {
    private final int id;
    private final Lock garfoEsquerda;
    private final Lock garfoDireita;
    private final Semaphore garcom; // O semáforo que limita o número de filósofos
    private final Random random = new Random();

    public FilosofoComSemaforo(int id, Lock garfoEsquerda, Lock garfoDireita, Semaphore garcom) {
        this.id = id;
        this.garfoEsquerda = garfoEsquerda;
        this.garfoDireita = garfoDireita;
        this.garcom = garcom;
    }

    private void pensar() throws InterruptedException {
        System.out.println("Filósofo " + id + " está pensando.");
        Thread.sleep(random.nextInt(100));
    }

    private void comer() throws InterruptedException {
        garcom.acquire(); // Pede permissão ao "garçom" (semáforo)
        try {
            garfoEsquerda.lock();
            try {
                garfoDireita.lock();
                try {
                    System.out.println("Filósofo " + id + " está comendo.");
                    Thread.sleep(random.nextInt(100));
                } finally {
                    garfoDireita.unlock();
                }
            } finally {
                garfoEsquerda.unlock();
            }
        } finally {
            garcom.release(); // Libera a permissão
        }
    }

    @Override
    public void run() {
        try {
            while (true) {
                pensar();
                comer();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}