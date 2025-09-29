package br.com.so2.lista01.exercicio03;

public class Banco {
    private final Conta[] contas;

    public Banco(int numContas, double saldoInicial) {
        contas = new Conta[numContas];
        for (int i = 0; i < numContas; i++) {
            contas[i] = new Conta(i, saldoInicial);
        }
    }

    public void transfer(int idOrigem, int idDestino, double valor) {
        if (idOrigem == idDestino) return;

        Conta contaOrigem = contas[idOrigem];
        Conta contaDestino = contas[idDestino];

        // Estratégia de ordenação de locks para evitar deadlock
        Conta primeira = contaOrigem.getId() < contaDestino.getId()? contaOrigem : contaDestino;
        Conta segunda = contaOrigem.getId() < contaDestino.getId()? contaDestino : contaOrigem;

        primeira.lock.lock();
        try {
            segunda.lock.lock();
            try {
                // A verificação de saldo deve ocorrer dentro da seção crítica
                if (contaOrigem.getSaldo() >= valor) {
                    contaOrigem.sacar(valor);
                    contaDestino.depositar(valor);
                }
            } finally {
                segunda.lock.unlock();
            }
        } finally {
            primeira.lock.unlock();
        }
    }

    public void transferSemTrava(int idOrigem, int idDestino, double valor) {
        if (idOrigem == idDestino) return;

        Conta contaOrigem = contas[idOrigem];
        Conta contaDestino = contas[idDestino];

        // Condição de corrida: leitura, modificação e escrita não atômicas
        if (contaOrigem.getSaldo() >= valor) {
            contaOrigem.sacar(valor);
            contaDestino.depositar(valor);
        }
    }

    public double getSomaTotal() {
        double soma = 0;
        // Para uma leitura consistente, seria necessário travar todas as contas,
        // mas para esta demonstração, uma leitura não sincronizada é suficiente
        // para mostrar a inconsistência no caso sem travas.
        for (Conta conta : contas) {
            soma += conta.getSaldo();
        }
        return soma;
    }

    public Conta[] getContas() {
        return contas;
    }
}