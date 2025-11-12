package lista4poo.questão9;

public class Main {
    public static void main(String[] args) {
        ProdutoAlimenticio p = new ProdutoAlimenticio(10);
        p.verificarDisponibilidade(12);
        p.verificarDisponibilidade(10);
        p.verificarDisponibilidade(3);
    }
}

