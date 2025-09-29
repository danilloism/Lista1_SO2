package br.com.so2.lista01.exercicio05;

import java.util.concurrent.Callable;

public class TarefaFibonacci implements Callable<Long> {
    private final int n;

    public TarefaFibonacci(int n) {
        this.n = n;
    }

    // Implementação iterativa para ser CPU-bound
    private long calcularFibonacci(int num) {
        if (num <= 1) {
            return num;
        }
        long fib = 1;
        long prevFib = 1;
        for (int i = 2; i < num; i++) {
            long temp = fib;
            fib += prevFib;
            prevFib = temp;
        }
        return fib;
    }

    @Override
    public Long call() {
        System.out.println(Thread.currentThread().getName() + ": Calculando Fibonacci de " + n);
        long resultado = calcularFibonacci(n);
        System.out.println(Thread.currentThread().getName() + ": Fibonacci de " + n + " = " + resultado);
        return resultado;
    }
}