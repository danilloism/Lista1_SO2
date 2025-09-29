package br.com.so2.lista01.exercicio07;

import java.util.Random;
import java.util.concurrent.locks.Lock;

public class FilosofoComOrdenacao implements Runnable {
    private final int id;
    private final Lock garfoEsquerda;
    private final Lock garfoDireita;
    private final Random random = new Random();

    public FilosofoComOrdenacao(int id, Lock garfoEsquerda, Lock garfoDireita) {
        this.id = id;
        // Para evitar deadlock, garantimos uma ordem global de aquisição de locks
        if (System.identityHashCode(garfoEsquerda) < System.identityHashCode(garfoDireita)) {
            this.garfoEsquerda = garfoEsquerda;
            this.garfoDireita = garfoDireita;
        } else {
            this.garfoEsquerda = garfoDireita;
            this.garfoDireita = garfoEsquerda;
        }
    }

    private void pensar() throws InterruptedException {
        System.out.println("Filósofo " + id + " está pensando.");
        Thread.sleep(random.nextInt(100));
    }

    private void comer() throws InterruptedException {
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