package atividade2poo.teste;

public class Main {
    public static void main(String[] args){
        Produto p1 = new Produto();
        
        p1.nome = "Ovo";
        p1.preco = 0.50;
        p1.quantidade = 30;

        p1.calcularValorTotal();
    }
}
