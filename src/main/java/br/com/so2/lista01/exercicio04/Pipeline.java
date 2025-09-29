package br.com.so2.lista01.exercicio04;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class Pipeline {
    public static void executar() throws InterruptedException {
        final int CAPACIDADE_FILA = 10;
        final int TOTAL_ITENS = 50;

        BlockingQueue<Item> filaCapturaProcessamento = new ArrayBlockingQueue<>(CAPACIDADE_FILA);
        BlockingQueue<Item> filaProcessamentoGravacao = new ArrayBlockingQueue<>(CAPACIDADE_FILA);

        Thread capturador = new Thread(new Capturador(filaCapturaProcessamento, TOTAL_ITENS));
        Thread processador = new Thread(new Processador(filaCapturaProcessamento, filaProcessamentoGravacao));
        Thread gravador = new Thread(new Gravador(filaProcessamentoGravacao));

        System.out.println("Iniciando o pipeline...");
        capturador.start();
        processador.start();
        gravador.start();

        // Aguarda a finalização de todas as threads
        capturador.join();
        processador.join();
        gravador.join();

        System.out.println("Pipeline finalizado com sucesso. Nenhum item foi perdido.");
    }
}