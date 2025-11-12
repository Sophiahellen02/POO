package Desafio2;

import java.util.Scanner;

public class Main{
    Scanner scanner = new Scanner(System.in);
    public static void main(String[] args){
        Checkout checkout = new Checkout();

        ProcessadorPagamento cartao = new CartaoCredito(1000);
        ProcessadorPagamento pix = new Pix();
        ProcessadorPagamento boleto = new Boleto();

        System.out.println("==== Simulação de Pagamento ====");
            
        checkout.finalizarCompra(cartao, 800);
        checkout.finalizarCompra(cartao, 1200);
        checkout.finalizarCompra(pix, 300);
        checkout.finalizarCompra(boleto, 450);
    }
}