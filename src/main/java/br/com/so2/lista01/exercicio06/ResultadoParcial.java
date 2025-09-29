package br.com.so2.lista01.exercicio06;

import java.util.Map;

public class ResultadoParcial {
    private final long soma;
    private final Map<Integer, Integer> histograma;

    public ResultadoParcial(long soma, Map<Integer, Integer> histograma) {
        this.soma = soma;
        this.histograma = histograma;
    }

    public long getSoma() {
        return soma;
    }

    public Map<Integer, Integer> getHistograma() {
        return histograma;
    }
}