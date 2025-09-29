package br.com.so2.lista01.exercicio02;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class Produtor implements Runnable {
    private final BufferCircular<Integer> buffer;
    private final Random random = new Random();
    public final AtomicLong totalWaitTime = new AtomicLong(0);
    public final AtomicLong itemsProduced = new AtomicLong(0);

    public Produtor(BufferCircular<Integer> buffer) {
        this.buffer = buffer;
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                int item = random.nextInt(1000);

                long startTime = System.nanoTime();
                buffer.put(item);
                long endTime = System.nanoTime();

                totalWaitTime.addAndGet(endTime - startTime);
                itemsProduced.incrementAndGet();

                // Simula tempo de produção
                Thread.sleep(random.nextInt(50));
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}