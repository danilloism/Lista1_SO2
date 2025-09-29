package br.com.so2.lista01;

import br.com.so2.lista01.exercicio01.Corrida;
import br.com.so2.lista01.exercicio02.ControladorExperimento;
import br.com.so2.lista01.exercicio03.SimuladorBancario;
import br.com.so2.lista01.exercicio04.Pipeline;
import br.com.so2.lista01.exercicio05.GerenciadorPool;
import br.com.so2.lista01.exercicio06.AnalisadorArquivoParalelo;
import br.com.so2.lista01.exercicio07.JantarDosFilosofos;
import br.com.so2.lista01.exercicio08.SimuladorRajadas;
import br.com.so2.lista01.exercicio09.SimuladorRevezamento;
import br.com.so2.lista01.exercicio10.SimuladorDeadlock;

public class Main {
    public static void main(String[] args) throws Exception {
        if (args.length == 0) {
            System.out.println("Por favor, forneça o número do exercício como argumento (1-10).");
            System.out.println("Uso: java -jar seu-projeto.jar <numero_exercicio>");
            return;
        }

        int exercicio = Integer.parseInt(args[0]);

        switch (exercicio) {
            case 1:
                System.out.println("\n--- Executando Exercício 1: Corrida de Cavalos ---\n");
                Corrida.executar();
                break;
            case 2:
                System.out.println("\n--- Executando Exercício 2: Buffer Circular ---\n");
                ControladorExperimento.executar();
                break;
            case 3:
                System.out.println("\n--- Executando Exercício 3: Transferências Bancárias ---\n");
                SimuladorBancario.executar();
                break;
            case 4:
                System.out.println("\n--- Executando Exercício 4: Linha de Processamento ---\n");
                Pipeline.executar();
                break;
            case 5:
                System.out.println("\n--- Executando Exercício 5: Pool de Tarefas CPU-bound ---\n");
                GerenciadorPool.executar();
                break;
            case 6:
                System.out.println("\n--- Executando Exercício 6: Leitor de Arquivos ---\n"); 
                AnalisadorArquivoParalelo.executar();
                break;
            case 7:
                System.out.println("\n--- Executando Exercício 7: Algoritmo dos Filósofos ---\n"); 
                JantarDosFilosofos.executar();
                break;
            case 8:
                    System.out.println("\n--- Executando Exercício 8: Rajadas de Produção ---\n"); 
                SimuladorRajadas.executar();
                break;
            case 9:
                System.out.println("\n--- Executando Exercício 9: Corrida de Revezamento ---\n"); 
                SimuladorRevezamento.executar();
                break;
            case 10:
                System.out.println("\n--- Executando Exercício 10: Thread Watchdog ---\n"); 
                SimuladorDeadlock.executar();
                break;
            default:
                System.out.println("Exercício inválido: " + exercicio + ". Por favor, escolha um número de 1 a 10.");
                break;
        }
    }
}