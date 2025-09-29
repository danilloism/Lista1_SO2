package br.com.so2.lista01.exercicio06;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;

public class ProcessadorBloco implements Callable<ResultadoParcial> {
    private final String caminhoArquivo;
    private final long inicio;
    private final long tamanho;

    public ProcessadorBloco(String caminhoArquivo, long inicio, long tamanho) {
        this.caminhoArquivo = caminhoArquivo;
        this.inicio = inicio;
        this.tamanho = tamanho;
    }

    @Override
    public ResultadoParcial call() throws IOException {
        long somaLocal = 0;
        Map<Integer, Integer> histogramaLocal = new HashMap<>();

        try (RandomAccessFile file = new RandomAccessFile(caminhoArquivo, "r");
             FileChannel channel = file.getChannel()) {

            // Mapeia o bloco do arquivo para a memória
            ByteBuffer buffer = channel.map(FileChannel.MapMode.READ_ONLY, inicio, tamanho);

            // Supõe que os inteiros são texto e separados por nova linha
            // Esta é uma simplificação. Uma implementação robusta lidaria com números
            // que cruzam as fronteiras dos blocos.
            StringBuilder sb = new StringBuilder();
            while(buffer.hasRemaining()){
                char c = (char) buffer.get();
                if(Character.isDigit(c)){
                    sb.append(c);
                } else if (sb.length() > 0) {
                    int numero = Integer.parseInt(sb.toString());
                    somaLocal += numero;
                    histogramaLocal.merge(numero, 1, Integer::sum);
                    sb.setLength(0);
                }
            }
            // Processa o último número se o bloco não terminar com um separador
            if (sb.length() > 0) {
                int numero = Integer.parseInt(sb.toString());
                somaLocal += numero;
                histogramaLocal.merge(numero, 1, Integer::sum);
            }
        }
        return new ResultadoParcial(somaLocal, histogramaLocal);
    }
}