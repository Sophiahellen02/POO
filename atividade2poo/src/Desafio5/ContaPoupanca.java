package Desafio5;

public class ContaPoupanca extends ContaBancaria {

    public ContaPoupanca(int numeroConta, double saldoInicial) {
        super(numeroConta, saldoInicial);
    }

    @Override
    public boolean sacar(double valor) {
        double valorTotal = valor + 1.00; // taxa de R$1,00 por saque
        if (saldo >= valorTotal) {
            saldo -= valorTotal;
            adicionarAoHistorico("Saque: R$" + valor + " (Taxa: R$1.00)");
            return true;
        } else {
            System.out.println("Saque de R$" + valor + " negado (saldo insuficiente na conta " + numeroConta + ").");
            return false;
        }
    }
}
