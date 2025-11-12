package lista4poo.questão2;

public class main {
    public static void main(String[] args) {
        Desenvolvedor d1 = new Desenvolvedor("Alice", 1, 3000);
        Desenvolvedor d2 = new Desenvolvedor("Bruno", 2, 5000);
        Desenvolvedor d3 = new Desenvolvedor("Carla", 3, 9000);
        Desenvolvedor d4 = new Desenvolvedor("Diego", 99, 4000);

        System.out.println("Bonificação de " + d1.nome + ": " + d1.calcularBonificacao());
        System.out.println("Bonificação de " + d2.nome + ": " + d2.calcularBonificacao());
        System.out.println("Bonificação de " + d3.nome + ": " + d3.calcularBonificacao());
        System.out.println("Bonificação de " + d4.nome + ": " + d4.calcularBonificacao());
    }
}
