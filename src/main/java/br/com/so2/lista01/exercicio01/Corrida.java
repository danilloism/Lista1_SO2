package br.com.so2.lista01.exercicio01;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.atomic.AtomicReference;

public class Corrida {

    public static void executar() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Quantos cavalos participarão da corrida? ");
        int numeroDeCavalos = scanner.nextInt();
        scanner.nextLine(); // Consumir nova linha

        System.out.print("Em qual cavalo (ex: Cavalo-1) você quer apostar? ");
        String cavaloApostado = scanner.nextLine();

        final int distanciaDaCorrida = 100;
        final AtomicReference<String> vencedor = new AtomicReference<>(null);
        // A barreira espera por todos os cavalos + a thread principal (para o placar)
        final CyclicBarrier barreira = new CyclicBarrier(numeroDeCavalos + 1);

        List<Cavalo> cavalos = new ArrayList<>();
        List<Thread> threads = new ArrayList<>();

        for (int i = 1; i <= numeroDeCavalos; i++) {
            String nomeCavalo = "Cavalo-" + i;
            Cavalo cavalo = new Cavalo(nomeCavalo, distanciaDaCorrida, barreira, vencedor);
            cavalos.add(cavalo);
            Thread threadCavalo = new Thread(cavalo);
            threads.add(threadCavalo);
            threadCavalo.start();
        }

        try {
            // A thread principal também aguarda na barreira para sincronizar o início
            System.out.println("A corrida vai começar... Preparem-se!");
            barreira.await();
            System.out.println("Eles largaram!");

            // Loop para atualizar o placar
            while (vencedor.get() == null) {
                imprimirPlacar(cavalos, distanciaDaCorrida);
                Thread.sleep(200);
            }

            // Exibição final do placar
            imprimirPlacar(cavalos, distanciaDaCorrida);
            System.out.println("\n--- FIM DA CORRIDA ---");

            String cavaloVencedor = vencedor.get();
            System.out.println("O vencedor é: " + cavaloVencedor);

            if (cavaloVencedor.equalsIgnoreCase(cavaloApostado)) {
                System.out.println("Parabéns! Você ganhou a aposta!");
            } else {
                System.out.println("Que pena! Você perdeu a aposta.");
            }

        } catch (InterruptedException | BrokenBarrierException e) {
            Thread.currentThread().interrupt();
            System.err.println("A thread principal da corrida foi interrompida.");
        } finally {
            scanner.close();
        }
    }

    private static void imprimirPlacar(List<Cavalo> cavalos, int distanciaTotal) {
        // A exclusão mútua para a impressão do placar é garantida pelo fato
        // de que apenas a thread principal realiza esta operação.
        // As leituras de `distanciaPercorrida` podem não ser as mais recentes,
        // mas para um placar visual, isso é aceitável. Para precisão,
        // `distanciaPercorrida` deveria ser atômica ou volátil.
        System.out.println("\n--- PLACAR DA CORRIDA ---");
        for (Cavalo cavalo : cavalos) {
            int percorrido = cavalo.getDistanciaPercorrida();
            int progresso = (int) (((double) percorrido / distanciaTotal) * 50); // 50 caracteres de barra
            StringBuilder barra = new StringBuilder("[");
            for (int i = 0; i < 50; i++) {
                if (i < progresso) {
                    barra.append("=");
                } else {
                    barra.append(" ");
                }
            }
            barra.append("]");
            System.out.printf("%-10s: %s %d/%d m\n", cavalo.getNome(), barra, percorrido, distanciaTotal);
        }
    }
}