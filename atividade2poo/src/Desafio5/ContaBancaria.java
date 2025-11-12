package Desafio5;

import java.util.ArrayList;

public abstract class ContaBancaria implements Registravel {
    protected int numeroConta;
    protected double saldo;
    protected ArrayList<String> historico;

    public ContaBancaria(int numeroConta, double saldoInicial) {
        this.numeroConta = numeroConta;
        this.saldo = saldoInicial;
        this.historico = new ArrayList<>();
    }

    // Implementação concreta da interface Registravel
    @Override
    public void adicionarAoHistorico(String transacao) {
        historico.add(transacao);
    }

    // Método concreto
    public void depositar(double valor) {
        saldo += valor;
        adicionarAoHistorico("Depósito: R$" + valor);
    }

    // Método abstrato (implementado nas subclasses)
    public abstract boolean sacar(double valor);

    // Método auxiliar para exibir o histórico
    public void exibirHistorico() {
        System.out.println("Histórico da conta " + numeroConta + ":");
        for (String h : historico) {
            System.out.println(" - " + h);
        }
        System.out.println("Saldo atual: R$" + saldo);
        System.out.println("-----------------------");
    }
}
