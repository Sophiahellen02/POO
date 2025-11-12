package lista4poo.questão7;

abstract class Veiculo {
    protected String cor;

    public Veiculo(String cor) {
        this.cor = cor;
    }
}

public class Carro extends Veiculo {
    private String modelo;

    public Carro(String cor, String modelo) {
        super(cor); // obrigatório para inicializar a cor herdada
        this.modelo = modelo;
    }

    @Override
    public String toString() {
        return "Carro: " + modelo + " | Cor: " + cor;
    }
}
