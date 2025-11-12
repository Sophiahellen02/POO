package lista4poo.questão1;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        IImprimivel f = new Fatura();
        
        System.out.print("Quantas copias deseja imprimir? ");
        Scanner scanner = new Scanner(System.in);
        int copias = scanner.nextInt();
        f.imprimir(copias);
    }
}
