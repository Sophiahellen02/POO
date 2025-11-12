package lista4poo.questão2;

abstract class Funcionario {
    protected String nome;
    protected int codigoCargo;

    public Funcionario(String nome, int codigoCargo) {
        this.nome = nome;
        this.codigoCargo = codigoCargo;
    }

    public abstract double calcularBonificacao();
}

class Desenvolvedor extends Funcionario {
    private double salarioBase;

    public Desenvolvedor(String nome, int codigoCargo, double salarioBase) {
        super(nome, codigoCargo);
        this.salarioBase = salarioBase;
    }

    @Override
    public double calcularBonificacao() {
        double percentual;
        switch (codigoCargo) {
            case 1: percentual = 0.10; break;
            case 2: percentual = 0.15; break;
            case 3: percentual = 0.20; break;
            default: percentual = 0.05;
        }
        return salarioBase * percentual;
    }
}
