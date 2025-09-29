package br.com.so2.lista01.exercicio10;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class RecursosComDeadlock {
    private final Lock lockA = new ReentrantLock();
    private final Lock lockB = new ReentrantLock();

    // Causa potencial de deadlock: lock A -> lock B
    public void metodoA() {
        lockA.lock();
        try {
            System.out.println(Thread.currentThread().getName() + " adquiriu lock A, tentando lock B...");
            try { Thread.sleep(10); } catch (InterruptedException e) {}
            lockB.lock();
            try {
                System.out.println(Thread.currentThread().getName() + " adquiriu ambos os locks.");
            } finally {
                lockB.unlock();
            }
        } finally {
            lockA.unlock();
        }
    }

    // Causa potencial de deadlock: lock B -> lock A
    public void metodoB() {
        lockB.lock();
        try {
            System.out.println(Thread.currentThread().getName() + " adquiriu lock B, tentando lock A...");
            try { Thread.sleep(10); } catch (InterruptedException e) {}
            lockA.lock();
            try {
                System.out.println(Thread.currentThread().getName() + " adquiriu ambos os locks.");
            } finally {
                lockA.unlock();
            }
        } finally {
            lockB.unlock();
        }
    }
}