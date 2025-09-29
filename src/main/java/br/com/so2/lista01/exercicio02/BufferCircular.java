package br.com.so2.lista01.exercicio02;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BufferCircular<T> {
    private final T[] buffer;
    private int count = 0;
    private int putPtr = 0;
    private int takePtr = 0;

    private final Lock lock = new ReentrantLock();
    private final Condition notFull = lock.newCondition();
    private final Condition notEmpty = lock.newCondition();

    @SuppressWarnings("unchecked")
    public BufferCircular(int capacity) {
        buffer = (T[]) new Object[capacity];
    }

    public void put(T item) throws InterruptedException {
        lock.lock();
        try {
            while (count == buffer.length) {
                // Buffer está cheio, produtor espera
                notFull.await();
            }
            buffer[putPtr] = item;
            putPtr = (putPtr + 1) % buffer.length;
            count++;
            // Sinaliza a um consumidor que o buffer não está mais vazio
            notEmpty.signal();
        } finally {
            lock.unlock();
        }
    }

    public T take() throws InterruptedException {
        lock.lock();
        try {
            while (count == 0) {
                // Buffer está vazio, consumidor espera
                notEmpty.await();
            }
            T item = buffer[takePtr];
            takePtr = (takePtr + 1) % buffer.length;
            count--;
            // Sinaliza a um produtor que o buffer não está mais cheio
            notFull.signal();
            return item;
        } finally {
            lock.unlock();
        }
    }
}