package br.com.so2.lista01.exercicio02;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class Consumidor implements Runnable {
    private final BufferCircular<Integer> buffer;
    private final Random random = new Random();
    public final AtomicLong totalWaitTime = new AtomicLong(0);
    public final AtomicLong itemsConsumed = new AtomicLong(0);

    public Consumidor(BufferCircular<Integer> buffer) {
        this.buffer = buffer;
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                long startTime = System.nanoTime();
                Integer item = buffer.take();
                long endTime = System.nanoTime();

                totalWaitTime.addAndGet(endTime - startTime);
                itemsConsumed.incrementAndGet();

                // Simula tempo de consumo do item
                Thread.sleep(random.nextInt(100));
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}