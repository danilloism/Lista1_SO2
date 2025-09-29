package br.com.so2.lista01.exercicio01;

import java.util.Random;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.atomic.AtomicReference;

public class Cavalo implements Runnable {
    private final String nome;
    private final int distanciaTotalDaCorrida;
    private final CyclicBarrier barreiraLargada;
    private final AtomicReference<String> vencedor;
    private int distanciaPercorrida;
    private final Random random = new Random();

    public Cavalo(String nome, int distanciaTotalDaCorrida, CyclicBarrier barreiraLargada, AtomicReference<String> vencedor) {
        this.nome = nome;
        this.distanciaTotalDaCorrida = distanciaTotalDaCorrida;
        this.barreiraLargada = barreiraLargada;
        this.vencedor = vencedor;
        this.distanciaPercorrida = 0;
    }

    public String getNome() {
        return nome;
    }

    public int getDistanciaPercorrida() {
        return distanciaPercorrida;
    }

    @Override
    public void run() {
        try {
            System.out.println(nome + " está no portão de largada.");
            // Aguarda todos os outros cavalos e a thread principal chegarem à barreira
            barreiraLargada.await();

            while (distanciaPercorrida < distanciaTotalDaCorrida) {
                // Simula um passo com avanço e tempo aleatórios
                int passo = random.nextInt(5) + 1; // Avança entre 1 e 5 metros
                distanciaPercorrida += passo;
                Thread.sleep(random.nextInt(100) + 50); // Dorme entre 50 e 150 ms
            }

            // Garante que a distância não ultrapasse o total para a exibição do placar
            distanciaPercorrida = distanciaTotalDaCorrida;
            System.out.println("!!! " + nome + " cruzou a linha de chegada!!!");

            // Tenta registrar-se como vencedor de forma atômica
            // Apenas a primeira thread a executar isso terá sucesso
            if (vencedor.compareAndSet(null, nome)) {
                System.out.println(">>> " + nome + " é o VENCEDOR! <<<");
            }

        } catch (InterruptedException | BrokenBarrierException e) {
            Thread.currentThread().interrupt();
            System.err.println("A corrida foi interrompida para " + nome);
        }
    }
}