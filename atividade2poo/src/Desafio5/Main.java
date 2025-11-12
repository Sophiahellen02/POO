package Desafio5;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<ContaBancaria> contas = new ArrayList<>();

        ContaBancaria cc = new ContaCorrente(1001, 0);
        ContaBancaria cp = new ContaPoupanca(2001, 0);

        contas.add(cc);
        contas.add(cp);

        for (ContaBancaria c : contas) {
            System.out.println("Operações na conta " + c.numeroConta + ":\n");

            c.depositar(1000);
            c.sacar(300);
            c.sacar(900); // este deve falhar

            c.exibirHistorico();
        }
    }
}
