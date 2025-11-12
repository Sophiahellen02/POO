package lista4poo.questão9;

abstract class Produto {
    protected int quantidadeEstoque;

    public Produto(int quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public abstract void verificarDisponibilidade(int quantidadeSolicitada);
}

public class ProdutoAlimenticio extends Produto {
    public ProdutoAlimenticio(int quantidadeEstoque) {
        super(quantidadeEstoque);
    }

    @Override
    public void verificarDisponibilidade(int quantidadeSolicitada) {
        if (quantidadeSolicitada > quantidadeEstoque) {
            System.out.println("Estoque Insuficiente!");
        } else if (quantidadeSolicitada == quantidadeEstoque) {
            System.out.println("Últimas Unidades!");
        } else {
            System.out.println("Disponibilidade OK.");
        }
    }
}
