package br.com.so2.lista01.exercicio08;

import br.com.so2.lista01.exercicio02.BufferCircular;

public class MonitorOcupacaoBuffer implements Runnable {
    private final BufferCircular<?> buffer;

    public MonitorOcupacaoBuffer(BufferCircular<?> buffer) {
        this.buffer = buffer;
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                // A classe BufferCircular precisaria de um método getOcupacao()
                // System.out.println("Ocupação do Buffer: " + buffer.getOcupacao() + "%");
                // Como não modificamos a classe original, vamos simular a ideia
                // imprimindo uma mensagem genérica. Para uma implementação real,
                // o método getOcupacao() seria adicionado a BufferCircular.java.
                System.out.println("[Monitor] Verificando estado do buffer...");
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}