package br.com.so2.lista01.exercicio10;

import java.lang.management.ManagementFactory;
import java.lang.management.ThreadInfo;
import java.lang.management.ThreadMXBean;

public class WatchdogDeadlock implements Runnable {
    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                Thread.sleep(5000); // Verifica a cada 5 segundos
                ThreadMXBean threadBean = ManagementFactory.getThreadMXBean();
                long[] threadIds = threadBean.findDeadlockedThreads();

                if (threadIds!= null) {
                    System.err.println("\n!!! DEADLOCK DETECTADO!!!");
                    ThreadInfo[] threadInfos = threadBean.getThreadInfo(threadIds);
                    for (ThreadInfo info : threadInfos) {
                        System.err.println("Thread em deadlock: " + info.getThreadName());
                        System.err.println("  - Estado: " + info.getThreadState());
                        System.err.println("  - Esperando pelo lock: " + info.getLockInfo());
                        System.err.println("  - Lock de propriedade de: " + info.getLockOwnerName());
                    }
                    // Em um sistema real, poderíamos tentar uma recuperação ou forçar o encerramento.
                    // Aqui, vamos apenas encerrar o programa.
                    System.exit(1);
                } else {
                    System.out.println(" Nenhum deadlock detectado.");
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}